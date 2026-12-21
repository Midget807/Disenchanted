package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.component.TripleShotContents;
import net.midget807.disenchanted.component.TripleShotProjectiles;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.injector.TripleShotInjector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileWeaponItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

import static net.midget807.disenchanted.registry.DisenchantedDataComponents.*;

@Mixin(CrossbowItem.class)
public abstract class CrossbowItemMixin extends ProjectileWeaponItem implements TripleShotInjector {
    public CrossbowItemMixin(Properties properties) {
        super(properties);
    }

    @Inject(method = "tryLoadProjectiles", at = @At("HEAD"), cancellable = true)
    private static void disenchanted$modifyTripleShotLoading(LivingEntity shooter, ItemStack heldItem, CallbackInfoReturnable<Boolean> cir) {
        if (heldItem.is(DisenchantedItems.HEAVY_CROSSBOW) && heldItem.getItem() instanceof CrossbowItem crossbowItem) {
            List<ItemStack> drawn = ((TripleShotInjector) crossbowItem).drawTripleShot(heldItem, ((TripleShotInjector) crossbowItem).getTripleShotProjectiles(heldItem, shooter), shooter);
            if (!drawn.isEmpty()) {
                heldItem.set(TRIPLE_SHOT_PROJECTILES, TripleShotProjectiles.ofNonEmpty(drawn));
                cir.setReturnValue(true);
            } else {
                cir.setReturnValue(false);
            }
        }
    }

    @Inject(method = "isCharged", at = @At("HEAD"), cancellable = true)
    private static void disenchanted$isCharged(ItemStack itemStack, CallbackInfoReturnable<Boolean> cir) {
        TripleShotProjectiles projectiles = itemStack.getOrDefault(TRIPLE_SHOT_PROJECTILES, TripleShotProjectiles.EMPTY);
        cir.setReturnValue(!projectiles.isEmpty());
    }


    @Override
    public List<ItemStack> drawTripleShot(ItemStack heldItem, List<ItemStack> projectiles, LivingEntity shooter) {
        if (projectiles.isEmpty()) {
            return List.of();
        }
        List<ItemStack> drawn = new ArrayList<>(3);

        for (ItemStack projectile : projectiles) {
            ItemStack drawnStack = useAmmo(heldItem, projectile, shooter);
            if (!drawnStack.isEmpty()) {
                drawn.add(drawnStack);
            }
        }

        return drawn;
    }


    @Override
    public ItemStack useAmmo(ItemStack heldItem, ItemStack projectile, LivingEntity shooter) {
        boolean hasInfiniteMats = false;
        if (shooter instanceof Player player && player.hasInfiniteMaterials()) {
            hasInfiniteMats = true;
        }
        boolean checkTripleShotContents = false;
        TripleShotContents contents = heldItem.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        Iterator<ItemStackTemplate> iterator = contents.items().iterator();
        int index = 0;
        while (!contents.isEmpty() && iterator.hasNext()) {
            if (ItemStack.isSameItemSameComponents(projectile, iterator.next().create())) {
                checkTripleShotContents = true;
                break;
            }
            index++;
        }

        ItemStack used = hasInfiniteMats ? projectile.copyWithCount(1) : projectile.split(1);
        if (checkTripleShotContents) {
            projectile = contents.items().get(index).create();
            used = hasInfiniteMats ? projectile.copyWithCount(1) : projectile.split(1);
            List<ItemStackTemplate> newContents = new ArrayList<>(contents.items());
            if (projectile.isEmpty()) {
                newContents.remove(index);
            } else {
                newContents.set(index, ItemStackTemplate.fromNonEmptyStack(projectile));
            }
            heldItem.set(TRIPLE_SHOT_CONTENTS, new TripleShotContents(newContents));
        } else {
            if (projectile.isEmpty() && shooter instanceof Player player) {
                player.getInventory().removeItem(projectile);
            }
        }

        return used;
    }


    @Override
    public List<ItemStack> getTripleShotProjectiles(ItemStack heldWeapon, LivingEntity shooter) {
        if (shooter instanceof Player player) {
            Predicate<ItemStack> supportedProjectiles = ProjectileWeaponItem.ARROW_ONLY;
            TripleShotContents contents = heldWeapon.getOrDefault(DisenchantedDataComponents.TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
            List<ItemStack> projectiles = new ArrayList<>();
            Iterator<ItemStackTemplate> iterator = contents.items().iterator();
            if (!contents.isEmpty()) {
                for (int i = 0; i < 3; i++) {
                    if (iterator.hasNext()) {
                        ItemStack stack = iterator.next().create();
                        projectiles.add(i, stack);
                    } else {
                        break;
                    }
                }
            }

            ItemStack offHandHeld = getHeldProjectile(player, supportedProjectiles);
            if (!offHandHeld.isEmpty() && projectiles.size() < 3) {
                projectiles.add(offHandHeld);
            }
            for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                if (projectiles.size() >= 3) break;
                if (i == Inventory.SLOT_OFFHAND) continue;
                ItemStack itemStack = player.getInventory().getItem(i);
                if (supportedProjectiles.test(itemStack)) {
                    projectiles.add(itemStack);
                }
            }
            if (projectiles.isEmpty() && player.hasInfiniteMaterials()) {
                return List.of(new ItemStack(Items.ARROW), new ItemStack(Items.ARROW), new ItemStack(Items.ARROW));
            }
            if (projectiles.isEmpty()) {
                projectiles = List.of();
            }
            return projectiles;
        }
        return List.of(shooter.getProjectile(heldWeapon), shooter.getProjectile(heldWeapon), shooter.getProjectile(heldWeapon));
    }
}
