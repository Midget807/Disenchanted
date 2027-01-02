package net.midget807.disenchanted.networking;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedCharterMarkDataPayload;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedEnvoyDataPayload;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.midget807.disenchanted.world.data.SavedCharterMarkData;
import net.midget807.disenchanted.world.event.EnvoyAscensionManager;

import java.util.List;

public class ClientboundPackets {
    public static void handleSyncSavedEnvoyData(SyncSavedEnvoyDataPayload syncSavedEnvoyDataPayload, ClientPlayNetworking.Context context) {
        List<String> uuids = syncSavedEnvoyDataPayload.uuids();
        SavedCharterEnvoyData.ClientData.update(uuids);
    }

    public static void handleSyncSavedCharterMarkData(SyncSavedCharterMarkDataPayload syncSavedCharterMarkDataPayload, ClientPlayNetworking.Context context) {
        List<SavedCharterMarkData.CharterMark> charterMarks = syncSavedCharterMarkDataPayload.charterMarks();
        SavedCharterMarkData.ClientData.update(charterMarks);
    }
}
