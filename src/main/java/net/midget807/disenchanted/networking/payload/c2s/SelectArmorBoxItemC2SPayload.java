package net.midget807.disenchanted.networking.payload.c2s;

import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record SelectArmorBoxItemC2SPayload(int slotId, int selectedItemIndex) implements CustomPacketPayload {
    public static final Type<SelectArmorBoxItemC2SPayload> TYPE = new Type<>(DisenchantedMain.id("select_armor_box_item"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SelectArmorBoxItemC2SPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, SelectArmorBoxItemC2SPayload::slotId,
            ByteBufCodecs.INT, SelectArmorBoxItemC2SPayload::selectedItemIndex,
            SelectArmorBoxItemC2SPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
