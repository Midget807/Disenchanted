package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(SpawnEggItem.class)

abstract class SpawnEggItemMixin {

    @Inject(method = "spawnMob", at = @At( "HEAD" ), cancellable = true)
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

        DisenchantedMain.LOGGER.info("Used spawn egg");

    }

    @Inject(method = "spawnOffspringFromSpawnEgg", at = @At( "HEAD" ), cancellable = true)
    private static void particlesOnOffspringFromSpawnEgg(
            Player player,
            Mob parent,
            EntityType<? extends Mob> type, ServerLevel level,
            Vec3 pos,
            ItemStack spawnEggStack,
            CallbackInfoReturnable<Optional<Mob>> cir
    ) {

        DisenchantedMain.LOGGER.info("Created offspring");

    }
}