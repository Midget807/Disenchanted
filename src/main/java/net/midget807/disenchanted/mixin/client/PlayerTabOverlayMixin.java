package net.midget807.disenchanted.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
    @Shadow
    @Final
    private static Comparator<PlayerInfo> PLAYER_COMPARATOR;

    @Shadow
    @Final
    private Minecraft minecraft;

    @ModifyReturnValue(method = "getPlayerInfos", at = @At(value = "RETURN"))
    private List<PlayerInfo> disenchanted$hideEnvoysFromPlayerList(List<PlayerInfo> original) {
        List<PlayerInfo> playerInfos = new ArrayList<>(this.minecraft.player.connection.getListedOnlinePlayers().stream().sorted(PLAYER_COMPARATOR).limit(80L).toList());
        playerInfos.removeIf(playerInfo -> SavedCharterEnvoyData.ClientData.containsEnvoy(playerInfo.getProfile().id()));
        return playerInfos;
    }
}
