package net.midget807.disenchanted.item;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.midget807.disenchanted.registry.DisenchantedModEffects;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

import java.util.*;

public class SinOfMaliceItem extends Item {
    private static final Identifier BLOOD_TITHE_ID =
            Identifier.fromNamespaceAndPath("disenchanted", "malice_cost");
    private static final int TITHED_HEARTS = 4;
    private static final Map<UUID, Integer> USED_AT = new HashMap<>();
    private static final Set<String> COOLDOWN = new HashSet<>();

    public SinOfMaliceItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {

            for (ServerPlayer target : serverLevel.players()) {
                if (target != serverPlayer && target.distanceTo(serverPlayer) <= 10) {
                    target.addEffect(
                            new MobEffectInstance(
                            DisenchantedModEffects.HAEMORRHAGED,
                            20 * 90
                            )
                    );
                }
            }

            USED_AT.put(serverPlayer.getUUID(), serverLevel.getServer().getTickCount());
            setMissingHearts(serverPlayer, TITHED_HEARTS);
            serverPlayer.addEffect(
                    new MobEffectInstance(
                            MobEffects.ABSORPTION,
                            20*3,
                            1
                    )
            );
            serverPlayer.getCooldowns().addCooldown(serverPlayer.getItemInHand(hand), 20 * 210);

            serverLevel.playSound(
                    null,
                    serverPlayer.blockPosition(),
                    SoundEvents.WARDEN_ROAR,
                    SoundSource.MASTER,
                    1.0F,
                    0.85F
            );
        }
        return InteractionResult.SUCCESS;
    }

    private static void setMissingHearts(ServerPlayer serverPlayer, int missing) {
        AttributeInstance health = serverPlayer.getAttribute(Attributes.MAX_HEALTH);
        if (missing <= 0) {
            health.removeModifier(BLOOD_TITHE_ID);
        } else {
            health.addOrUpdateTransientModifier(new AttributeModifier(
                    BLOOD_TITHE_ID, -2.0 * missing, AttributeModifier.Operation.ADD_VALUE));
            serverPlayer.setHealth(serverPlayer.getHealth());
        }
    }

    private static void reduce_cooldown(ServerPlayer serverPlayer, Item item, int ticks) {
        ItemStack stack = new ItemStack(item);
        String key = serverPlayer.getUUID() + ":" + item;

        if (!serverPlayer.getCooldowns().isOnCooldown(stack)) {
            COOLDOWN.remove(key);
        }
        else if (COOLDOWN.add(key) && serverPlayer.isHolding(s -> s.getItem() instanceof SinOfMaliceItem)) {
            serverPlayer.getCooldowns().addCooldown(stack, ticks);
        }
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                reduce_cooldown(player, Items.WIND_CHARGE, 10);
                reduce_cooldown(player, Items.GOLDEN_APPLE, 20*2);
                reduce_cooldown(player, Items.MACE, 20*30);
                Integer start = USED_AT.get(player.getUUID());
                if (start == null) continue;

                int missing = TITHED_HEARTS - (server.getTickCount() - start) / 60;
                setMissingHearts(player, missing);
                if (missing <= 0) USED_AT.remove(player.getUUID());
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, source) ->
                USED_AT.remove(entity.getUUID()));
    }
}
