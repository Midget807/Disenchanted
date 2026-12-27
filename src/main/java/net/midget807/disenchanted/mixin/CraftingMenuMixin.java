package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CraftingMenu.class)
public abstract class CraftingMenuMixin {
    @Inject(method = "slotChangedCraftingGrid", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/inventory/ResultContainer;setItem(ILnet/minecraft/world/item/ItemStack;)V", shift = At.Shift.BEFORE), cancellable = true)
    private static void disenchanted$lockCraftsBehindEnvoys(AbstractContainerMenu menu, ServerLevel level, Player player, CraftingContainer container, ResultContainer resultSlots, @Nullable RecipeHolder<CraftingRecipe> recipeHint, CallbackInfo ci, @Local(name = "result") ItemStack result) {
        if (result.is(DisenchantedTags.Items.LOCKED_BEHIND_ENVOY)) {
            if (!SavedCharterEnvoyData.getEnvoyData(level.getServer()).containsEnvoy(player.getUUID())) {
                ci.cancel();
                return;
            }
        }
    }
}
