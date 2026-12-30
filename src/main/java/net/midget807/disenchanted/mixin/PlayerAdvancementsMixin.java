package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerAdvancements.class)
public abstract class PlayerAdvancementsMixin {
    @Shadow
    private ServerPlayer player;

    @ModifyExpressionValue(method = "lambda$award$0", at = @At(value = "INVOKE", target = "Lnet/minecraft/advancements/DisplayInfo;announceToChat()Z"))
    private boolean disenchanted$dontAnnounceForEnvoys(boolean original) {
        return original && !SavedCharterEnvoyData.getEnvoyData(this.player.level().getServer()).containsEnvoy(this.player.getUUID());
    }
}
