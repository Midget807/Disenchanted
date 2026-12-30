package net.midget807.disenchanted.item.charter;

import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

import java.util.function.Consumer;

public class SignedContractItem extends Item {
    public SignedContractItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        Component subtext = itemStack.getOrDefault(DisenchantedDataComponents.SIGNED_CONTRACT_SUBTEXT, Component.translatable("item.disenchanted.charter.signed_contract.subtext.null"));
        builder.accept(subtext.copy().withStyle(ChatFormatting.GRAY));
    }
}
