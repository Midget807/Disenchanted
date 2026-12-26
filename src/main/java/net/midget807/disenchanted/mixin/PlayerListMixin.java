package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.mixin.accessor.ServerPlayerAccessor;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedEnvoyDataPayload;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.players.PlayerList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerList.class)
public abstract class PlayerListMixin {
    @Inject(method = "placeNewPlayer", at = @At("TAIL"))
    private void disenchanted$updateSavedClientSidedData(Connection connection, ServerPlayer player, CommonListenerCookie cookie, CallbackInfo ci) {
        if (((ServerPlayerAccessor) player).getServer() != null) {
            SavedCharterEnvoyData envoyData = SavedCharterEnvoyData.getEnvoyData(((ServerPlayerAccessor) player).getServer());
            ServerPlayNetworking.send(player, new SyncSavedEnvoyDataPayload(envoyData.getEnvoys()));
        }
    }

    @WrapWithCondition(method = "placeNewPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/players/PlayerList;broadcastSystemMessage(Lnet/minecraft/network/chat/Component;Z)V"))
    private boolean disenchanted$hideEnvoyJoinMessage(PlayerList instance, Component message, boolean overlay, @Local(argsOnly = true, name = "player") ServerPlayer player) {
        return !SavedCharterEnvoyData.getEnvoyData(player.level().getServer()).containsEnvoy(player.getUUID());
    }
}
