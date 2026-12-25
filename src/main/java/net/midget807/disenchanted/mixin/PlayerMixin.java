package net.midget807.disenchanted.mixin;

import net.midget807.disenchanted.util.injector.PlayerInjector;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin extends Avatar implements ContainerUser, PlayerInjector {
    private static final EntityDataAccessor<Boolean> FORCE_ENVOY_REVEAL = SynchedEntityData.defineId(Player.class, EntityDataSerializers.BOOLEAN);

    protected PlayerMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void disenchanted$defineCustomSyncedData(SynchedEntityData.Builder entityData, CallbackInfo ci) {
        entityData.define(FORCE_ENVOY_REVEAL, false);
    }

    @Override
    public boolean disenchanted$shouldForceEnvoyReveal() {
        return this.getEntityData().get(FORCE_ENVOY_REVEAL);
    }

    @Override
    public void disenchanted$setForceEnvoyReveal(boolean force) {
        this.getEntityData().set(FORCE_ENVOY_REVEAL, force);
    }
}
