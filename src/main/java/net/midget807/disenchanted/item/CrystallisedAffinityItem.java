package net.midget807.disenchanted.item;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class CrystallisedAffinityItem extends Item {
    private static final double MAX_HEALTH = 26.0;

    public CrystallisedAffinityItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        if (!(user instanceof ServerPlayer player)) return InteractionResult.SUCCESS;

        AttributeInstance health = player.getAttribute(Attributes.MAX_HEALTH);
        if (health.getBaseValue() >= MAX_HEALTH) {
            player.sendOverlayMessage(Component.literal("You cannot gain any more hearts"));
            return InteractionResult.FAIL;
        }

        health.setBaseValue(Math.min(MAX_HEALTH, health.getBaseValue() + 2.0));
        player.heal(2.0F);
        player.getItemInHand(hand).consume(1, player);
        level.playSound(
                null,
                player.blockPosition(),
                SoundEvents.TOTEM_USE,
                SoundSource.MASTER,
                1.0F,
                1.0F
        );
        return InteractionResult.SUCCESS;
    }
}