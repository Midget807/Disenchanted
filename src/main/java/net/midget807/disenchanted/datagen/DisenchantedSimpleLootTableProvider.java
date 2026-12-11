package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.SimpleFabricLootTableSubProvider;
import net.midget807.disenchanted.registry.DisenchantedLootTables;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

public class DisenchantedSimpleLootTableProvider extends SimpleFabricLootTableSubProvider {
    public DisenchantedSimpleLootTableProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup, LootContextParamSets.CHEST);
    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> lootTableBiConsumer) {
        lootTableBiConsumer.accept(DisenchantedLootTables.GAMBLE_SMALL, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(2)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(3)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(5)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(5)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2))) //get rekt
                        .add(LootItem.lootTableItem(Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(2)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(2)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                ));

        lootTableBiConsumer.accept(DisenchantedLootTables.GAMBLE_LARGE, LootTable.lootTable()
                .withPool(LootPool.lootPool()
                        .setRolls(ContextIntProviders.exactly(1))
                        .add(LootItem.lootTableItem(Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(1)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(1)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        .add(LootItem.lootTableItem(Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(1)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                        //.add(LootItem.lootTableItem(Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(1)).apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(2)))
                ));
    }

    @Override
    public void run() {
        this.generate((key, builder) -> {
        });
    }
}
