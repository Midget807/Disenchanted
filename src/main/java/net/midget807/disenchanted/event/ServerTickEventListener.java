package net.midget807.disenchanted.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.midget807.disenchanted.world.event.EnvoyAscensionManager;
import net.minecraft.server.MinecraftServer;

public class ServerTickEventListener {
    public static void execute() {
        ServerTickEvents.END_LEVEL_TICK.register(serverLevel -> {
            MinecraftServer server = serverLevel.getServer();

            EnvoyAscensionManager manager = EnvoyAscensionManager.getManager(server);
            manager.tick(serverLevel);
        });


        ServerTickEvents.END_SERVER_TICK.register(server -> {

        });
    }
}
