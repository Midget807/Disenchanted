package net.midget807.disenchanted.registry;

import net.fabricmc.fabric.api.command.v2.ArgumentTypeRegistry;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.command.EnvoyDebugCommand;
import net.midget807.disenchanted.command.RitualDebugCommand;
import net.midget807.disenchanted.command.ShardTypeArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.commands.synchronization.SingletonArgumentInfo;
import net.minecraft.server.permissions.Permissions;

public class DisenchantedCommands {
    public static void execute() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("disenchanted")
                    .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_MODERATOR))
                    .then(RitualDebugCommand.execute(dispatcher, registryAccess, environment))
                    .then(Commands.literal("charter")
                            .then(EnvoyDebugCommand.execute())
                    )
            );
        });
    }

    public static void registerModCommands() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Commands");
        registerArguments();
        execute();
    }

    private static void registerArguments() {
        ArgumentTypeRegistry.registerArgumentType(
                DisenchantedMain.id("shard_type"),
                ShardTypeArgumentType.class,
                SingletonArgumentInfo.contextFree(ShardTypeArgumentType::new)
        );
    }
}
