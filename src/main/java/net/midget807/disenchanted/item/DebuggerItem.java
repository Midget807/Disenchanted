package net.midget807.disenchanted.item;

import net.midget807.disenchanted.util.DisenchantedTextUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

public class DebuggerItem extends Item {
    public DebuggerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            player.sendOverlayMessage(
                    DisenchantedTextUtil.createColorLerpedTextSingleton(
                            List.of(
                                    Component.literal("This amazing text \\n is to be "),
                                    Component.literal("lerped and wrapped ").withStyle(Style.EMPTY.withBold(true)),
                                    Component.literal("and shit and fuck and rat balls \\n \\n cock and balls").withStyle(Style.EMPTY.withItalic(true))
                            ),
                            0xFF0000,
                            0x0000FF
                    )
            );
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(ItemStack itemStack) {
        return true;
    }
}
