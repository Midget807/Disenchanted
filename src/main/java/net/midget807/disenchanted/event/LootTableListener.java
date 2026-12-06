package net.midget807.disenchanted.event;

import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.Consumer;

public class LootTableListener {
    public static void execute() {
        LootTableEvents.MODIFY.register(LootTableListener::modifyLootTables);
    }

    private static void modifyLootTables(ResourceKey<LootTable> key, LootTable.Builder builder, LootTableSource source, HolderLookup.Provider provider) {

        // Example
        addLoot("blocks/tnt", key, pool -> {
             pool
                     .setRolls(ContextIntProviders.exactly(1))
                     .when(LootItemRandomChanceCondition.randomChance(0.25f))
                     .add(LootItem.lootTableItem(DisenchantedItems.ABYSSOPALEGIC_SHARD))
                     .apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 2)).build());
             builder.pool(pool.build());
        });

        addLoot("blocks/wheat", key, pool -> {
            pool
                    .setRolls(ContextIntProviders.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.01f))
                    .add(LootItem.lootTableItem(DisenchantedItems.HARVEST_TABLET_FRAGMENT))
                    .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)).build());
            builder.pool(pool.build());
        });

        addLoot("blocks/carrots", key, pool -> {
            pool
                    .setRolls(ContextIntProviders.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.01f))
                    .add(LootItem.lootTableItem(DisenchantedItems.HARVEST_TABLET_FRAGMENT))
                    .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)).build());
            builder.pool(pool.build());
        });

        addLoot("blocks/potatoes", key, pool -> {
            pool
                    .setRolls(ContextIntProviders.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.01f))
                    .add(LootItem.lootTableItem(DisenchantedItems.HARVEST_TABLET_FRAGMENT))
                    .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)).build());
            builder.pool(pool.build());
        });

        addLoot("blocks/beetroots", key, pool -> {
            pool
                    .setRolls(ContextIntProviders.exactly(1))
                    .when(LootItemRandomChanceCondition.randomChance(0.01f))
                    .add(LootItem.lootTableItem(DisenchantedItems.HARVEST_TABLET_FRAGMENT))
                    .apply(SetItemCountFunction.setCount(ContextIntProviders.exactly(1)).build());
            builder.pool(pool.build());
        });
    }

    private static void addLoot(String name, ResourceKey<LootTable> key, Consumer<LootPool.Builder> pool) {
        if (key.identifier().equals(Identifier.withDefaultNamespace(name))) {
            pool.accept(LootPool.lootPool());
        }
    }
}
