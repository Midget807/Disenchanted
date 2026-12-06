package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class DisenchantedAdvancementProvider extends FabricAdvancementProvider {

    public DisenchantedAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> output) {
        var items = registryLookup.lookupOrThrow(Registries.ITEM);
        var blocks = registryLookup.lookupOrThrow(Registries.BLOCK);

        generateMythicAdvancements(items, blocks, output);

        overrideVanillaStoryAdvancements(registryLookup, output);

    }

    private void generateMythicAdvancements(HolderLookup.RegistryLookup<Item> items, HolderLookup.RegistryLookup<Block> blocks, Consumer<AdvancementHolder> output) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .rootDisplay(
                        DisenchantedItems.OVERWORLD_TABLET,
                        Component.translatable("advancements.disenchanted.mythics.root.title"),
                        Component.translatable("advancements.disenchanted.mythics.root.description"),
                        DisenchantedMain.id("gui/advancements/background/mythics"),
                        AdvancementType.TASK,
                        false,
                        false,
                        false
                )
                .addCriterion("has_amethyst", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(items, Items.AMETHYST_SHARD)))
                .save(output, DisenchantedMain.id("mythic/root"));
    }

    private void overrideVanillaStoryAdvancements(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> output) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .rootDisplay(
                        Items.NETHERITE_BLOCK,
                        Component.translatable("advancements.story.root.title"),
                        Component.translatable("advancements.story.root.description"),
                        Identifier.withDefaultNamespace("gui/advancements/backgrounds/stone"),
                        AdvancementType.TASK,
                        false,
                        false,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/root"));
        AdvancementHolder mineStone = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        Items.WOODEN_PICKAXE,
                        Component.translatable("advancements.story.mine_stone.title"),
                        Component.translatable("advancements.story.mine_stone.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/mine_stone"));
        AdvancementHolder upgradeTools = Advancement.Builder.advancement()
                .parent(mineStone)
                .display(
                        Items.STONE_PICKAXE,
                        Component.translatable("advancements.story.upgrade_tools.title"),
                        Component.translatable("advancements.story.upgrade_tools.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/upgrade_tools"));
        AdvancementHolder smeltIron = Advancement.Builder.advancement()
                .parent(upgradeTools)
                .display(
                        Items.IRON_INGOT,
                        Component.translatable("advancements.story.smelt_iron.title"),
                        Component.translatable("advancements.story.smelt_iron.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/smelt_iron"));
        AdvancementHolder ironTools = Advancement.Builder.advancement()
                .parent(smeltIron)
                .display(
                        Items.IRON_PICKAXE,
                        Component.translatable("advancements.story.iron_tools.title"),
                        Component.translatable("advancements.story.iron_tools.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/iron_tools"));
        AdvancementHolder mineDiamond = Advancement.Builder.advancement()
                .parent(ironTools)
                .display(
                        Items.DIAMOND,
                        Component.translatable("advancements.story.mine_diamond.title"),
                        Component.translatable("advancements.story.mine_diamond.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/mine_diamond"));
        AdvancementHolder lavaBucket = Advancement.Builder.advancement()
                .parent(smeltIron)
                .display(
                        Items.LAVA_BUCKET,
                        Component.translatable("advancements.story.lava_bucket.title"),
                        Component.translatable("advancements.story.lava_bucket.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/lava_bucket"));
        AdvancementHolder obtainArmor = Advancement.Builder.advancement()
                .parent(smeltIron)
                .display(
                        Items.IRON_CHESTPLATE,
                        Component.translatable("advancements.story.obtain_armor.title"),
                        Component.translatable("advancements.story.obtain_armor.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/obtain_armor"));
        Advancement.Builder.advancement()
                .parent(mineDiamond)
                .display(
                        Items.ENCHANTED_BOOK,
                        Component.translatable("advancements.story.enchant_item.title"),
                        Component.translatable("advancements.story.enchant_item.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/enchant_item"));
        AdvancementHolder formObsidian = Advancement.Builder.advancement()
                .parent(lavaBucket)
                .display(
                        Items.OBSIDIAN,
                        Component.translatable("advancements.story.form_obsidian.title"),
                        Component.translatable("advancements.story.form_obsidian.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/form_obsidian"));
        Advancement.Builder.advancement()
                .parent(obtainArmor)
                .display(
                        Items.SHIELD,
                        Component.translatable("advancements.story.deflect_arrow.title"),
                        Component.translatable("advancements.story.deflect_arrow.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/deflect_arrow"));
        Advancement.Builder.advancement()
                .parent(mineDiamond)
                .display(
                        Items.DIAMOND_CHESTPLATE,
                        Component.translatable("advancements.story.shiny_gear.title"),
                        Component.translatable("advancements.story.shiny_gear.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/shiny_gear"));
        AdvancementHolder enterTheNether = Advancement.Builder.advancement()
                .parent(formObsidian)
                .display(
                        Items.FLINT_AND_STEEL,
                        Component.translatable("advancements.story.enter_the_nether.title"),
                        Component.translatable("advancements.story.enter_the_nether.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/enter_the_nether"));
        Advancement.Builder.advancement()
                .parent(enterTheNether)
                .display(
                        Items.GOLDEN_APPLE,
                        Component.translatable("advancements.story.cure_zombie_villager.title"),
                        Component.translatable("advancements.story.cure_zombie_villager.description"),
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/cure_zombie_villager"));
        AdvancementHolder followEnderEye = Advancement.Builder.advancement()
                .parent(enterTheNether)
                .display(
                        Items.ENDER_EYE,
                        Component.translatable("advancements.story.follow_ender_eye.title"),
                        Component.translatable("advancements.story.follow_ender_eye.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/follow_ender_eye"));
        Advancement.Builder.advancement()
                .parent(followEnderEye)
                .display(
                        Items.END_STONE,
                        Component.translatable("advancements.story.enter_the_end.title"),
                        Component.translatable("advancements.story.enter_the_end.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("crafting_table", InventoryChangeTrigger.TriggerInstance.hasItems(ItemPredicate.Builder.item().of(registryLookup.lookupOrThrow(Registries.ITEM), DisenchantedTags.Items.EMPTY_TAG)))
                .save(output, Identifier.withDefaultNamespace("story/enter_the_end"));
    }

}
