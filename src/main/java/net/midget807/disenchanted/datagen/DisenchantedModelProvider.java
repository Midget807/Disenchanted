package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import static net.midget807.disenchanted.registry.DisenchantedItems.*;
import static net.minecraft.client.data.models.model.ModelTemplates.*;

public class DisenchantedModelProvider extends FabricModelProvider {
    public DisenchantedModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators) {
        blockModelGenerators.createTrivialBlock(DisenchantedBlocks.GLISTERING_MELON, TexturedModel.COLUMN);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators) {
        itemModelGenerators.generateFlatItem(DEBUGGER, Items.STICK, FLAT_ITEM);

        itemModelGenerators.generateFlatItem(HARVEST_TABLET_FRAGMENT, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(VAULT_TABLET_FRAGMENT, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(FORTRESS_TABLET_FRAGMENT, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(BASTION_TABLET_FRAGMENT, FLAT_ITEM);

        itemModelGenerators.generateFlatItem(OVERWORLD_TABLET, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(UNDERWORLD_TABLET, FLAT_ITEM);

        itemModelGenerators.generateFlatItem(HEAVY_CRYSTAL, FLAT_ITEM);

        itemModelGenerators.generateFlatItem(CUT_LEATHER, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(COPPER_PLATING, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(GILDED_PLATING, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(CHAIN_MAIL, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(REINFORCED_IRON_PLATING, FLAT_ITEM);

        this.generateWithCustomHandModel(itemModelGenerators, DRACONIAN_EDGE);
        this.generateWithCustomHandModel(itemModelGenerators, SKY_FRACTURE);
        this.generateWithCustomHandModel(itemModelGenerators, SCYLLA);

        itemModelGenerators.generateFlatItem(INFERNAL_SHARD, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ABYSSAL_FANG, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(FRACTURED_SHARD, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(CRYSTALLISED_AFFINITY, FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ENCHANTED_ECHO_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(HOLLOW_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(HERETIC_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(SHARD_OF_MALICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(COVERTOUS_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(SHARD_OF_AVARICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(GILDED_CRYSTAL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(SHARD_OF_CONCEIT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateBow(LONGBOW);
        itemModelGenerators.generateCrossbow(HEAVY_CROSSBOW);
        itemModelGenerators.generateBow(TERMINATOR);
        itemModelGenerators.createFlatItemModel(TERMINATOR, BOW);
        itemModelGenerators.generateFlatItem(HIGH_TENSILE_STRING, FLAT_ITEM);
        itemModelGenerators.createFlatItemModel(HEAVY_CROSSBOW, CROSSBOW);
        itemModelGenerators.generateFlatItem(FROST_ARROW, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(EXPLOSIVE_ARROW, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(RICOCHET_ARROW, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(MAGIC_ARROW, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ECHO_ARROW, FLAT_ITEM);

        itemModelGenerators.generateFlatItem(COBWEB_CLEANERS, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ARMOR_BOX, FLAT_ITEM);
        this.generateCustomPotion(itemModelGenerators, TWO_SPLASH_POTION_BUNDLE, "two");
        this.generateCustomPotion(itemModelGenerators, THREE_SPLASH_POTION_BUNDLE, "three");

        itemModelGenerators.generateFlatItem(CONTRACT, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(SIGNED_CONTRACT, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(EMPTY_EFFIGY, FLAT_ITEM);
        itemModelGenerators.generateFlatItem(SOUL_EFFIGY, FLAT_ITEM);

    }

    public void generateCustomPotion(ItemModelGenerators itemModelGenerators, Item item, String numberOfOverlays) {
        Identifier model = itemModelGenerators.generateLayeredItem(item, new Material(DisenchantedMain.id("item/" + numberOfOverlays + "_potion_overlay")), TextureMapping.getItemTexture(item));
        itemModelGenerators.addPotionTint(item, model);
    }

    /** Generates the 16x16 GUI model and allows for a custom handheld model to be used. Append "_handheld" to assign the desired model JSON.
     * <blockquote><pre>
     *     Generated:
     *     "custom_mod:models/item/custom_item.json" -> GUI
     *     Manual:
     *     "custom_mod:models/item/custom_item_handheld.json" -> Handheld
     * </pre></blockquote>
     * */
    public void generateWithCustomHandModel(ItemModelGenerators itemModelGenerators, Item item) {
        ItemModel.Unbaked flatModel = ItemModelUtils.plainModel(itemModelGenerators.createFlatItemModel(item, FLAT_ITEM));
        ItemModel.Unbaked handModel = ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(item, "_handheld"));
        itemModelGenerators.itemModelOutput.accept(item, ItemModelGenerators.createFlatModelDispatch(flatModel, handModel));
    }
}
