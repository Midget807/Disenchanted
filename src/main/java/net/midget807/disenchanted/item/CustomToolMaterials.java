package net.midget807.disenchanted.item;

import net.minecraft.world.item.ToolMaterial;

import static net.midget807.disenchanted.util.DisenchantedTags.*;

public interface CustomToolMaterials {
    ToolMaterial SOUL_STEEL = new ToolMaterial(
            Blocks.INCORRECT_FOR_SOUL_STEEL_TOOL,
            2031,
            9.0F,
            4.0F,
            15,
            Items.SOUL_STEEL_MATERIALS
    );
}
