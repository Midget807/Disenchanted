package net.midget807.disenchanted.command;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

import java.util.Collection;

import static net.minecraft.commands.Commands.*;

public class EnvoyDebugCommand {
    public static ArgumentBuilder<CommandSourceStack, ?> execute() {
        return literal("envoys")
                .then(literal("list")
                        .executes(EnvoyDebugCommand::executeList)
                )
                .then(literal("add")
                        .then(argument("targets", EntityArgument.players())
                                .executes(context -> executeAdd(context, EntityArgument.getPlayers(context, "targets")))
                        )
                )
                .then(literal("remove")
                        .then(argument("targets", EntityArgument.players())
                                .executes(context -> executeRemove(context, EntityArgument.getPlayers(context, "targets")))
                        )
                );
    }

    private static int executeAdd(CommandContext<CommandSourceStack> context, Collection<ServerPlayer> players) {
        MinecraftServer server = context.getSource().getServer();
        SavedCharterEnvoyData savedEnvoys = SavedCharterEnvoyData.getEnvoyData(server);

        for (ServerPlayer player : players) {
            if (!savedEnvoys.containsEnvoy(player.getUUID())) {
                savedEnvoys.addEnvoy(player.getUUID());
                context.getSource().sendSuccess(() -> Component.literal("Added ").append(player.getDisplayName().getString()).append(Component.literal("to envoys")), true);
            }
        }
        return 1;
    }

    private static int executeRemove(CommandContext<CommandSourceStack> context, Collection<ServerPlayer> players) {
        MinecraftServer server = context.getSource().getServer();
        SavedCharterEnvoyData savedEnvoys = SavedCharterEnvoyData.getEnvoyData(server);

        for (ServerPlayer player : players) {
            if (savedEnvoys.containsEnvoy(player.getUUID())) {
                savedEnvoys.removeEnvoy(player.getUUID());
                context.getSource().sendSuccess(() -> Component.literal("Removed ").append(player.getDisplayName().getString()).append(Component.literal("from envoys")), true);
            }
        }
        return 1;
    }

    private static int executeList(CommandContext<CommandSourceStack> context) {
        MinecraftServer server = context.getSource().getServer();
        SavedCharterEnvoyData savedEnvoys = SavedCharterEnvoyData.getEnvoyData(server);
        context.getSource().sendSuccess(() -> {
            Component component = Component.literal("Charter Envoys are: ");
            for (String uuid : savedEnvoys.getEnvoys()) {
                ServerPlayer serverPlayer = server.getPlayerList().getPlayer(uuid);
                if (serverPlayer != null) {
                    if (!uuid.equals(savedEnvoys.getEnvoys().getFirst())) {
                        component = component.copy().append(Component.literal(", ").withColor(TextColor.WHITE));
                    }
                    component = component.copy().append(serverPlayer.getDisplayName().copy().withColor(TextColor.GOLD));
                }
            }
            return component;
        }, true);
        return 1;
    }
}
