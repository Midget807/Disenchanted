package net.midget807.disenchanted.registry;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class DisenchantedLootTables {
    public static ResourceKey<LootTable> INSPIRATION_TABLE = ResourceKey.create(Registries.LOOT_TABLE, DisenchantedMain.id("chests/inspiration_table"));
}
