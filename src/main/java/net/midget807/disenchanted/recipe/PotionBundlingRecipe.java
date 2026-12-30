/*
package net.midget807.disenchanted.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.NormalCraftingRecipe;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class PotionBundlingRecipe extends NormalCraftingRecipe {
    public static final MapCodec<PotionBundlingRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(
            i -> i.group(
                    CommonInfo.MAP_CODEC.forGetter(o -> o.commonInfo),
                    CraftingBookInfo.MAP_CODEC.forGetter(o -> o.bookInfo),
                    Ingredient.CODEC.fieldOf("potion_1").forGetter(o -> o.potion1),
                    Ingredient.CODEC.fieldOf("potion_2").forGetter(o -> o.potion2),
                    Ingredient.CODEC.optionalFieldOf("potion_3").forGetter(o -> o.potion3),
                    ItemStackTemplate.CODEC.fieldOf("result").forGetter(o -> o.result)
            ).apply(i, PotionBundlingRecipe::new)
    );
    public static final StreamCodec<RegistryFriendlyByteBuf, PotionBundlingRecipe> STREAM_CODEC = StreamCodec.composite()

    @Override
    public boolean matches(CraftingInput input, Level level) {
        return false;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        return null;
    }

    @Override
    public RecipeSerializer<? extends NormalCraftingRecipe> getSerializer() {
        return null;
    }

    @Override
    protected PlacementInfo createPlacementInfo() {
        return null;
    }
}
*/
