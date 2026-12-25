package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodData.class)
public class FoodDataMixin {
    @Shadow
    private int foodLevel;

    @Shadow
    private float saturationLevel;

    @Inject(method = "tick", at = @At("HEAD"))
    private void disenchanted$charterFoodModifiers(ServerPlayer player, CallbackInfo ci) {
        if (SavedCharterEnvoyData.contains(player.level().getServer(), player)) {
            if (this.foodLevel != 20) this.foodLevel = 20;
            if (this.saturationLevel != 0.0f) this.saturationLevel = 0.0f;
        }
    }
}
