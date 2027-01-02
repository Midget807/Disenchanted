package net.midget807.disenchanted.networking.payload.s2c;

import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.world.data.SavedCharterMarkData;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

import java.util.List;

public record SyncSavedCharterMarkDataPayload(List<SavedCharterMarkData.CharterMark> charterMarks) implements CustomPacketPayload {
    public static final Type<SyncSavedCharterMarkDataPayload> TYPE = new Type<>(DisenchantedMain.id("sync_saved_charter_mark_manager"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncSavedCharterMarkDataPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.fromCodec(SavedCharterMarkData.CharterMark.CODEC).apply(ByteBufCodecs.list()), SyncSavedCharterMarkDataPayload::charterMarks,
            SyncSavedCharterMarkDataPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
