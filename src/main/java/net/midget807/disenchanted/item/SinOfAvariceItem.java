package net.midget807.disenchanted.item;

import net.midget807.disenchanted.registry.DisenchantedModEffects;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SinOfAvariceItem extends Item {
    public SinOfAvariceItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (!player.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer) {

            ItemStack shard = serverPlayer.getItemInHand(hand);
            if (getAvarice(shard) < 10) return InteractionResult.FAIL;
            HitResult hit = ProjectileUtil.getHitResultOnViewVector(serverPlayer, e -> e instanceof ServerPlayer, 7);

            if (!(hit instanceof EntityHitResult entityHitResult) || !(entityHitResult.getEntity() instanceof ServerPlayer target)) {

                CustomData.update(DataComponents.CUSTOM_DATA, shard, tag -> tag.putFloat("avarice", getAvarice(shard)-2));

                serverLevel.playSound(
                        null,
                        serverPlayer.blockPosition(),
                        SoundEvents.EVOKER_PREPARE_WOLOLO,
                        SoundSource.MASTER,
                        1.0F,
                        0.9F
                );

                return InteractionResult.FAIL;
            }

            target.addEffect(
                    new MobEffectInstance(
                            DisenchantedModEffects.ILL_FATED,
                            20 * 45
                    )
            );

            serverLevel.playSound(
                    null,
                    serverPlayer.blockPosition(),
                    SoundEvents.EVOKER_PREPARE_ATTACK,
                    SoundSource.MASTER,
                    1.0F,
                    0.9F
            );

            CustomData.update(DataComponents.CUSTOM_DATA, shard, tag -> tag.putFloat("avarice", 0));

        }
        return InteractionResult.SUCCESS;
    }

    private static float getAvarice(ItemStack stack) {

        return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getFloatOr("avarice", 0);

    }

    @Override
    public void inventoryTick(ItemStack itemStack, ServerLevel level, Entity owner, @Nullable EquipmentSlot slot) {
        if (owner instanceof ServerPlayer serverPlayer && (slot == EquipmentSlot.MAINHAND || slot == EquipmentSlot.OFFHAND)) {

            float avarice = getAvarice(itemStack);

            if (getAvarice(itemStack) > 5) {
                for (MobEffectInstance effect : List.copyOf(serverPlayer.getActiveEffects())) {

                    if (effect.getEffect().value().getCategory() == MobEffectCategory.HARMFUL) {

                        serverPlayer.removeEffect(effect.getEffect());

                    }
                }
            }

            if (level.getGameTime() % (20*3) != 0) return;
            if (avarice >= 10) return;

            float gained;

            if (consume(serverPlayer, Items.NETHERITE_SCRAP)) gained = 2;
            else if (consume(serverPlayer, Items.DIAMOND)) gained = 1;
            else if (consume(serverPlayer, Items.GOLD_INGOT) || consume(serverPlayer, Items.EMERALD)) gained = 0.5F;
            else return;

            float newAvarice = Math.min(10, avarice + gained);

            CustomData.update(DataComponents.CUSTOM_DATA, itemStack, tag -> tag.putFloat("avarice", newAvarice));

            if (newAvarice >= 10) {
                level.playSound(
                        null,
                        serverPlayer.blockPosition(),
                        SoundEvents.EXPERIENCE_ORB_PICKUP,
                        SoundSource.MASTER,
                        1.0F,
                        1.0F
                );
            }
        }
    }

    private static boolean consume(ServerPlayer player, Item item) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {

            ItemStack stack = player.getInventory().getItem(i);

            if (stack.is(item)) {

                stack.shrink(1);
                return true;

            }
        }
        return false;

    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.round(13 * getAvarice(stack) / 10);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return 0xFFAA00;
    }
}
