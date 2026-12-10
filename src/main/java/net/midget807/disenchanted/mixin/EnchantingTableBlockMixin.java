package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EnchantingTableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EnchantingTableBlock.class )
public abstract class EnchantingTableBlockMixin {

    @Inject( method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    public void replaceMenu(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult,
            CallbackInfoReturnable<InteractionResult> cir) {

        if (level instanceof ServerLevel serverLevel) {

            if (player.experienceLevel > 5) {

                //ty yibin im stealing your code
                ItemStack dropStack = new ItemStack(DisenchantedItems.SKY_FRACTURE);

                ItemEntity itemEntity = new ItemEntity(
                        serverLevel,
                        pos.getX() + 0.5,
                        pos.getY() + 1.5,
                        pos.getZ() + 0.5,
                        dropStack
                );

                serverLevel.addFreshEntity(itemEntity);

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.ALLAY_ITEM_GIVEN,
                        SoundSource.BLOCKS,
                        1.0F,
                        0.8F
                );

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.TOTEM_USE,
                        SoundSource.BLOCKS,
                        0.5F,
                        0.7F
                );

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.PLAYER_LEVELUP,
                        SoundSource.BLOCKS,
                        1.0F,
                        0.5F
                );

                serverLevel.sendParticles(
                        ParticleTypes.HAPPY_VILLAGER,
                        pos.getX() + 0.5,
                        pos.getY() + 0.8,
                        pos.getZ() + 0.5,
                        75,
                        0.3,
                        0.3,
                        0.3,
                        0.05
                );

                serverLevel.sendParticles(
                        ParticleTypes.COPPER_FIRE_FLAME,
                        pos.getX() + 0.5,
                        pos.getY() + 1,
                        pos.getZ() + 0.5,
                        50,
                        0.1,
                        0.1,
                        0.1,
                        0.1
                );

                serverLevel.sendParticles(
                        ParticleTypes.ENCHANT,
                        pos.getX() + 0.5,
                        pos.getY() + 1.5,
                        pos.getZ() + 0.5,
                        200,
                        1,
                        1,
                        1,
                        0.05
                );

                player.giveExperiencePoints(-160);

            } else {

                player.sendOverlayMessage(Component.literal("You need 10 levels to use the Inspiration Table!").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)));

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.ALLAY_HURT,
                        SoundSource.BLOCKS,
                        0.4F,
                        0.8F
                );

            }
        }

        cir.setReturnValue(InteractionResult.SUCCESS);
    }
}
