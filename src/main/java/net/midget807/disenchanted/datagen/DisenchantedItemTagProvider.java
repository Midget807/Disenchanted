package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

import static net.midget807.disenchanted.util.DisenchantedTags.Items.*;

public class DisenchantedItemTagProvider extends FabricTagsProvider.ItemTagsProvider {

    public DisenchantedItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(EMPTY_TAG);

        tag(DIAMOND_SMITHING_UPGRADE_TEMPLATES).add(
                DisenchantedItems.getResourceKey(DisenchantedItems.OVERWORLD_TABLET)
        );

        tag(TABLET_FRAGMENTS).add(
                DisenchantedItems.getResourceKey(DisenchantedItems.HARVEST_TABLET_FRAGMENT),
                DisenchantedItems.getResourceKey(DisenchantedItems.VAULT_TABLET_FRAGMENT),
                DisenchantedItems.getResourceKey(DisenchantedItems.FORTRESS_TABLET_FRAGMENT),
                DisenchantedItems.getResourceKey(DisenchantedItems.BASTION_TABLET_FRAGMENT)
        );

        tag(SAPLINGS).add(
                DisenchantedItems.getResourceKey(Items.OAK_SAPLING),
                DisenchantedItems.getResourceKey(Items.SPRUCE_SAPLING),
                DisenchantedItems.getResourceKey(Items.BIRCH_SAPLING),
                DisenchantedItems.getResourceKey(Items.JUNGLE_SAPLING),
                DisenchantedItems.getResourceKey(Items.ACACIA_SAPLING),
                DisenchantedItems.getResourceKey(Items.DARK_OAK_SAPLING),
                DisenchantedItems.getResourceKey(Items.CHERRY_SAPLING),
                DisenchantedItems.getResourceKey(Items.PALE_OAK_SAPLING),
                DisenchantedItems.getResourceKey(Items.POPLAR_SAPLING),
                DisenchantedItems.getResourceKey(Items.MANGROVE_PROPAGULE)
        );

        tag(SHELLS).add(
                DisenchantedItems.getResourceKey(Items.ARMADILLO_SCUTE),
                DisenchantedItems.getResourceKey(Items.TURTLE_SCUTE),
                DisenchantedItems.getResourceKey(Items.NAUTILUS_SHELL)
        );

        tag(OBTAINABLE_SPAWN_EGGS).add(
                DisenchantedItems.getResourceKey(Items.PIG_SPAWN_EGG),
                DisenchantedItems.getResourceKey(Items.CHICKEN_SPAWN_EGG),
                DisenchantedItems.getResourceKey(Items.COW_SPAWN_EGG),
                DisenchantedItems.getResourceKey(Items.SHEEP_SPAWN_EGG),
                DisenchantedItems.getResourceKey(Items.HORSE_SPAWN_EGG),
                DisenchantedItems.getResourceKey(Items.VILLAGER_SPAWN_EGG)

        );

        tag(ARMOR_PLATING).add(
                DisenchantedItems.getResourceKey(DisenchantedItems.CUT_LEATHER),
                DisenchantedItems.getResourceKey(DisenchantedItems.CHAIN_MAIL),
                DisenchantedItems.getResourceKey(DisenchantedItems.COPPER_PLATING),
                DisenchantedItems.getResourceKey(DisenchantedItems.GILDED_PLATING),
                DisenchantedItems.getResourceKey(DisenchantedItems.REINFORCED_IRON_PLATING)
        );

        tag(UNBREAKABLE)
                .addTag(WOODEN_TOOLS)
                .addTag(STONE_TOOLS)
                .addTag(COPPER_TOOLS)
                .addTag(GOLDEN_TOOLS)
                .addTag(DIAMOND_TOOLS)
                .addTag(NETHERITE_TOOLS)

                .addTag(WOODEN_WEAPONS)
                .addTag(STONE_WEAPONS)
                .addTag(COPPER_WEAPONS)
                .addTag(GOLDEN_WEAPONS)
                .addTag(DIAMOND_WEAPONS)
                .addTag(NETHERITE_WEAPONS)

                .addTag(LEATHER_ARMOR)
                .addTag(CHAINMAIL_ARMOR)
                .addTag(IRON_ARMOR)
                .addTag(COPPER_ARMOR)
                .addTag(GOLDEN_ARMOR)
                .addTag(DIAMOND_ARMOR)
                .addTag(NETHERITE_ARMOR)
                .addTag(OTHER_TOOLS);

