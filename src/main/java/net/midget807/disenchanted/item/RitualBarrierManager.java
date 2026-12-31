package net.midget807.disenchanted.item;

import java.util.*;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundInitializeBorderPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.Vec3;

public class RitualBarrierManager {
    public static final long DURATION = 20*60*5;
    private static final int RADIUS = 15;

    public static class Barrier {
        public final String dimension;
        public final BlockPos pos;
        public final long endTick;
        private final Map<UUID, Vec3> trapped = new HashMap<>();

        public Barrier(String dimension, BlockPos pos, long endTick) {
            this.dimension = dimension;
            this.pos = pos;
            this.endTick = endTick;
        }

        boolean contains(ServerPlayer p) {
            return p.level().dimension().toString().equals(dimension)
                    && p.getX() >= pos.getX() - RADIUS && p.getX() < pos.getX() + RADIUS + 1
                    && p.getZ() >= pos.getZ() - RADIUS && p.getZ() < pos.getZ() + RADIUS + 1;
        }
    }

    public static final List<Barrier> ACTIVE = new ArrayList<>();

    private static boolean exempt(ServerPlayer p) {
        return p.isCreative() || p.isSpectator();
    }

    public static void add(ServerLevel level, BlockPos pos) {
        Barrier b = new Barrier(level.dimension().toString(), pos.immutable(),
                level.getGameTime() + DURATION);
        for (ServerPlayer p : level.players()) {
            if (b.contains(p) && !exempt(p)) {
                b.trapped.put(p.getUUID(), p.position());
                showBorder(p, b);
            }
        }
        ACTIVE.add(b);
    }

    public static boolean tick(MinecraftServer server) {
        boolean changed = false;

        for (Iterator<Barrier> it = ACTIVE.iterator(); it.hasNext(); ) {
            Barrier b = it.next();
            ServerLevel level = null;
            for (ServerLevel l : server.getAllLevels()) {
                if (l.dimension().toString().equals(b.dimension)) level = l;
            }
            if (level == null) continue;

            if (level.getGameTime() >= b.endTick) {
                release(server, b);
                it.remove();
                changed = true;
                continue;
            }

            for (ServerPlayer p : server.getPlayerList().getPlayers()) {
                if (!p.isAlive() || exempt(p)) {
                    if (b.trapped.remove(p.getUUID()) != null) hideBorder(p);
                } else if (b.contains(p)) {
                    boolean isNew = b.trapped.put(p.getUUID(), p.position()) == null;
                    if (isNew || level.getGameTime() % 20 == 0) showBorder(p, b);
                } else if (b.trapped.containsKey(p.getUUID())) {
                    pullBack(level, p, b.trapped.get(p.getUUID()));
                    showBorder(p, b);
                }
            }
        }
        return changed;
    }

    public static void release(MinecraftServer server, Barrier b) {
        for (UUID id : b.trapped.keySet()) {
            ServerPlayer p = server.getPlayerList().getPlayer(id);
            if (p != null) hideBorder(p);
        }
    }

    private static void showBorder(ServerPlayer p, Barrier b) {
        WorldBorder border = new WorldBorder();
        border.setCenter(b.pos.getX() + 0.5, b.pos.getZ() + 0.5);
        border.setSize(2 * RADIUS + 1);
        border.setWarningBlocks(0);
        p.connection.send(new ClientboundInitializeBorderPacket(border));
    }

    private static void hideBorder(ServerPlayer p) {
        p.connection.send(new ClientboundInitializeBorderPacket(p.level().getWorldBorder()));
    }

    private static void pullBack(ServerLevel level, ServerPlayer p, Vec3 to) {
        p.stopRiding();
        p.teleportTo(level, to.x, to.y, to.z, Set.of(), p.getYRot(), p.getXRot(), true);
        p.setDeltaMovement(Vec3.ZERO);
        p.connection.send(new ClientboundSetEntityMotionPacket(p));
        p.resetFallDistance();
        p.sendSystemMessage(Component.literal("The ritual's barrier holds you in."));
    }

    public static void register() {
        UseItemCallback.EVENT.register((player, world, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (player instanceof ServerPlayer p && !exempt(p)
                    && (stack.is(Items.ENDER_PEARL) || stack.is(Items.CHORUS_FRUIT))
                    && ACTIVE.stream().anyMatch(b -> b.contains(p))) {
                p.containerMenu.sendAllDataToRemote();
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) -> {
            if (entity instanceof ServerPlayer p) {
                for (Barrier b : ACTIVE) {
                    if (b.trapped.remove(p.getUUID()) != null) hideBorder(p);
                }
            }
        });
    }
}
