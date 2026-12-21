package net.midget807.disenchanted.item;

import com.mojang.serialization.DataResult;
import net.midget807.disenchanted.component.TripleShotContents;
import net.midget807.disenchanted.component.TripleShotProjectiles;
import net.midget807.disenchanted.component.TripleShotTooltip;
import net.midget807.disenchanted.mixin.CrossbowItemMixin;
import net.midget807.disenchanted.mixin.accessor.CrossbowItemAccessor;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.util.injector.TripleShotInjector;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.math.Fraction;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static net.midget807.disenchanted.registry.DisenchantedDataComponents.TRIPLE_SHOT_CONTENTS;

public class HeavyCrossbowItem extends CrossbowItem {
    public HeavyCrossbowItem(Properties properties) {
        super(properties);
    }

    // Loading and Shooting Override


    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);
        TripleShotProjectiles projectiles = itemStack.get(DisenchantedDataComponents.TRIPLE_SHOT_PROJECTILES);
        if (projectiles != null && !projectiles.isEmpty()) {
            this.performShooting(level, player, hand, itemStack, 3.15f, 1.0f, null);
            return InteractionResult.CONSUME;
        } else if (!((TripleShotInjector) this).getTripleShotProjectiles(itemStack, player).isEmpty()) {
            ((CrossbowItemAccessor) this).setStartSoundPlayed(false);
            ((CrossbowItemAccessor) this).setMidLoadSoundPlayed(false);
            player.startUsingItem(hand);
            return InteractionResult.CONSUME;
        } else {
            return InteractionResult.FAIL;
        }
    }

    @Override
    protected void shoot(ServerLevel level, LivingEntity shooter, InteractionHand hand, ItemStack weapon, List<ItemStack> projectiles, float power, float uncertainty, boolean isCrit, @org.jspecify.annotations.Nullable LivingEntity targetOverride) {
        float angleStep = 0.0f;
        float angleOffset = 0.0f;
        float direction = 1.0F;

        for (int i = 0; i < projectiles.size(); i++) {
            ItemStack projectile = projectiles.get(i);
            if (!projectile.isEmpty()) {
                float angle = angleOffset + direction * ((i + 1) / 2) * angleStep;
                direction = -direction;
                int index = i;
                Projectile.spawnProjectile(
                        this.createProjectile(level, shooter, weapon, projectile, isCrit),
                        level,
                        projectile,
                        projectileEntity -> this.shootProjectile(shooter, projectileEntity, index, power, uncertainty, angle, targetOverride)
                );
                weapon.hurtAndBreak(this.getDurabilityUse(projectile), shooter, hand.asEquipmentSlot());
                if (weapon.isEmpty()) {
                    break;
                }
            }
        }
    }

    @Override
    public void performShooting(Level level, LivingEntity shooter, InteractionHand hand, ItemStack weapon, float power, float uncertainty, @org.jspecify.annotations.Nullable LivingEntity targetOverride) {
        if (level instanceof ServerLevel serverLevel) {
            TripleShotProjectiles projectiles = weapon.get(DisenchantedDataComponents.TRIPLE_SHOT_PROJECTILES);
            if (projectiles != null && !projectiles.isEmpty()) {
                List<ItemStack> projectilesCopy = new ArrayList<>(projectiles.itemCopies().toList());
                List<ItemStack> toShoot = List.of(projectilesCopy.getFirst());
                this.shoot(serverLevel, shooter, hand, weapon, toShoot, power, uncertainty, shooter instanceof Player, targetOverride);
                if (shooter instanceof ServerPlayer player) {
                    CriteriaTriggers.SHOT_CROSSBOW.trigger(player, weapon);
                    player.awardStat(Stats.ITEM_USED.get(this));
                }
                projectilesCopy.removeFirst();
                List<ItemStackTemplate> newProjectiles = new ArrayList<>();
                projectilesCopy.forEach(projectile -> newProjectiles.add(ItemStackTemplate.fromStack(projectile)));
                weapon.set(DisenchantedDataComponents.TRIPLE_SHOT_PROJECTILES, new TripleShotProjectiles(newProjectiles));
            }
        }
    }


    // Bundling

    @Override
    public boolean overrideStackedOnOther(ItemStack self, Slot slot, ClickAction clickAction, Player player) {
        TripleShotContents initialContents = self.get(TRIPLE_SHOT_CONTENTS);
        if (initialContents == null) {
            return false;
        }

        ItemStack other = slot.getItem();
        TripleShotContents.Mutable contents = initialContents.asMutable();
        if (clickAction == ClickAction.PRIMARY && !other.isEmpty()) {
            if (contents.tryTransfer(slot, player) > 0) {
                playInsertSound(player);
            } else {
                playInsertFailSound(player);
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else if (clickAction == ClickAction.SECONDARY && other.isEmpty()) {
            ItemStack itemStack = contents.removeOne();
            if (itemStack != null) {
                ItemStack remainder = slot.safeInsert(itemStack);
                if (remainder.getCount() > 0) {
                    contents.tryInsert(remainder);
                } else {
                    playRemoveOneSound(player);
                }
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack self, ItemStack other, Slot slot, ClickAction clickAction, Player player, SlotAccess carriedItem) {
        if (clickAction == ClickAction.PRIMARY && other.isEmpty()) {
            toggleSelectedSelf(self, -1);
            return false;
        }

        TripleShotContents initialContents = self.get(TRIPLE_SHOT_CONTENTS);
        if (initialContents == null) {
            return false;
        }

        TripleShotContents.Mutable contents = initialContents.asMutable();
        if (clickAction == ClickAction.PRIMARY && !other.isEmpty()) {
            if (slot.allowModification(player) && contents.tryInsert(other) > 0) {
                playInsertSound(player);
            } else {
                playInsertFailSound(player);
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else if (clickAction == ClickAction.SECONDARY && other.isEmpty()) {
            if (slot.allowModification(player)) {
                ItemStack removed = contents.removeOne();
                if (removed != null) {
                    playRemoveOneSound(player);
                    carriedItem.set(removed);
                }
            }

            self.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else {
            toggleSelectedSelf(self, -1);
            return false;
        }
    }

    private void toggleSelectedSelf(ItemStack self, int i) {

    }

    private void broadcastChangesOnContainerMenu(Player player) {
        AbstractContainerMenu containerMenu = player.containerMenu;
        if (containerMenu != null) {
            containerMenu.slotsChanged(player.getInventory());
        }
    }

    private static void playRemoveOneSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_REMOVE_ONE, 0.8F, 0.8F + entity.level().getRandom().nextFloat() * 0.4F);
    }

    private static void playInsertSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_INSERT, 0.8F, 0.8F + entity.level().getRandom().nextFloat() * 0.4F);
    }

    private static void playInsertFailSound(final Entity entity) {
        entity.playSound(SoundEvents.BUNDLE_INSERT_FAIL, 1.0F, 1.0F);
    }

    @Override
    public void onDestroyed(ItemEntity entity) {
        TripleShotContents contents = entity.getItem().get(TRIPLE_SHOT_CONTENTS);
        if (contents != null) {
            entity.getItem().set(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
            ItemUtils.onContainerDestroyed(entity, contents.itemCopies());
        }
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack crossbow) {
        TooltipDisplay display = crossbow.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT);
        return !display.shows(TRIPLE_SHOT_CONTENTS)
                ? Optional.empty()
                : Optional.ofNullable(crossbow.get(TRIPLE_SHOT_CONTENTS)).map(TripleShotTooltip::new);
    }

    public static int getNumberOfItemsToShow(ItemStack stack) {
        TripleShotContents contents = stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return contents.getNumberOfItemsToShow();
    }

    @Nullable
    public static ItemStackTemplate getSelectedItem(ItemStack stack) {
        return stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY).getSelectedItem();
    }

    public static int getSelectedItemIndex(ItemStack stack) {
        return stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY).getSelectedItemIndex();
    }

    public static void toggleSelectedItem(ItemStack stack, int selectedItem) {
        TripleShotContents initialContents = stack.get(TRIPLE_SHOT_CONTENTS);
        if (initialContents != null) {
            TripleShotContents.Mutable contents = initialContents.asMutable();
            contents.toggleSelectedItem(selectedItem);
            stack.set(TRIPLE_SHOT_CONTENTS, contents.toImmutable());
        }
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        TripleShotContents contents = stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return getWeightSafe(contents).compareTo(Fraction.ZERO) > 0;
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return ARGB.colorFromFloat(1.0f, 0.44f, 0.53f, 1.0f);
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        TripleShotContents contents = stack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return Math.min(1 + Mth.mulAndTruncate(getWeightSafe(contents), 12), 13);
    }

    public static Fraction getWeightSafe(TripleShotContents contents) {
        return switch (contents.weight()) {
            case DataResult.Success<Fraction> success -> (Fraction) success.value();
            case DataResult.Error<?> error -> Fraction.ONE;
            default -> throw new MatchException(null, null);
        };
    }

    public static float getFullnessDisplay(ItemStack itemStack) {
        TripleShotContents contents = itemStack.getOrDefault(TRIPLE_SHOT_CONTENTS, TripleShotContents.EMPTY);
        return getWeightSafe(contents).floatValue();
    }
}
