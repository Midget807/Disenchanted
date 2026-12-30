package net.midget807.disenchanted.mixin;

import com.google.common.collect.Iterables;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.commands.arguments.selector.EntitySelectorParser;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Collection;
import java.util.concurrent.CompletableFuture;

@Mixin(EntityArgument.class)
public abstract class EntityArgumentMixin {
    @Shadow
    @Final
    private boolean playersOnly;

    @Inject(method = "listSuggestions", at = @At(value = "INVOKE", target = "Lnet/minecraft/commands/arguments/selector/EntitySelectorParser;fillSuggestions(Lcom/mojang/brigadier/suggestion/SuggestionsBuilder;Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;", shift = At.Shift.BEFORE), cancellable = true)
    private <S> void disenchanted$doNotListEnvoys(CommandContext<S> contextBuilder, SuggestionsBuilder builder, CallbackInfoReturnable<CompletableFuture<Suggestions>> cir, @Local(name = "source") SharedSuggestionProvider source, @Local(name = "parser") EntitySelectorParser parser) {
        if (source instanceof CommandSourceStack sourceStack) {
            cir.setReturnValue(parser.fillSuggestions(builder, suggestions -> {
                SavedCharterEnvoyData envoyData = SavedCharterEnvoyData.getEnvoyData(sourceStack.getServer());
                Collection<String> onlinePlayerNames = source.getOnlinePlayerNames();
                onlinePlayerNames.removeIf(string -> {
                    ServerPlayer serverPlayer = sourceStack.getServer().getPlayerList().getPlayer(string);
                    return serverPlayer != null && envoyData.containsEnvoy(serverPlayer.getUUID());
                });
                Iterable<String> suggestedNames = this.playersOnly ? onlinePlayerNames : Iterables.concat(onlinePlayerNames, source.getSelectedEntities());
                SharedSuggestionProvider.suggest(suggestedNames, suggestions);
            }));
        } else if (source instanceof ClientSuggestionProvider) {
            cir.setReturnValue(parser.fillSuggestions(builder, suggestions -> {
                Collection<String> onlinePlayerNames = source.getOnlinePlayerNames();
                onlinePlayerNames.removeIf(string -> {
                    Minecraft client = Minecraft.getInstance();
                    if (client.level != null) {
                        for (AbstractClientPlayer abstractClientPlayer : client.level.players()) {
                            if (abstractClientPlayer.getName().getString().equals(string)) {
                                if (SavedCharterEnvoyData.ClientData.containsEnvoy(abstractClientPlayer.getUUID())) {
                                    return true;
                                }
                            }
                        }
                    }
                    return false;
                });
                Iterable<String> suggestedNames = this.playersOnly ? onlinePlayerNames : Iterables.concat(onlinePlayerNames, source.getSelectedEntities());
                SharedSuggestionProvider.suggest(suggestedNames, suggestions);
            }));
        }
    }
}
