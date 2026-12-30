package net.midget807.disenchanted.datagen.builder;

import net.midget807.disenchanted.recipe.PotionBundlingRecipe;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class PotionBundlingRecipeBuilder implements RecipeBuilder {
    private final HolderGetter<Item> items;
    private final RecipeCategory category;
    private final List<Ingredient> ingredients = new ArrayList<>();
    private final ItemStackTemplate result;
    private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();
    private @Nullable String group;

    public PotionBundlingRecipeBuilder(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result) {
        this.items = items;
        this.category = category;
        this.result = result;
    }

    public static PotionBundlingRecipeBuilder potionBundling(HolderGetter<Item> items, RecipeCategory category, ItemStackTemplate result) {
        return new PotionBundlingRecipeBuilder(items, category, result);
    }
    public static PotionBundlingRecipeBuilder potionBundling(HolderGetter<Item> items, RecipeCategory category, ItemLike item) {
        return potionBundling(items, category, item, 1);
    }
    public static PotionBundlingRecipeBuilder potionBundling(HolderGetter<Item> items, RecipeCategory category, ItemLike item, int count) {
        return new PotionBundlingRecipeBuilder(items, category, new ItemStackTemplate(item.asItem(), count));
    }


    public PotionBundlingRecipeBuilder requires(final TagKey<Item> tag) {
        return this.requires(Ingredient.of(this.items.getOrThrow(tag)));
    }

    public PotionBundlingRecipeBuilder requires(final ItemLike item) {
        return this.requires(item, 1);
    }

    public PotionBundlingRecipeBuilder requires(final ItemLike item, final int count) {
        for (int i = 0; i < count; i++) {
            this.requires(Ingredient.of(item));
        }

        return this;
    }

    public PotionBundlingRecipeBuilder requires(final Ingredient ingredient) {
        return this.requires(ingredient, 1);
    }

    public PotionBundlingRecipeBuilder requires(final Ingredient ingredient, final int count) {
        for (int i = 0; i < count; i++) {
            this.ingredients.add(ingredient);
        }

        return this;
    }

    @Override
    public PotionBundlingRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.advancementBuilder.unlockedBy(name, criterion);
        return this;
    }


    @Override
    public PotionBundlingRecipeBuilder group(@Nullable String group) {
        this.group = group;
        return this;
    }

    @Override
    public @Nullable ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(this.result);
    }

    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> location) {
        PotionBundlingRecipe recipe = new PotionBundlingRecipe(
                RecipeBuilder.createCraftingCommonInfo(true), RecipeBuilder.createCraftingBookInfo(this.category, this.group), this.ingredients, this.result
        );
        output.accept(location, recipe, this.advancementBuilder.build(output, location, this.category));
    }
}
