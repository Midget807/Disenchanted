package net.midget807.disenchanted.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedCharterMarkDataPayload;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedEnvoyDataPayload;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.midget807.disenchanted.world.data.SavedCharterMarkData;
import net.minecraft.server.level.ServerPlayer;

public class ServerLifecycleEventListener {
    public static void execute() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            SavedCharterEnvoyData envoyData = SavedCharterEnvoyData.getEnvoyData(server);
            SavedCharterMarkData charterMarkData = SavedCharterMarkData.getMarkData(server);
            for (ServerPlayer serverPlayer : server.getPlayerList().getPlayers()) {
                ServerPlayNetworking.send(serverPlayer, new SyncSavedEnvoyDataPayload(envoyData.getEnvoys()));
                ServerPlayNetworking.send(serverPlayer, new SyncSavedCharterMarkDataPayload(charterMarkData.getCharterMarks()));
            }
        });
    }
}
