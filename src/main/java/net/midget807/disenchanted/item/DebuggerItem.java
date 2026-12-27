package net.midget807.disenchanted.item;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class DebuggerItem extends Item {
    public DebuggerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel serverLevel) {
            /*EnvoyAscensionManager manager = EnvoyAscensionManager.getManager(serverLevel.getServer());
            manager.removeAllEvents();*/
            double oldModifier = player.getAttribute(Attributes.MAX_HEALTH).getModifier(DisenchantedMain.id("effigy_loss")) == null ? 0 : player.getAttribute(Attributes.MAX_HEALTH).getModifier(DisenchantedMain.id("effigy_loss")).amount();
            player.getAttribute(Attributes.MAX_HEALTH).addOrUpdateTransientModifier(new AttributeModifier(
                    DisenchantedMain.id("effigy_loss"),
                    -(Math.abs(oldModifier) + 2.0),
                    AttributeModifier.Operation.ADD_VALUE
            ));
        }
        if (level.isClientSide()) {

        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public boolean isFoil(ItemStack itemStack) {
        return true;
    }
}
