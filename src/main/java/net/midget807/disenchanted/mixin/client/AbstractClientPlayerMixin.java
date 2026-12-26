package net.midget807.disenchanted.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.util.injector.PlayerInjector;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.midget807.disenchanted.world.event.EnvoyAscensionManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;

@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerMixin extends Player implements ClientAvatarEntity {
    public AbstractClientPlayerMixin(Level level, GameProfile gameProfile) {
        super(level, gameProfile);
    }
    @ModifyExpressionValue(method = "getFieldOfViewModifier", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Ljava/lang/Object;)Z"))
    private boolean disenchanted$modifyFOVWithItem(boolean original) {
        return original || this.getUseItem().is(DisenchantedItems.LONGBOW) || this.getUseItem().is(DisenchantedItems.TERMINATOR);
    }

    @Override
    public boolean shouldRender(double camX, double camY, double camZ) {
        if (SavedCharterEnvoyData.ClientData.containsEnvoy(this.uuid)) {
            //return !((PlayerInjector) this).disenchanted$shouldForceEnvoyReveal();
        }

        return super.shouldRender(camX, camY, camZ);
    }
}
