package net.midget807.disenchanted.item.custom;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class InfernalShardItem extends Item {
    public InfernalShardItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {

        ItemStack itemStack = player.getItemInHand(hand);

        if (level instanceof ServerLevel) {
            level.playSound(
                    null,
                    player.getX(),
                    player.getY(),
                    player.getZ(),
                    SoundEvents.END_PORTAL_SPAWN,
                    SoundSource.MASTER,
                    1.0F,
                    0.8F
            );
            level.playSound(
                    null,
                    player.getX(),
                    player.getY(),
                    player.getZ(),
                    SoundEvents.TOTEM_USE,
                    SoundSource.MASTER,
                    1.0F,
                    0.5F
            );

            ItemStack gunpowder = new ItemStack(Items.GUNPOWDER);
            gunpowder.set(DataComponents.CUSTOM_NAME, Component.literal("Enchanted Dust").withStyle(style -> style.withItalic(false))
            );

            player.setItemInHand(hand, gunpowder);
        }

        return InteractionResult.SUCCESS;

    }
}
