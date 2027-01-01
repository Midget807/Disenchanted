package net.midget807.disenchanted.effect;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.midget807.disenchanted.registry.DisenchantedModEffects;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;

public class IllFatedEffect extends MobEffect {
    public IllFatedEffect(MobEffectCategory category, int colour) {
        super(category, colour);
    }

    public static InteractionResult attempt(Player player) {
        if (player instanceof ServerPlayer serverPlayer && serverPlayer.hasEffect(DisenchantedModEffects.ILL_FATED) && serverPlayer.getRandom().nextFloat() < 0.45F) {
            serverPlayer.containerMenu.sendAllDataToRemote();
            serverPlayer.level().playSound(
                    null,
                    serverPlayer.blockPosition(),
                    SoundEvents.CHAIN_BREAK,
                    SoundSource.MASTER,
                    1.0F,
                    0.9F
            );
            return InteractionResult.FAIL;
        }
        return InteractionResult.PASS;
    }

    public static void register() {
            AttackEntityCallback.EVENT.register((p, w, h, e, hit) -> attempt(p));
            UseItemCallback.EVENT.register((p, w, h) -> attempt(p));
            UseBlockCallback.EVENT.register((p, w, h, hit) -> p.getItemInHand(h).getItem() instanceof BlockItem ? attempt(p) : InteractionResult.PASS);
        }
    }
