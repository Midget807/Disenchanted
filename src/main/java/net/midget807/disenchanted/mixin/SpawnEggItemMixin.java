package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(SpawnEggItem.class)

abstract class SpawnEggItemMixin {

    @Inject(method = "spawnMob", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;consume(ILnet/minecraft/world/entity/LivingEntity;)V"), cancellable = true)
    private static void particlesOnUseSpawnEgg(
            EntityType<?> type,
            @Nullable LivingEntity user,
            ItemStack itemStack,
            ServerLevel level,
            BlockPos spawnPos,
            boolean tryMoveDown,
            boolean movedUp,
            CallbackInfoReturnable<InteractionResult> cir
    ) {

        ((ServerLevel) level).sendParticles(ParticleTypes.POOF, spawnPos.getX()+0.5, spawnPos.getY()+0.8, spawnPos.getZ()+0.5, 8, 0.3, 0.5, 0.3, 0.05);
        ((ServerLevel) level).sendParticles(ParticleTypes.POOF, spawnPos.getX()+0.5, spawnPos.getY()+0.2, spawnPos.getZ()+0.5, 10, 0.3, 0.3, 0.3, 0);

        //DisenchantedMain.LOGGER.info("Used spawn egg");
    }

    @Inject(method = "spawnOffspringFromSpawnEgg", at = @At( value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;consume(ILnet/minecraft/world/entity/LivingEntity;)V"), cancellable = true)
    private static void particlesOnOffspringFromSpawnEgg(
            Player player,
            Mob parent,
            EntityType<? extends Mob> type, ServerLevel level,
            Vec3 pos,
            ItemStack spawnEggStack,
            CallbackInfoReturnable<Optional<Mob>> cir
    ) {

        ((ServerLevel) level).sendParticles(ParticleTypes.HEART, pos.x, pos.y+0.5, pos.z, 8, 0.3, 0.5, 0.3, 0.05);
        ((ServerLevel) level).sendParticles(ParticleTypes.POOF, pos.x, pos.y+0.1, pos.z, 10, 0.3, 0.3, 0.3, 0);
        ((ServerLevel) level).playSound(null, pos.x, pos.y, pos.z, SoundEvents.CAT_PURREOW_BABY, SoundSource.NEUTRAL,2, 2);

        //DisenchantedMain.LOGGER.info("Created offspring");
    }

    @Inject(method = "useOn", at = @At( value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;get(Lnet/minecraft/core/component/DataComponentType;)Ljava/lang/Object;"), cancellable = true)
    private static void disallowUseSpawnEggOnSpawner(
            UseOnContext context,
            CallbackInfoReturnable<InteractionResult> cir
    ) {

        Player player = context.getPlayer();

        if (!player.gameMode().isCreative()) {

            player.sendOverlayMessage(Component.literal("Nice try!").withStyle(Style.EMPTY.withColor(ChatFormatting.RED)));
            cir.setReturnValue(InteractionResult.FAIL);

        }
    }
}