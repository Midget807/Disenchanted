package net.midget807.disenchanted.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.registration.IModIngredientRegistration;
import mezz.jei.api.runtime.IIngredientManager;
import mezz.jei.api.runtime.IJeiRuntime;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

@JeiPlugin
public class DisenchantedJeiPlugin implements IModPlugin {

    @Override
    public Identifier getPluginUid() {
        return DisenchantedMain.id("jei_plugin");
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        IModPlugin.super.onRuntimeAvailable(jeiRuntime);
        IIngredientManager ingredientManager = jeiRuntime.getIngredientManager();

        List<ItemStack> hiddenStacks = new ArrayList<>();
        JeiLists.getHiddenItems().forEach(item -> hiddenStacks.add(new ItemStack(item)));
        ingredientManager.removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, hiddenStacks);
    }
}
