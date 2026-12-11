package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.util.DisenchantedTags;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.GrindstoneBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.awt.*;

@Mixin(GrindstoneBlock.class)
public abstract class GrindstoneBlockMixin {

    @Inject( method = "useWithoutItem", at = @At("HEAD"), cancellable = true)
    public void replaceMenu(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult,
            CallbackInfoReturnable<InteractionResult> cir)
    {

        if (level instanceof ServerLevel serverLevel) {

            if (player.getMainHandItem().is(DisenchantedTags.Items.ALL_TOOLS_AND_WEAPONS)) {

                player.addEffect(
                        new MobEffectInstance(
                                MobEffects.HASTE,
                                20*60*20,
                                0,
                                false,
                                false,
                                true
                        )
                );

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.GRINDSTONE_USE,
                        SoundSource.BLOCKS,
                        1F,
                        1F
                );

                serverLevel.playSound(
                        null,
                        pos,
                        SoundEvents.GRINDSTONE_USE,
                        SoundSource.BLOCKS,
                        1F,
                        0.5F
                );

                serverLevel.sendParticles(
                        ParticleTypes.CRIT,
                        pos.getX() + 0.5,
                        pos.getY() + 1.1,
                        pos.getZ() + 0.5,
                        10,
                        0.25,
                        0.1,
                        0.25,
                        0.05
                );

                serverLevel.sendParticles(
                        ParticleTypes.FIREWORK,
                        pos.getX() + 0.5,
                        pos.getY() + 1.3,
                        pos.getZ() + 0.5,
                        4,
                        0.2,
                        0.1,
                        0.2,
                        0.05
                );

            } else {

                player.sendOverlayMessage(Component.literal("Hold a tool to sharpen!").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)));

            }

            cir.setReturnValue(InteractionResult.SUCCESS);

        }

    }
}
