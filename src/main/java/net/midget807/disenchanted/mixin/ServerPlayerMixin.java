package net.midget807.disenchanted.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import net.midget807.disenchanted.item.charter.EmptyEffigyItem;
import net.midget807.disenchanted.registry.DisenchantedDataComponents;
import net.midget807.disenchanted.registry.DisenchantedItems;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.players.NameAndId;
import net.minecraft.server.players.UserBanList;
import net.minecraft.server.players.UserBanListEntry;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerMixin extends Player {
    @Shadow
    @Final
    private MinecraftServer server;

    public ServerPlayerMixin(Level level, GameProfile gameProfile) {
        super(level, gameProfile);
    }

    @ModifyExpressionValue(method = "updatePlayerAttributes", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;isCrouching()Z"))
    private boolean disenchanted$hideEnvoysFromLocatorBar(boolean original) {
        return original || SavedCharterEnvoyData.getEnvoyData(this.server).containsEnvoy(this.uuid);
    }

    @Inject(method = "awardKillScore", at = @At("HEAD"))
    private void disenchanted$captureSoulInEffigy(Entity victim, DamageSource killingBlow, CallbackInfo ci) {
        if (victim != this) {
            if (victim instanceof Player victimPlayer) {
                ItemStack offhandStack = this.getItemInHand(InteractionHand.OFF_HAND);
                if (offhandStack.is(DisenchantedItems.EMPTY_EFFIGY)) {
                    int count = offhandStack.getOrDefault(DisenchantedDataComponents.EFFIGY_SOUL_COUNT, 0);
                    if (count < EmptyEffigyItem.MAX_SOUL_COUNT) {
                        count += 1;
                        offhandStack.set(DisenchantedDataComponents.EFFIGY_SOUL_COUNT, count);

                        AttributeInstance health = victimPlayer.getAttribute(Attributes.MAX_HEALTH);
                        if (health != null) {
                            double currentMax = health.getBaseValue();
                            double newMax = currentMax - 2.0;
                            if (newMax <= 0) {
                                if (victimPlayer.level() instanceof ServerLevel serverLevel) {
                                    UserBanList bans = serverLevel.getServer().getPlayerList().getBans();
                                    bans.add(new UserBanListEntry(new NameAndId(victimPlayer.getGameProfile()), null, this.getDisplayName().getString(), null, "Soul has been drained completely"));
                                    ServerPlayer online = serverLevel.getServer().getPlayerList().getPlayer(victimPlayer.getUUID());
                                    if (online != null) {
                                        online.connection.disconnect(Component.translatable("multiplayer.disconnect.banned"));
                                    }
                                }
                            } else {
                                health.setBaseValue(newMax);
                            }
                        }
                    }
                }
            }
        }
    }
}
