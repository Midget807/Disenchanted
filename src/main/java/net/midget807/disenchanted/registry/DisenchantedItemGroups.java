package net.midget807.disenchanted.registry;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.world.item.CreativeModeTabs;

import static net.midget807.disenchanted.registry.DisenchantedItems.*;
import static net.minecraft.world.item.Items.*;

public class DisenchantedItemGroups {

    public static void registerModItemGroups() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Item Groups");

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.insertBefore(NETHERITE_UPGRADE_SMITHING_TEMPLATE,
                    HARVEST_TABLET_FRAGMENT,
                    VAULT_TABLET_FRAGMENT,
                    FORTRESS_TABLET_FRAGMENT,
                    BASTION_TABLET_FRAGMENT,
                    OVERWORLD_TABLET,
                    UNDERWORLD_TABLET
            );
            output.insertBefore(NETHERITE_INGOT,
                    HEAVY_CRYSTAL
            );
            output.insertBefore(STICK,
                    CUT_LEATHER,
                    COPPER_PLATING,
                    GILDED_PLATING,
                    CHAIN_MAIL,
                    REINFORCED_IRON_PLATING,
                    ABYSSAL_FANG,
                    INFERNAL_SHARD,
                    FRACTURED_SHARD,
                    ENCHANTED_ECHO_SHARD,
                    HOLLOW_CRYSTAL,
                    HERETIC_CRYSTAL,
                    COVERTOUS_CRYSTAL,
                    GILDED_CRYSTAL
            );
            output.insertAfter(STRING,
                    HIGH_TENSILE_STRING
            );
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT).register(output -> {
            output.insertBefore(WOODEN_SWORD,
                    DRACONIAN_EDGE,
                    SCYLLA,
                    SKY_FRACTURE,
                    SHARD_OF_MALICE,
                    SHARD_OF_AVARICE,
                    SHARD_OF_CONCEIT
            );
            output.insertAfter(BOW, LONGBOW);
            output.insertAfter(CROSSBOW, HEAVY_CROSSBOW);
            output.accept(FROST_ARROW);
            output.accept(EXPLOSIVE_ARROW);
            output.accept(RICOCHET_ARROW);
            output.accept(MAGIC_ARROW);
            output.accept(ECHO_ARROW);
            output.insertBefore(LEATHER_HORSE_ARMOR, ARMOR_BOX);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.insertAfter(SHEARS, COBWEB_CLEANERS);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            output.insertAfter(MELON, DisenchantedBlocks.GLISTERING_MELON);
        });

    }
}
