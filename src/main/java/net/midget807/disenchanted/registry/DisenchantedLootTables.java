package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class DisenchantedLootTables {
    public static ResourceKey<LootTable> GAMBLE_SMALL = ResourceKey.create(Registries.LOOT_TABLE, DisenchantedMain.id("chests/gamble_small"));
    public static ResourceKey<LootTable> GAMBLE_LARGE = ResourceKey.create(Registries.LOOT_TABLE, DisenchantedMain.id("chests/gamble_large"));
}
