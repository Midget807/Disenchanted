package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.midget807.disenchanted.util.injector.PlayerInjector;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin extends Avatar implements ContainerUser, PlayerInjector {
    @Shadow
    public abstract Component getName();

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

    @Inject(method = "getDisplayName", at = @At("HEAD"), cancellable = true)
    private void disenchanted$modifyDisplayName(CallbackInfoReturnable<Component> cir) {
        if (this.level() instanceof ServerLevel serverLevel) {
            SavedCharterEnvoyData envoyData = SavedCharterEnvoyData.getEnvoyData(serverLevel.getServer());
            if (envoyData.containsEnvoy(this.getUUID())) {
                cir.setReturnValue(this.getName().copy().withStyle(ChatFormatting.OBFUSCATED));
            }
        } else if (this.level().isClientSide()) {
            if (SavedCharterEnvoyData.ClientData.containsEnvoy(this.getUUID())) {
                cir.setReturnValue(this.getName().copy().withStyle(ChatFormatting.OBFUSCATED));
            }
        }
    }

    @ModifyReturnValue(method = "shouldShowName", at = @At("RETURN"))
    private boolean disenchanted$hideEnvoyName(boolean original) {
        if (this.level() != null && this.level() instanceof ServerLevel serverLevel) {
            return !SavedCharterEnvoyData.getEnvoyData(serverLevel.getServer()).containsEnvoy(this.getUUID());
        } else if (this.level().isClientSide()) {
            return !SavedCharterEnvoyData.ClientData.containsEnvoy(this.getUUID());
        }
        return original;
    }
}
