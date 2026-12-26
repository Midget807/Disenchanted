package net.midget807.disenchanted.mixin.client;

import net.midget807.disenchanted.util.CharterEnvoyUtil;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelExtractor.class)
public abstract class LevelExtractorMixin {
    @Inject(method = "isEntityVisible", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;blockPosition()Lnet/minecraft/core/BlockPos;"), cancellable = true)
    private void disenchanted$hideCharterEnvoys(Entity entity, Frustum frustum, double camX, double camY, double camZ, float partialTicks, long chunkFadeDuration, CallbackInfoReturnable<Boolean> cir) {
        if (entity instanceof AbstractClientPlayer abstractClientPlayer && SavedCharterEnvoyData.ClientData.containsEnvoy(abstractClientPlayer.getUUID())) {
            Minecraft client = Minecraft.getInstance();
            LocalPlayer localPlayer = client.player;
            if (localPlayer != null && !SavedCharterEnvoyData.ClientData.containsEnvoy(localPlayer.getUUID()) && !CharterEnvoyUtil.entityIsNearScreenEdge(entity, partialTicks)) {
                cir.setReturnValue(false);
            }
        }
    }


}
