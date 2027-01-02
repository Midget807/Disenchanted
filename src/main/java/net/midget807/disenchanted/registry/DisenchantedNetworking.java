package net.midget807.disenchanted.registry;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.networking.ClientboundPackets;
import net.midget807.disenchanted.networking.ServerboundPackets;
import net.midget807.disenchanted.networking.payload.c2s.SelectArmorBoxItemC2SPayload;
import net.midget807.disenchanted.networking.payload.c2s.SelectTripleShotItemC2SPayload;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedCharterMarkDataPayload;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedEnvoyDataPayload;
import net.minecraft.network.RegistryFriendlyByteBuf;

public class DisenchantedNetworking {

    private static void registerClientbound(PayloadTypeRegistry<RegistryFriendlyByteBuf> registry) {
        // These are S2C

        registry.register(SyncSavedEnvoyDataPayload.TYPE, SyncSavedEnvoyDataPayload.STREAM_CODEC);
        ClientPlayNetworking.registerGlobalReceiver(SyncSavedEnvoyDataPayload.TYPE, ClientboundPackets::handleSyncSavedEnvoyData);
        registry.register(SyncSavedCharterMarkDataPayload.TYPE, SyncSavedCharterMarkDataPayload.STREAM_CODEC);
        ClientPlayNetworking.registerGlobalReceiver(SyncSavedCharterMarkDataPayload.TYPE, ClientboundPackets::handleSyncSavedCharterMarkData);
    }
    private static void registerServerbound(PayloadTypeRegistry<RegistryFriendlyByteBuf> registry) {
        // These are C2S

        registry.register(SelectTripleShotItemC2SPayload.TYPE, SelectTripleShotItemC2SPayload.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(SelectTripleShotItemC2SPayload.TYPE, ServerboundPackets::handleSelectTripleShotItemPayload);
        registry.register(SelectArmorBoxItemC2SPayload.TYPE, SelectArmorBoxItemC2SPayload.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(SelectArmorBoxItemC2SPayload.TYPE, ServerboundPackets::handleSelectArmorBoxItemPayload);
    }

    public static void registerModNetworkingServerside() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Networking Serverside");
        registerClientbound(PayloadTypeRegistry.clientboundPlay());
        registerServerbound(PayloadTypeRegistry.serverboundPlay());
    }
}
