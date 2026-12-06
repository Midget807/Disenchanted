package net.midget807.disenchanted.entity;

import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class MagicArrow extends AbstractArrow {
    public MagicArrow(EntityType<? extends MagicArrow> type, Level level) {
        super(type, level);
    }

    public MagicArrow(Level level, double x, double y, double z, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.MAGIC_ARROW, x, y, z, level, pickupItemStack, firedFromWeapon);
    }

    public MagicArrow(Level level, LivingEntity mob, ItemStack pickupItemStack, @Nullable ItemStack firedFromWeapon) {
        super(DisenchantedEntities.MAGIC_ARROW, mob, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return null;
    }
}
