package net.midget807.disenchanted.item.charter;

import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class EmptyEffigyItem extends Item {
    public static final int MAX_SOUL_COUNT = 20;

    public EmptyEffigyItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        if (itemStack.has(DisenchantedDataComponents.EFFIGY_SOUL_COUNT) && itemStack.getOrDefault(DisenchantedDataComponents.EFFIGY_SOUL_COUNT, 0) >= MAX_SOUL_COUNT) {
            EquipmentSlot slot = hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
            player.setItemSlot(slot, new ItemStack(DisenchantedItems.SOUL_EFFIGY, 1));
            level.playSound(null, player.blockPosition(), SoundEvents.CREAKING_DEATH, SoundSource.PLAYERS, 1.0F, 1.0F);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return stack.getOrDefault(DisenchantedDataComponents.EFFIGY_SOUL_COUNT, 0) > 0;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return stack.getOrDefault(DisenchantedDataComponents.EFFIGY_SOUL_COUNT, 0) >= MAX_SOUL_COUNT ? 0x7cf2f5 : 0x088f92;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return ((stack.getOrDefault(DisenchantedDataComponents.EFFIGY_SOUL_COUNT, 0) * 13) / MAX_SOUL_COUNT);
    }
}
