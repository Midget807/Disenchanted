package net.midget807.disenchanted;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.midget807.disenchanted.datagen.*;

public class DisenchantedDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

		pack.addProvider(DisenchantedModelProvider::new);
		pack.addProvider(DisenchantedItemTagProvider::new);
		pack.addProvider(DisenchantedBlockTagProvider::new);
		pack.addProvider(DisenchantedDamageTypeTagProvider::new);
		pack.addProvider(DisenchantedRecipeProvider::new);
		pack.addProvider(DisenchantedLangProvider::new);
		pack.addProvider(DisenchantedBlockLootTableProvider::new);
		pack.addProvider(DisenchantedAdvancementProvider::new);
		pack.addProvider(DisenchantedSimpleLootTableProvider::new);
	}
}
