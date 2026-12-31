package net.midget807.disenchanted.effect;

import net.fabricmc.fabric.api.event.player.*;
import net.midget807.disenchanted.registry.DisenchantedModEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class StunEffect extends MobEffect {
    private record StunPos(Vec3 pos, float yaw, float pitch, long lastTick) {
    }

    private static final Map<UUID, StunPos> STUN_POS_MAP = new HashMap<>();

    public StunEffect(MobEffectCategory category, int colour) {
        super(category, colour);
    }

    @Override
    public boolean applyEffectTick(ServerLevel serverLevel, LivingEntity mob, int amplification) {

        if (mob instanceof ServerPlayer player) {
            long now = serverLevel.getGameTime();
            StunPos pos = STUN_POS_MAP.get(player.getUUID());

            if (pos == null || now - pos.lastTick() > 1) {
                pos = new StunPos(player.position(), player.getYRot(), player.getXRot(), now);
            }
            STUN_POS_MAP.put(player.getUUID(), new StunPos(pos.pos(), pos.yaw(), pos.pitch(), now));

            player.closeContainer();
            player.stopUsingItem();
            player.connection.teleport(pos.pos().x, pos.pos().y, pos.pos().z, pos.yaw(), pos.pitch());
        }
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        return true;
    }

    private static boolean stunned(Player player) {
        return player.hasEffect(DisenchantedModEffects.STUN);
    }

    public static void register() {
        AttackBlockCallback.EVENT.register((p, w, h, pos, dir) ->
                stunned(p) ? InteractionResult.FAIL : InteractionResult.PASS);
        AttackEntityCallback.EVENT.register((p, w, h, e, hit) ->
                stunned(p) ? InteractionResult.FAIL : InteractionResult.PASS);
        UseBlockCallback.EVENT.register((p, w, h, hit) ->
                stunned(p) ? InteractionResult.FAIL : InteractionResult.PASS);
        UseEntityCallback.EVENT.register((p, w, h, e, hit) ->
                stunned(p) ? InteractionResult.FAIL : InteractionResult.PASS);
        UseItemCallback.EVENT.register((p, w, h) ->
                stunned(p) ? InteractionResult.FAIL : InteractionResult.PASS);
    }
}
