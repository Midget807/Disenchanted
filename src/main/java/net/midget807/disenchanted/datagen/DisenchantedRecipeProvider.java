package net.midget807.disenchanted.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.datagen.builder.FletchingCraftingRecipeBuilder;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeProvider.getItemName;

public class DisenchantedRecipeProvider extends FabricRecipeProvider {
    public DisenchantedRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> bootstrapContext, BootstrapContext<Advancement> bootstrapContext1) {
        return new RecipeProvider(bootstrapContext, bootstrapContext1) {
            @Override
            public void buildRecipes() {
                /*
                this.diamondSmithing(Items.IRON_CHESTPLATE, RecipeCategory.COMBAT, Items.DIAMOND_CHESTPLATE);
                this.diamondSmithing(Items.IRON_LEGGINGS, RecipeCategory.COMBAT, Items.DIAMOND_LEGGINGS);
                this.diamondSmithing(Items.IRON_HELMET, RecipeCategory.COMBAT, Items.DIAMOND_HELMET);
                this.diamondSmithing(Items.IRON_BOOTS, RecipeCategory.COMBAT, Items.DIAMOND_BOOTS);
                this.diamondSmithing(Items.IRON_SWORD, RecipeCategory.COMBAT, Items.DIAMOND_SWORD);
                this.diamondSmithing(Items.IRON_SPEAR, RecipeCategory.COMBAT, Items.DIAMOND_SPEAR);
                this.diamondSmithing(Items.IRON_AXE, RecipeCategory.TOOLS, Items.DIAMOND_AXE);
                this.diamondSmithing(Items.IRON_PICKAXE, RecipeCategory.TOOLS, Items.DIAMOND_PICKAXE);
                this.diamondSmithing(Items.IRON_HOE, RecipeCategory.TOOLS, Items.DIAMOND_HOE);
                this.diamondSmithing(Items.IRON_SHOVEL, RecipeCategory.TOOLS, Items.DIAMOND_SHOVEL);
                */

                FletchingCraftingRecipeBuilder.fletching(Ingredient.of(Items.STICK), Ingredient.of(Items.FEATHER), Ingredient.of(Items.FLINT), Items.ARROW, 16)
                        .unlocks("has_stick", this.has(Items.STICK))
                        .unlocks("has_feather", has(Items.FEATHER))
                        .unlocks("has_flint", has(Items.FLINT))
                        .save(this.output, DisenchantedMain.id(getItemName(Items.ARROW) + "_fletching").toString());

                this.shapeless(RecipeCategory.MISC, Items.LEATHER, 1).requires(Items.RABBIT_HIDE, 2).unlockedBy("has_rabbit_hide", this.has(Items.RABBIT_HIDE)).save(this.output);
                this.shapeless(RecipeCategory.MISC, Items.STRING, 4).requires(ItemTags.WOOL).unlockedBy("has_wool", this.has(ItemTags.WOOL)).save(this.output);
                this.shapeless(RecipeCategory.MISC, Items.AMETHYST_SHARD, 4).requires(Items.AMETHYST_BLOCK).unlockedBy("has_amethyst_block", this.has(Items.AMETHYST_BLOCK)).save(this.output);

                this.shapeless(RecipeCategory.MISC, DisenchantedItems.OVERWORLD_TABLET, 1).group("equipment").requires(DisenchantedItems.HARVEST_TABLET_FRAGMENT).requires(DisenchantedItems.VAULT_TABLET_FRAGMENT).unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS)).save(this.output);
                this.shapeless(RecipeCategory.MISC, DisenchantedItems.UNDERWORLD_TABLET, 1).group("equipment").requires(DisenchantedItems.FORTRESS_TABLET_FRAGMENT).requires(DisenchantedItems.BASTION_TABLET_FRAGMENT).unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS)).save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.HARVEST_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',this.tag(DisenchantedTags.Items.SAPLINGS))
                        .define('T',Ingredient.of(DisenchantedItems.FORTRESS_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.VAULT_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',this.tag(DisenchantedTags.Items.SAPLINGS))
                        .define('T',Ingredient.of(DisenchantedItems.BASTION_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.FORTRESS_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',Ingredient.of(Items.BLAZE_POWDER))
                        .define('T',Ingredient.of(DisenchantedItems.HARVEST_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

                this.shaped(RecipeCategory.MISC, DisenchantedItems.BASTION_TABLET_FRAGMENT, 1)
                        .group("equipment")
                        .pattern(" X ")
                        .pattern("XTX")
                        .pattern(" X ")
                        .define('X',Ingredient.of(Items.BLAZE_POWDER))
                        .define('T',Ingredient.of(DisenchantedItems.VAULT_TABLET_FRAGMENT))
                        .unlockedBy("has_fragment", this.has(DisenchantedTags.Items.TABLET_FRAGMENTS))
                        .save(this.output);

            }

            public void diamondSmithing(final Item base, final RecipeCategory category, final Item result) {
                SmithingTransformRecipeBuilder.smithing(
                                this.tag(DisenchantedTags.Items.DIAMOND_SMITHING_UPGRADE_TEMPLATES), Ingredient.of(base), Ingredient.of(DisenchantedItems.HEAVY_CRYSTAL), category, result
                        )
                        .unlocks("has_heavy_crystal", this.has(DisenchantedItems.HEAVY_CRYSTAL))
                        .save(this.output, getItemName(result) + "_smithing");
            }
        };
    }

    @Override
    public String getName() {
        return "Disenchanted Recipes";
    }
}
