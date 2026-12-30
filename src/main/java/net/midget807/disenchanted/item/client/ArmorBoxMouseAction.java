package net.midget807.disenchanted.item.client;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.midget807.disenchanted.item.ArmorBoxItem;
import net.midget807.disenchanted.networking.payload.c2s.SelectArmorBoxItemC2SPayload;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ScrollWheelHandler;
import net.minecraft.client.gui.ItemSlotMouseAction;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector2i;

public class ArmorBoxMouseAction implements ItemSlotMouseAction {
    private final Minecraft minecraft;
    private final ScrollWheelHandler scrollWheelHandler;

    public ArmorBoxMouseAction(Minecraft minecraft) {
        this.minecraft = minecraft;
        this.scrollWheelHandler = new ScrollWheelHandler();
    }


    @Override
    public boolean matches(Slot slot) {
        return slot.getItem().is(DisenchantedItems.ARMOR_BOX);
    }

    @Override
    public boolean onMouseScrolled(double scrollX, double scrollY, int slotIndex, ItemStack itemStack) {
        int amountOfShownItems = ArmorBoxItem.getNumberOfItemsToShow(itemStack);
        if (amountOfShownItems == 0) {
            return false;
        }

        Vector2i wheelXY = this.scrollWheelHandler.onMouseScroll(scrollX, scrollY);
        int wheel = wheelXY.y == 0 ? -wheelXY.x : wheelXY.y;
        if (wheel != 0) {
            int selectedItem = ArmorBoxItem.getSelectedItemIndex(itemStack);
            int updatedSelectedItem = ScrollWheelHandler.getNextScrollWheelSelection(wheel, selectedItem, amountOfShownItems);
            if (selectedItem != updatedSelectedItem) {
                this.toggleSelectedArmorBoxItem(itemStack, slotIndex, updatedSelectedItem);
            }
        }

        return true;
    }


    @Override
    public void onStopHovering(final Slot hoveredSlot) {
        this.unselectedArmorBoxItem(hoveredSlot.getItem(), hoveredSlot.index);
    }

    @Override
    public void onSlotClicked(final Slot slot, final ContainerInput containerInput) {
        if (containerInput == ContainerInput.QUICK_MOVE || containerInput == ContainerInput.SWAP) {
            this.unselectedArmorBoxItem(slot.getItem(), slot.index);
        }
    }

    private void toggleSelectedArmorBoxItem(final ItemStack bundleItem, final int slotIndex, final int selectedItem) {
        if (this.minecraft.getConnection() != null && selectedItem < ArmorBoxItem.getNumberOfItemsToShow(bundleItem)) {
            ArmorBoxItem.toggleSelectedItem(bundleItem, selectedItem);
            ClientPlayNetworking.send(new SelectArmorBoxItemC2SPayload(slotIndex, selectedItem));
        }
    }

    public void unselectedArmorBoxItem(final ItemStack bundleItem, final int slotIndex) {
        this.toggleSelectedArmorBoxItem(bundleItem, slotIndex, -1);
    }
}
