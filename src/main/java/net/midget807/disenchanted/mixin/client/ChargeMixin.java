package net.midget807.disenchanted.mixin.client;

import net.midget807.disenchanted.component.TripleShotProjectiles;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.select.Charge;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Charge.class)
public abstract class ChargeMixin {
    @Inject(method = "get(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/client/multiplayer/ClientLevel;Lnet/minecraft/world/entity/LivingEntity;ILnet/minecraft/world/item/ItemDisplayContext;)Lnet/minecraft/world/item/CrossbowItem$ChargeType;", at = @At("HEAD"), cancellable = true)
    private void disenchanted$addHeavyCrossbowToPredicate(ItemStack itemStack, ClientLevel level, LivingEntity owner, int seed, ItemDisplayContext displayContext, CallbackInfoReturnable<CrossbowItem.ChargeType> cir) {
        if (itemStack.is(DisenchantedItems.HEAVY_CROSSBOW)) {
            TripleShotProjectiles projectiles = itemStack.get(DisenchantedDataComponents.TRIPLE_SHOT_PROJECTILES);
            if (projectiles == null || projectiles.isEmpty()) {
                cir.setReturnValue(CrossbowItem.ChargeType.NONE);
            } else {
                cir.setReturnValue(CrossbowItem.ChargeType.ARROW);
            }
        }
    }

}
