package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.Attackable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.waypoints.WaypointTransmitter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements Attackable, WaypointTransmitter {
    public LivingEntityMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @WrapWithCondition(method = "tickEffects", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    private boolean disenchanted$envoysHaveNoPotionParticles(Level instance, ParticleOptions particle, double x, double y, double z, double xd, double yd, double zd) {
        return !SavedCharterEnvoyData.ClientData.containsEnvoy(this.uuid);
    }
}
