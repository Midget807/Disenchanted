package net.midget807.disenchanted.world.data;

import com.mojang.serialization.Codec;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SavedCharterEnvoyData extends SavedData {
    private static final Codec<SavedCharterEnvoyData> CODEC = Codec.STRING.listOf().xmap(SavedCharterEnvoyData::new, savedData -> savedData.envoys);
    private static final SavedDataType<SavedCharterEnvoyData> TYPE = new SavedDataType<>(
            DisenchantedMain.id("saved_charter_envoy_data"),
            SavedCharterEnvoyData::new,
            CODEC,
            null
    );
    public List<String> envoys = new ArrayList<String>();

    public SavedCharterEnvoyData() {
    }

    public SavedCharterEnvoyData(List<String> envoys) {
        this.envoys = new ArrayList<>(envoys);
    }

    public List<String> getEnvoys() {
        return this.envoys;
    }
    public List<UUID> getEnvoyUUIDs() {
        List<UUID> uuids = new ArrayList<>();
        envoys.forEach(string -> {
            UUID uuid = UUID.fromString(string);
            uuids.add(uuid);
        });
        return uuids;
    }

    public void addEnvoy(String uuid) {
        this.envoys.add(uuid);
        setDirty();
    }
    public void addEnvoy(UUID uuid) {
        this.envoys.add(uuid.toString());
        setDirty();
    }

    public boolean removeEnvoy(String uuid) {
        boolean remove = this.envoys.remove(uuid);
        setDirty();
        return remove;
    }
    public boolean removeEnvoy(UUID uuid) {
        boolean remove = this.envoys.remove(uuid.toString());
        setDirty();
        return remove;
    }

    public void setEnvoys(List<String> envoys) {
        this.envoys = envoys;
        setDirty();
    }
    public void setEnvoyUUIDs(List<UUID> envoys) {
        List<String> strings = new ArrayList<>();
        for (UUID uuid : envoys) {
            strings.add(uuid.toString());
        }
        this.envoys = strings;
        setDirty();
    }

    public boolean containsEnvoy(String uuid) {
        return this.envoys.contains(uuid);
    }
    public boolean containsEnvoy(UUID uuid) {
        return this.envoys.contains(uuid.toString());
    }

    public void clear() {
        this.envoys.clear();
        setDirty();
    }

    public static SavedCharterEnvoyData getEnvoyData(MinecraftServer server) {
        // See `Level#getDataStorage()` for `Level`-specific data. Our example is global.
        // The first time the following 'computeIfAbsent' function is called, it creates a new 'SavedBlockData'
        // instance and stores it inside the 'DimensionDataStorage'.
        // Subsequent calls to 'computeIfAbsent' returns the saved 'SavedBlockData' NBT on disk to the Codec in our type,
        // using the Codec to decode the NBT into our saved data.
        return server.getDataStorage().computeIfAbsent(TYPE);
    }

}