        tag(WOODEN_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.WOODEN_AXE),
                DisenchantedItems.getResourceKey(Items.WOODEN_HOE),
                DisenchantedItems.getResourceKey(Items.WOODEN_PICKAXE),
                DisenchantedItems.getResourceKey(Items.WOODEN_SHOVEL)
        );
        tag(STONE_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.STONE_AXE),
                DisenchantedItems.getResourceKey(Items.STONE_HOE),
                DisenchantedItems.getResourceKey(Items.STONE_PICKAXE),
                DisenchantedItems.getResourceKey(Items.STONE_SHOVEL)
        );
        tag(COPPER_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.COPPER_AXE),
                DisenchantedItems.getResourceKey(Items.COPPER_HOE),
                DisenchantedItems.getResourceKey(Items.COPPER_PICKAXE),
                DisenchantedItems.getResourceKey(Items.COPPER_SHOVEL)
        );
        tag(GOLDEN_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.GOLDEN_AXE),
                DisenchantedItems.getResourceKey(Items.GOLDEN_HOE),
                DisenchantedItems.getResourceKey(Items.GOLDEN_PICKAXE),
                DisenchantedItems.getResourceKey(Items.GOLDEN_SHOVEL)
        );
        tag(IRON_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.IRON_AXE),
                DisenchantedItems.getResourceKey(Items.IRON_HOE),
                DisenchantedItems.getResourceKey(Items.IRON_PICKAXE),
                DisenchantedItems.getResourceKey(Items.IRON_SHOVEL)
        );
        tag(DIAMOND_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.DIAMOND_AXE),
                DisenchantedItems.getResourceKey(Items.DIAMOND_HOE),
                DisenchantedItems.getResourceKey(Items.DIAMOND_PICKAXE),
                DisenchantedItems.getResourceKey(Items.DIAMOND_SHOVEL)
        );
        tag(NETHERITE_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.NETHERITE_AXE),
                DisenchantedItems.getResourceKey(Items.NETHERITE_HOE),
                DisenchantedItems.getResourceKey(Items.NETHERITE_PICKAXE),
                DisenchantedItems.getResourceKey(Items.NETHERITE_SHOVEL)
        );

        tag(WOODEN_WEAPONS).add(
                DisenchantedItems.getResourceKey(Items.WOODEN_SWORD),
                DisenchantedItems.getResourceKey(Items.WOODEN_SPEAR)
        );
        tag(STONE_WEAPONS).add(
                DisenchantedItems.getResourceKey(Items.STONE_SWORD),
                DisenchantedItems.getResourceKey(Items.STONE_SPEAR)
        );
        tag(COPPER_WEAPONS).add(
                DisenchantedItems.getResourceKey(Items.COPPER_SWORD),
                DisenchantedItems.getResourceKey(Items.COPPER_SPEAR)
        );
        tag(GOLDEN_WEAPONS).add(
                DisenchantedItems.getResourceKey(Items.GOLDEN_SWORD),
                DisenchantedItems.getResourceKey(Items.GOLDEN_SPEAR)
        );
        tag(IRON_WEAPONS).add(
                DisenchantedItems.getResourceKey(Items.IRON_SWORD),
                DisenchantedItems.getResourceKey(Items.IRON_SPEAR)
        );
        tag(DIAMOND_WEAPONS).add(
                DisenchantedItems.getResourceKey(Items.DIAMOND_SWORD),
                DisenchantedItems.getResourceKey(Items.DIAMOND_SPEAR)
        );
        tag(NETHERITE_WEAPONS).add(
                DisenchantedItems.getResourceKey(Items.NETHERITE_SWORD),
                DisenchantedItems.getResourceKey(Items.NETHERITE_SPEAR)
        );

        tag(LEATHER_ARMOR).add(
                DisenchantedItems.getResourceKey(Items.LEATHER_BOOTS),
                DisenchantedItems.getResourceKey(Items.LEATHER_LEGGINGS),
                DisenchantedItems.getResourceKey(Items.LEATHER_CHESTPLATE),
                DisenchantedItems.getResourceKey(Items.LEATHER_HELMET)
        );
        tag(CHAINMAIL_ARMOR).add(
                DisenchantedItems.getResourceKey(Items.CHAINMAIL_BOOTS),
                DisenchantedItems.getResourceKey(Items.CHAINMAIL_LEGGINGS),
                DisenchantedItems.getResourceKey(Items.CHAINMAIL_CHESTPLATE),
                DisenchantedItems.getResourceKey(Items.CHAINMAIL_HELMET)
        );
        tag(COPPER_ARMOR).add(
                DisenchantedItems.getResourceKey(Items.COPPER_BOOTS),
                DisenchantedItems.getResourceKey(Items.COPPER_LEGGINGS),
                DisenchantedItems.getResourceKey(Items.COPPER_CHESTPLATE),
                DisenchantedItems.getResourceKey(Items.COPPER_HELMET)
        );
        tag(GOLDEN_ARMOR).add(
                DisenchantedItems.getResourceKey(Items.GOLDEN_BOOTS),
                DisenchantedItems.getResourceKey(Items.GOLDEN_LEGGINGS),
                DisenchantedItems.getResourceKey(Items.GOLDEN_CHESTPLATE),
                DisenchantedItems.getResourceKey(Items.GOLDEN_HELMET)
        );
        tag(IRON_ARMOR).add(
                DisenchantedItems.getResourceKey(Items.IRON_BOOTS),
                DisenchantedItems.getResourceKey(Items.IRON_LEGGINGS),
                DisenchantedItems.getResourceKey(Items.IRON_CHESTPLATE),
                DisenchantedItems.getResourceKey(Items.IRON_HELMET)
        );
        tag(DIAMOND_ARMOR).add(
                DisenchantedItems.getResourceKey(Items.DIAMOND_BOOTS),
                DisenchantedItems.getResourceKey(Items.DIAMOND_LEGGINGS),
                DisenchantedItems.getResourceKey(Items.DIAMOND_CHESTPLATE),
                DisenchantedItems.getResourceKey(Items.DIAMOND_HELMET)
        );
        tag(NETHERITE_ARMOR).add(
                DisenchantedItems.getResourceKey(Items.NETHERITE_BOOTS),
                DisenchantedItems.getResourceKey(Items.NETHERITE_LEGGINGS),
                DisenchantedItems.getResourceKey(Items.NETHERITE_CHESTPLATE),
                DisenchantedItems.getResourceKey(Items.NETHERITE_HELMET)
        );
        tag(OTHER_TOOLS).add(
                DisenchantedItems.getResourceKey(Items.BOW),
                DisenchantedItems.getResourceKey(Items.BRUSH),
                DisenchantedItems.getResourceKey(Items.CARROT_ON_A_STICK),
                DisenchantedItems.getResourceKey(Items.CROSSBOW),
                DisenchantedItems.getResourceKey(Items.FISHING_ROD),
                DisenchantedItems.getResourceKey(Items.FLINT_AND_STEEL),
                DisenchantedItems.getResourceKey(Items.MACE),
                DisenchantedItems.getResourceKey(Items.SHEARS),
                DisenchantedItems.getResourceKey(Items.SHIELD),
                DisenchantedItems.getResourceKey(Items.TRIDENT),
                DisenchantedItems.getResourceKey(Items.WARPED_FUNGUS_ON_A_STICK)
        );

        tag(MYTHICS).add(
                DisenchantedItems.getResourceKey(DisenchantedItems.SCYLLA),
                DisenchantedItems.getResourceKey(DisenchantedItems.DRACONIAN_EDGE),
                DisenchantedItems.getResourceKey(DisenchantedItems.SKY_FRACTURE)
        );

        tag(ALL_TOOLS_AND_WEAPONS)
                .addTag(WOODEN_TOOLS)
                .addTag(WOODEN_WEAPONS)
                .addTag(STONE_TOOLS)
                .addTag(STONE_WEAPONS)
                .addTag(COPPER_TOOLS)
                .addTag(COPPER_WEAPONS)
                .addTag(IRON_TOOLS)
                .addTag(IRON_WEAPONS)
                .addTag(GOLDEN_TOOLS)
                .addTag(GOLDEN_WEAPONS)
                .addTag(DIAMOND_TOOLS)
                .addTag(DIAMOND_WEAPONS)
                .addTag(NETHERITE_TOOLS)
                .addTag(NETHERITE_WEAPONS)
                .addTag(OTHER_TOOLS)
                .addTag(MYTHICS)
        ;

    }

}
