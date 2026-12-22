package net.midget807.disenchanted.item;

import com.mojang.serialization.DataResult;
import net.midget807.disenchanted.component.ArmorBoxContents;
import net.midget807.disenchanted.component.ArmorBoxTooltip;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.math.Fraction;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ArmorBoxItem extends Item {
    private static final int FULL_BAR_COLOR = ARGB.colorFromFloat(1.0F, 1.0F, 0.33F, 0.33F);
    private static final int BAR_COLOR = ARGB.colorFromFloat(1.0F, 0.44F, 0.53F, 1.0F);

    public ArmorBoxItem(Properties properties) {
        super(properties);
    }

    private static Fraction getWeightSafe(final ArmorBoxContents contents) {
        return switch (contents.weight()) {
            case DataResult.Success<Fraction> success -> (Fraction)success.value();
            case DataResult.Error<?> error -> Fraction.ONE;
            default -> throw new MatchException(null, null);
        };
    }

    public static float getFullnessDisplay(final ItemStack itemStack) {
        ArmorBoxContents contents = itemStack.getOrDefault(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY);
        return getWeightSafe(contents).floatValue();
    }

    @Override
    public boolean overrideStackedOnOther(final ItemStack self, final Slot slot, final ClickAction clickAction, final Player player) {
        ArmorBoxContents initialContents = self.get(DisenchantedDataComponents.ARMOR_BOX_CONTENTS);
        if (initialContents == null) {
            return false;
        }

        ItemStack other = slot.getItem();
        ArmorBoxContents.Mutable contents = initialContents.asMutable();
        if (clickAction == ClickAction.PRIMARY && !other.isEmpty()) {
            if (contents.tryTransfer(slot, player) > 0) {
                playInsertSound(player);
            } else {
                playInsertFailSound(player);
            }

            self.set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, contents.toImmutable());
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

            self.set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean overrideOtherStackedOnMe(
            final ItemStack self, final ItemStack other, final Slot slot, final ClickAction clickAction, final Player player, final SlotAccess carriedItem
    ) {
        if (clickAction == ClickAction.PRIMARY && other.isEmpty()) {
            toggleSelectedItem(self, -1);
            return false;
        }

        ArmorBoxContents initialContents = self.get(DisenchantedDataComponents.ARMOR_BOX_CONTENTS);
        if (initialContents == null) {
            return false;
        }

        ArmorBoxContents.Mutable contents = initialContents.asMutable();
        if (clickAction == ClickAction.PRIMARY && !other.isEmpty()) {
            if (slot.allowModification(player) && contents.tryInsert(other) > 0) {
                playInsertSound(player);
            } else {
                playInsertFailSound(player);
            }

            self.set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, contents.toImmutable());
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

            self.set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, contents.toImmutable());
            this.broadcastChangesOnContainerMenu(player);
            return true;
        } else {
            toggleSelectedItem(self, -1);
            return false;
        }
    }

    @Override
    public InteractionResult use(final Level level, final Player player, final InteractionHand hand) {
        //player.startUsingItem(hand);
        ItemStack handStack = player.getItemInHand(hand);
        Inventory inventory = player.getInventory();
        List<ItemStack> originalArmorStacks = new ArrayList<>();
        for (int i = 36; i < 40; i++) {
            ItemStack itemStack = inventory.getItem(i);
            originalArmorStacks.add(itemStack.copy());
        }
        List<ItemStackTemplate> originalArmorStackTemplates = new ArrayList<>();
        for (ItemStack itemStack : originalArmorStacks) {
            if (!itemStack.isEmpty()) {
                originalArmorStackTemplates.add(ItemStackTemplate.fromStack(itemStack));
            }
        }
        ArmorBoxContents newBoxContents = new ArmorBoxContents(originalArmorStackTemplates);
        ArmorBoxContents originalBoxContents = handStack.get(DisenchantedDataComponents.ARMOR_BOX_CONTENTS);
        List<ItemStackTemplate> newArmorStacks = new ArrayList<>(originalBoxContents.items());
        List<SoundEvent> equipSounds = new ArrayList<>();
        for (ItemStackTemplate stackTemplate : newArmorStacks) {
            ItemStack stack = stackTemplate.create();
            Equippable equippable = stack.get(DataComponents.EQUIPPABLE);
            if (equippable != null) {
                equipSounds.add(equippable.equipSound().value());
            }
        }
        for (int i = 36; i < 40; i++) {
            ItemStack newArmorStack = ItemStack.EMPTY;
            switch (i) {
                case 36:
                    for (ItemStackTemplate itemStackTemplate : newArmorStacks) {
                        if (itemStackTemplate.is(ItemTags.FOOT_ARMOR)) {
                            newArmorStack = itemStackTemplate.create();
                        }
                    }
                    break;
                case 37:
                    for (ItemStackTemplate itemStackTemplate : newArmorStacks) {
                        if (itemStackTemplate.is(ItemTags.LEG_ARMOR)) {
                            newArmorStack = itemStackTemplate.create();
                        }
                    }
                    break;
                case 38:
                    for (ItemStackTemplate itemStackTemplate : newArmorStacks) {
                        if (itemStackTemplate.is(ItemTags.CHEST_ARMOR)) {
                            newArmorStack = itemStackTemplate.create();
                        }
                    }
                    break;
                case 39:
                    for (ItemStackTemplate itemStackTemplate : newArmorStacks) {
                        if (itemStackTemplate.is(ItemTags.HEAD_ARMOR)) {
                            newArmorStack = itemStackTemplate.create();
                        }
                    }
                    break;
            }
            inventory.setItem(i, newArmorStack);
        }
        handStack.set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, newBoxContents);
        if (level instanceof ServerLevel) {
            for (SoundEvent soundEvent : equipSounds) {
                level.playSound(null, player.getX(), player.getY(), player.getX(), soundEvent, SoundSource.PLAYERS, 1.0f, 1.0f);
            }
        }
        player.getCooldowns().addCooldown(handStack, 100);
        return InteractionResult.SUCCESS;
    }

    private void dropContent(final Level level, final Player player, final ItemStack itemStack) {
        if (this.dropContent(itemStack, player)) {
            playDropContentsSound(level, player);
            player.awardStat(Stats.ITEM_USED.get(this));
        }
    }

    @Override
    public boolean isBarVisible(final ItemStack stack) {
        ArmorBoxContents contents = stack.getOrDefault(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY);
        return getWeightSafe(contents).compareTo(Fraction.ZERO) > 0;
    }

    @Override
    public int getBarWidth(final ItemStack stack) {
        ArmorBoxContents contents = stack.getOrDefault(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY);
        return Math.min(1 + Mth.mulAndTruncate(getWeightSafe(contents), 12), 13);
    }

    @Override
    public int getBarColor(final ItemStack stack) {
        ArmorBoxContents contents = stack.getOrDefault(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY);
        return getWeightSafe(contents).compareTo(Fraction.ONE) >= 0 ? FULL_BAR_COLOR : BAR_COLOR;
    }

    public static void toggleSelectedItem(final ItemStack stack, final int selectedItem) {
        ArmorBoxContents initialContents = stack.get(DisenchantedDataComponents.ARMOR_BOX_CONTENTS);
        if (initialContents != null) {
            ArmorBoxContents.Mutable contents = initialContents.asMutable();
            contents.toggleSelectedItem(selectedItem);
            stack.set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, contents.toImmutable());
        }
    }

    public static int getSelectedItemIndex(final ItemStack stack) {
        return stack.getOrDefault(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY).getSelectedItemIndex();
    }

    public static @Nullable ItemStackTemplate getSelectedItem(final ItemStack stack) {
        return stack.getOrDefault(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY).getSelectedItem();
    }

    public static int getNumberOfItemsToShow(final ItemStack stack) {
        ArmorBoxContents contents = stack.getOrDefault(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY);
        return contents.getNumberOfItemsToShow();
    }

    private boolean dropContent(final ItemStack bundle, final Player player) {
        ArmorBoxContents contents = bundle.get(DisenchantedDataComponents.ARMOR_BOX_CONTENTS);
        if (contents != null && !contents.isEmpty()) {
            Optional<ItemStack> itemStack = removeOneItemFromBundle(bundle, player, contents);
            if (itemStack.isPresent()) {
                player.drop(itemStack.get(), true, Prediction.PREDICTED);
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private static Optional<ItemStack> removeOneItemFromBundle(final ItemStack self, final Player player, final ArmorBoxContents initialContents) {
        ArmorBoxContents.Mutable contents = initialContents.asMutable();
        ItemStack removed = contents.removeOne();
        if (removed != null) {
            playRemoveOneSound(player);
            self.set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, contents.toImmutable());
            return Optional.of(removed);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public void onUseTick(final Level level, final LivingEntity livingEntity, final ItemStack itemStack, final int ticksRemaining) {
        /*if (livingEntity instanceof Player player) {
            int useDuration = this.getUseDuration(itemStack, livingEntity);
            boolean isFirstTick = ticksRemaining == useDuration;
            if (isFirstTick || ticksRemaining < useDuration - 10 && ticksRemaining % 2 == 0) {
                this.dropContent(level, player, itemStack);
            }
        }*/
    }

    @Override
    public int getUseDuration(final ItemStack itemStack, final LivingEntity entity) {
        return 200;
    }

    @Override
    public ItemUseAnimation getUseAnimation(final ItemStack itemStack) {
        return ItemUseAnimation.BUNDLE;
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(final ItemStack bundle) {
        TooltipDisplay display = bundle.getOrDefault(DataComponents.TOOLTIP_DISPLAY, TooltipDisplay.DEFAULT);
        return !display.shows(DisenchantedDataComponents.ARMOR_BOX_CONTENTS)
                ? Optional.empty()
                : Optional.ofNullable(bundle.get(DisenchantedDataComponents.ARMOR_BOX_CONTENTS)).map(ArmorBoxTooltip::new);
    }

    @Override
    public void onDestroyed(final ItemEntity entity) {
        ArmorBoxContents contents = entity.getItem().get(DisenchantedDataComponents.ARMOR_BOX_CONTENTS);
        if (contents != null) {
            entity.getItem().set(DisenchantedDataComponents.ARMOR_BOX_CONTENTS, ArmorBoxContents.EMPTY);
            ItemUtils.onContainerDestroyed(entity, contents.itemCopies());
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

    private static void playDropContentsSound(final Level level, final Entity entity) {
        level.playSound(
                null, entity.blockPosition(), SoundEvents.BUNDLE_DROP_CONTENTS, SoundSource.PLAYERS, 0.8F, 0.8F + entity.level().getRandom().nextFloat() * 0.4F
        );
    }

    private void broadcastChangesOnContainerMenu(final Player player) {
        AbstractContainerMenu containerMenu = player.containerMenu;
        if (containerMenu != null) {
            containerMenu.slotsChanged(player.getInventory());
        }
    }
}
