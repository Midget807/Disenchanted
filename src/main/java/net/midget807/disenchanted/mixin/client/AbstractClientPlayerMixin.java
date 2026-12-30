package net.midget807.disenchanted.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.client.entity.ClientAvatarEntity;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.ClientAsset;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerMixin extends Player implements ClientAvatarEntity {
    @Shadow
    protected abstract @Nullable PlayerInfo getPlayerInfo();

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
    @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true)
    private void disenchanted$envoySkin(CallbackInfoReturnable<PlayerSkin> cir) {
        PlayerInfo info = this.getPlayerInfo();
        if (SavedCharterEnvoyData.ClientData.containsEnvoy(this.uuid)) {
            String path = "entity/player/";
            if (info == null) {
                path = path.concat("wide");
            }
            if (info.getSkin().model() == PlayerModelType.SLIM) {
                path = path.concat("slim");
            }
            if (info.getSkin().model() == PlayerModelType.WIDE) {
                path = path.concat("wide");
            }
            path = path.concat("/envoy");
            PlayerSkin envoySkin = new PlayerSkin(
                    new ClientAsset.ResourceTexture(DisenchantedMain.id(
                            path
                    )),
                    null,
                    null,
                    info == null ? PlayerModelType.WIDE : info.getSkin().model(),
                    true
            );
            cir.setReturnValue(envoySkin);
        }
    }
}
