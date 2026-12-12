package net.midget807.disenchanted.jei;

import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.ArrayList;
import java.util.List;

public class JeiLists {
    private static List<Item> hiddenItems = new ArrayList<>();

    public static List<Item> getHiddenItems() {
        hiddenItems.add(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE);
        hiddenItems.add(DisenchantedItems.DEBUGGER);

        return hiddenItems;
    }
}
