package net.midget807.disenchanted.event;

import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.component.ExpandableTooltip;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import org.w3c.dom.Attr;

import java.util.List;

public class DisenchantedItemComponentListener { public static void execute() {
        DefaultItemComponentEvents.MODIFY.register(context -> {
            context.modify(DisenchantedItems.OVERWORLD_TABLET, builder -> modifyOverworldTablet(builder));
            context.modify(DisenchantedItems.UNDERWORLD_TABLET, builder -> modifyUnderworldTablet(builder));

            context.modify(DisenchantedItems.DRACONIAN_EDGE, builder -> modifyFirebirb(builder));
            context.modify(DisenchantedItems.SCYLLA, builder -> modifyDigdag(builder));
            context.modify(DisenchantedItems.SKY_FRACTURE, builder -> modifySkyFracture(builder));
            context.modify(DisenchantedItems.ABYSSOPALEGIC_SHARD, builder -> modifyAbyssopalegicShard(builder));
            context.modify(DisenchantedItems.INFERNAL_SHARD, builder -> modifyInfernalShard(builder));
            context.modify(DisenchantedItems.FRACTURED_SHARD, builder -> modifyFracturedShard(builder));
            context.modify(DisenchantedItems.AERIALITE_SHARD, builder -> modifyAerialiteShard(builder));
            context.modify(DisenchantedItems.CRYSTALLISED_AFFINITY, builder -> modifyCrystallisedAffinity(builder));

            BuiltInRegistries.ITEM.forEach(item -> {
                ItemStack stack = new ItemStack(item);
                if (stack.get(DataComponents.TOOL) != null || stack.get(DataComponents.WEAPON) != null || stack.is(DisenchantedTags.Items.UNBREAKABLE)) {
                    // Makes all tools and weapons, and items in the Unbreakable tag unbreakable
                    context.modify(item, builder -> builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE));

                    // Tool material base modifiers
                    if (stack.is(DisenchantedTags.Items.DIAMOND_TOOLS) && stack.get(DataComponents.ATTRIBUTE_MODIFIERS) != null) {
                        ItemAttributeModifiers itemAttributeModifiers = stack.get(DataComponents.ATTRIBUTE_MODIFIERS)
                                .withModifierAdded(
                                        Attributes.MINING_EFFICIENCY,
                                        new AttributeModifier(DisenchantedMain.id("tool_efficiency"), 26.0, AttributeModifier.Operation.ADD_VALUE),
                                        EquipmentSlotGroup.MAINHAND
                                );
                        context.modify(item, builder -> builder.set(DataComponents.ATTRIBUTE_MODIFIERS, itemAttributeModifiers));
                    }
                }
            });
        });
    }

    private static void modifyUnderworldTablet(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, new ExpandableTooltip(List.of(
                Component.translatable("item.disenchanted.lore.underworld_tablet").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));
        //builder.set(
        //        DisenchantedDataComponents.EXPANDABLE_TOOLTIP,
        //        builder.getOrDefault(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, ExpandableTooltip.DEFAULT)
        //                .withLines(
        //                        Component.translatable("item.disenchanted.lore.overworld_tablet_line3").withStyle(Style.EMPTY.withColor(ChatFormatting.RED).withBold(true))
        //                )
        //);
    }

    private static void modifyOverworldTablet(DataComponentMap.Builder builder) {
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, new ExpandableTooltip(List.of(
                Component.translatable("item.disenchanted.lore.overworld_tablet").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));
    }

    private static void modifyFirebirb(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);

    }

    private static void modifyDigdag(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);

    }

    private static void modifySkyFracture(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.EPIC);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DataComponents.UNBREAKABLE, Unit.INSTANCE);

    }

    private static void modifyAbyssopalegicShard(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.RARE);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, new ExpandableTooltip(List.of(
                Component.translatable("item.disenchanted.lore.abyssopalegic_shard").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));

    }

    private static void modifyInfernalShard(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.RARE);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, new ExpandableTooltip(List.of(
                Component.translatable("item.disenchanted.lore.infernal_shard").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));

    }

    private static void modifyFracturedShard(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.RARE);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, new ExpandableTooltip(List.of(
                Component.translatable("item.disenchanted.lore.fractured_shard").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));

    }

    private static void modifyAerialiteShard(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.RARE);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, new ExpandableTooltip(List.of(
                Component.translatable("item.disenchanted.lore.aerialite_shard").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));

    }

    private static void modifyCrystallisedAffinity(DataComponentMap.Builder builder) {

        builder.set(DataComponents.RARITY, Rarity.RARE);
        builder.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        builder.set(DisenchantedDataComponents.EXPANDABLE_TOOLTIP, new ExpandableTooltip(List.of(
                Component.translatable("item.disenchanted.lore.crystallised_affinity").withStyle(Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))
        )));

    }
}
