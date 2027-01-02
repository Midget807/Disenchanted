package net.midget807.disenchanted.world.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedCharterMarkDataPayload;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.UUIDUtil;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SavedCharterMarkData extends SavedData {
    private static final Codec<SavedCharterMarkData> CODEC = CharterMark.CODEC.listOf().xmap(SavedCharterMarkData::new, savedData -> savedData.charterMarks);
    private static final SavedDataType<SavedCharterMarkData> TYPE = new SavedDataType<>(
            DisenchantedMain.id("saved_charter_mark_data"),
            SavedCharterMarkData::new,
            CODEC,
            null
    );
    public List<CharterMark> charterMarks;

    public SavedCharterMarkData() {

    }

    public SavedCharterMarkData(List<CharterMark> charterMarks) {
        this.charterMarks = new ArrayList<>(charterMarks);
    }

    public List<CharterMark> getCharterMarks() {
        return charterMarks;
    }

    public void addCharterMark(MinecraftServer server, CharterMark charterMark) {
        this.charterMarks.add(charterMark);
        setDirty(server);
    }

    public boolean removeCharterMark(MinecraftServer server, CharterMark charterMark) {
        boolean remove = this.charterMarks.remove(charterMark);
        setDirty(server);
        return remove;
    }

    public void clear(MinecraftServer server) {
        this.charterMarks.clear();
        setDirty(server);
    }

    public static SavedCharterMarkData getMarkData(MinecraftServer server) {
        // See `Level#getDataStorage()` for `Level`-specific data. Our example is global.
        // The first time the following 'computeIfAbsent' function is called, it creates a new 'SavedBlockData'
        // instance and stores it inside the 'DimensionDataStorage'.
        // Subsequent calls to 'computeIfAbsent' returns the saved 'SavedBlockData' NBT on disk to the Codec in our type,
        // using the Codec to decode the NBT into our saved data.
        return server.getDataStorage().computeIfAbsent(TYPE);
    }

    public void setDirty(MinecraftServer server) {
        setDirty();
        for (ServerPlayer serverPlayer : server.getPlayerList().getPlayers()) {
            ServerPlayNetworking.send(serverPlayer, new SyncSavedCharterMarkDataPayload(this.charterMarks));
        }
    }

    public void tick(ServerLevel level) {
        boolean dirty = charterMarks.removeIf(charterMark -> charterMark.isExpired(level.getGameTime()));
        if (dirty) {
            setDirty(level.getServer());
        }
    }

    public static class ClientData {
        private static List<CharterMark> charterMarks = new ArrayList<>();

        public static List<CharterMark> getCharterMarks() {
            return charterMarks;
        }

        public static void update(List<CharterMark> newMarks) {
            charterMarks.clear();
            charterMarks.addAll(newMarks);
        }
        public static void tick(ClientLevel level) {
            charterMarks.removeIf(charterMark -> charterMark.isExpired(level.getGameTime()));
        }
    }

    public record CharterMark(UUID uuid, long startTime, int maxAge, double x, double y, double z) {
        public static final Codec<CharterMark> CODEC = RecordCodecBuilder.create(
                i -> i.group(
                        UUIDUtil.CODEC.fieldOf("uuid").forGetter(CharterMark::uuid),
                        Codec.LONG.fieldOf("startTime").forGetter(CharterMark::startTime),
                        Codec.INT.fieldOf("maxAge").forGetter(CharterMark::maxAge),
                        Codec.DOUBLE.fieldOf("x").forGetter(CharterMark::x),
                        Codec.DOUBLE.fieldOf("y").forGetter(CharterMark::y),
                        Codec.DOUBLE.fieldOf("z").forGetter(CharterMark::z)
                ).apply(i, CharterMark::new)
        );
        public boolean isExpired(long gameTime) {
            return gameTime - this.startTime >= this.maxAge;
        }
    }
}
