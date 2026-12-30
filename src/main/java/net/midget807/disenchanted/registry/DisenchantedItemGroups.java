package net.midget807.disenchanted.registry;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

import static net.midget807.disenchanted.registry.DisenchantedItems.*;
import static net.minecraft.world.item.Items.*;

public class DisenchantedItemGroups {

    public static final ResourceKey<CreativeModeTab> MAIN_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), DisenchantedMain.id("main")
    );
    public static final CreativeModeTab MAIN = register(MAIN_KEY, FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(FRACTURED_SHARD))
            .title(Component.translatable("creativeTab.disenchanted.main"))
            .displayItems((parameters, output) -> {
                output.accept(OVERWORLD_TABLET);
                output.accept(UNDERWORLD_TABLET);

                output.accept(HARVEST_TABLET_FRAGMENT);
                output.accept(VAULT_TABLET_FRAGMENT);
                output.accept(FORTRESS_TABLET_FRAGMENT);
                output.accept(BASTION_TABLET_FRAGMENT);

                output.accept(HEAVY_CRYSTAL);

                output.accept(CUT_LEATHER);
                output.accept(COPPER_PLATING);
                output.accept(GILDED_PLATING);
                output.accept(CHAIN_MAIL);
                output.accept(REINFORCED_IRON_PLATING);

                output.accept(DRACONIAN_EDGE);
                output.accept(SKY_FRACTURE);
                output.accept(SCYLLA);
                output.accept(AEROLITE_MACE);
                output.accept(SHARD_OF_MALICE);
                output.accept(SHARD_OF_AVARICE);
                output.accept(SHARD_OF_CONCEIT);

                output.accept(ABYSSAL_FANG);
                output.accept(INFERNAL_SHARD);
                output.accept(FRACTURED_SHARD);
                output.accept(AERIALITE_SHARD);
                output.accept(HOLLOW_CRYSTAL);
                output.accept(HERETIC_CRYSTAL);
                output.accept(COVERTOUS_CRYSTAL);
                output.accept(GILDED_CRYSTAL);
                output.accept(CRYSTALLISED_AFFINITY);
                output.accept(ENCHANTED_ECHO_SHARD);

                output.accept(HIGH_TENSILE_STRING);
                output.accept(LONGBOW);
                output.accept(HEAVY_CROSSBOW);
                output.accept(TERMINATOR);

                output.accept(FROST_ARROW);
                output.accept(EXPLOSIVE_ARROW);
                output.accept(WARP_ARROW);
                output.accept(RICOCHET_ARROW);
                output.accept(MAGIC_ARROW);
                output.accept(ECHO_ARROW);

                output.accept(COBWEB_CLEANERS);
                output.accept(ARMOR_BOX);

                output.accept(CONTRACT);
                output.accept(SIGNED_CONTRACT);
                output.accept(EMPTY_EFFIGY);
                output.accept(SOUL_EFFIGY);

            })
    );

    public static CreativeModeTab register(ResourceKey<CreativeModeTab> key, CreativeModeTab.Builder builder) {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key, builder.build());
        return builder.build();
    }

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

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.OP_BLOCKS).register(output -> {
            output.accept(DEBUGGER);
        });

    }
}
