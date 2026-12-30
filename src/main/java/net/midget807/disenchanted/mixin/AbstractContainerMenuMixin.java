package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.item.ArmorBoxItem;
import net.midget807.disenchanted.item.HeavyCrossbowItem;
import net.midget807.disenchanted.util.DisenchantedTags;
import net.midget807.disenchanted.util.injector.TripleShotMenuInjector;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin implements TripleShotMenuInjector {

    @Shadow
    @Final
    public NonNullList<Slot> slots;

    @Shadow
    private ItemStack carried;

    @Override
    public void disenchanted$setSelectedTripleShotItem(int slotIndex, int selectedItemIndex) {
        if (slotIndex >= 0 && slotIndex < this.slots.size()) {
            ItemStack itemStack = this.slots.get(slotIndex).getItem();
            HeavyCrossbowItem.toggleSelectedItem(itemStack, selectedItemIndex);
        }
    }

    @Override
    public void disenchanted$setSelectedArmorBoxItem(int slotIndex, int selectedItemIndex) {
        if (slotIndex >= 0 && slotIndex < this.slots.size()) {
            ItemStack itemStack = this.slots.get(slotIndex).getItem();
            ArmorBoxItem.toggleSelectedItem(itemStack, selectedItemIndex);
        }
    }

    @Inject(method = "doClick", at = @At("HEAD"), cancellable = true)
    private void disenchanted$noChestingMythics(int slotIndex, int buttonNum, ContainerInput containerInput, Player player, CallbackInfo ci) {
        if (this.carried.is(DisenchantedTags.Items.NO_ENDERCHEST) && slotIndex < 27) {
            ci.cancel();
            return;
        }
    }
    @Inject(method = "doClick", at = @At(value = "INVOKE", target = "Lnet/minecraft/core/NonNullList;get(I)Ljava/lang/Object;", ordinal = 1), cancellable = true)
    private void disenchanted$noQuickMove(int slotIndex, int buttonNum, ContainerInput containerInput, Player player, CallbackInfo ci) {
        Slot slot = this.slots.get(slotIndex);
        if (slot.hasItem() && slot.getItem().is(DisenchantedTags.Items.NO_ENDERCHEST)) {
            ci.cancel();
            return;
        }
    }
}
