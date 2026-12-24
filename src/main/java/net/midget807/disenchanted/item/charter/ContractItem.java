package net.midget807.disenchanted.item.charter;

import net.midget807.disenchanted.world.data.SavedCharterDelegateData;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.MinecraftServer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ContractItem extends Item {
    public ContractItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack handStack = player.getItemInHand(hand);
        MinecraftServer server = level.getServer();
        if (player.isShiftKeyDown() && server != null) {
            SavedCharterDelegateData delegateData = SavedCharterDelegateData.getDelegateData(server);
            delegateData.addDelegate(player.getUUID());
            ItemStack contract = new ItemStack(DisenchantedItems.SIGNED_CONTRACT);
            contract.set(DisenchantedDataComponents.SIGNED_CONTRACT_SUBTEXT, Component.translatable("item.disenchanted.charter.signed_contract.subtext.signed").append(player.getDisplayName()).withColor(TextColor.GRAY));
            player.setItemSlot(hand == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND, contract);
            level.playSound(null, player.getOnPos(), SoundEvents.UI_CARTOGRAPHY_TABLE_TAKE_RESULT, player.getSoundSource(), 1.0F, 1.0F);
            level.playSound(null, player.getOnPos(), SoundEvents.ENCHANTMENT_TABLE_USE, player.getSoundSource(), 1.0F, 1.0F);
        }
        return InteractionResult.SUCCESS;
    }
}
