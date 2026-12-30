package net.midget807.disenchanted.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PotionBundlingRecipe extends NormalCraftingRecipe {
    public static final MapCodec<PotionBundlingRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(
            i -> i.group(
                    CommonInfo.MAP_CODEC.forGetter(o -> o.commonInfo),
                    CraftingBookInfo.MAP_CODEC.forGetter(o -> o.bookInfo),
                    Ingredient.CODEC.listOf(1, 4).fieldOf("ingredients").forGetter(o -> o.ingredients),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(o -> o.result)
            ).apply(i, PotionBundlingRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, PotionBundlingRecipe> STREAM_CODEC = StreamCodec.composite(
            CommonInfo.STREAM_CODEC, o -> o.commonInfo,
            CraftingRecipe.CraftingBookInfo.STREAM_CODEC, o -> o.bookInfo,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), o -> o.ingredients,
            ItemStackTemplate.STREAM_CODEC, o -> o.result,
            PotionBundlingRecipe::new
    );
    public static final RecipeSerializer<PotionBundlingRecipe> SERIALIZER = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);
    private final List<Ingredient> ingredients;
    private final ItemStackTemplate result;

    public PotionBundlingRecipe(
            final Recipe.CommonInfo commonInfo, final CraftingRecipe.CraftingBookInfo bookInfo, final List<Ingredient> ingredients, final ItemStackTemplate result
    ) {
        super(commonInfo, bookInfo);
        this.ingredients = ingredients;
        this.result = result;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        if (input.ingredientCount() != this.ingredients.size()) {
            return false;
        } else {
            return input.size() == 1 && this.ingredients.size() == 1 ? this.ingredients.getFirst().test(input.getItem(0)) : input.stackedContents().canCraft(this, null);
        }
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        int ingredientCount = input.ingredientCount();
        ItemStack result = this.result.create();
        PotionContents newContents = PotionContents.EMPTY;
        for (int i = 0; i < ingredientCount; i++) {
            ItemStack item = input.getItem(i);
            if (item.get(DataComponents.POTION_CONTENTS) != null && item.has(DataComponents.POTION_CONTENTS)) {
                PotionContents potionContents = item.get(DataComponents.POTION_CONTENTS);
                for (MobEffectInstance instance : potionContents.getAllEffects()) {
                    newContents = newContents.withEffectAdded(instance);
                }
            }
        }
        result.set(DataComponents.POTION_CONTENTS, newContents);
        return result;
    }

    @Override
    public RecipeSerializer<? extends NormalCraftingRecipe> getSerializer() {
        return SERIALIZER;
    }

    @Override
    protected PlacementInfo createPlacementInfo() {
        return PlacementInfo.create(this.ingredients);
    }
}
