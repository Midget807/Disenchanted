package net.midget807.disenchanted.networking.payload.s2c;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import java.util.List;

public record SyncSavedEnvoyDataPayload(List<String> uuids) implements CustomPacketPayload {
    public static final Type<SyncSavedEnvoyDataPayload> TYPE = new Type<>(DisenchantedMain.id("sync_saved_envoy_manager"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncSavedEnvoyDataPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), SyncSavedEnvoyDataPayload::uuids,
            SyncSavedEnvoyDataPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
