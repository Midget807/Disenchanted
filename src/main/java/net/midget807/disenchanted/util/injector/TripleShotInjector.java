package net.midget807.disenchanted.util.injector;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public interface TripleShotInjector {
    List<ItemStack> drawTripleShot(ItemStack heldItem, List<ItemStack> projectiles, LivingEntity shooter);
    ItemStack useAmmo(ItemStack heldItem, ItemStack projectile, LivingEntity shooter);
    List<ItemStack> getTripleShotProjectiles(ItemStack heldWeapon, LivingEntity shooter);
}
