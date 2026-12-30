package net.midget807.disenchanted.world.data;

import com.mojang.serialization.Codec;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SavedCharterDelegateData extends SavedData {
    private static final Codec<SavedCharterDelegateData> CODEC = Codec.STRING.listOf().xmap(SavedCharterDelegateData::new, savedData -> savedData.delegates);
    private static final SavedDataType<SavedCharterDelegateData> TYPE = new SavedDataType<>(
            DisenchantedMain.id("saved_charter_delegate_data"),
            SavedCharterDelegateData::new,
            CODEC,
            null
    );
    public List<String> delegates = new ArrayList<String>();

    public SavedCharterDelegateData() {
    }

    public SavedCharterDelegateData(List<String> envoys) {
        this.delegates = new ArrayList<>(envoys);
    }

    public List<String> getDelegates() {
        return this.delegates;
    }
    public List<UUID> getDelegateUUIDs() {
        List<UUID> uuids = new ArrayList<>();
        delegates.forEach(string -> {
            UUID uuid = UUID.fromString(string);
            uuids.add(uuid);
        });
        return uuids;
    }

    public void addDelegate(String uuid) {
        this.delegates.add(uuid);
        setDirty();
    }
    public void addDelegate(UUID uuid) {
        this.delegates.add(uuid.toString());
        setDirty();
    }

    public boolean removeDelegate(String uuid) {
        boolean remove = this.delegates.remove(uuid);
        setDirty();
        return remove;
    }
    public boolean removeDelegate(UUID uuid) {
        boolean remove = this.delegates.remove(uuid.toString());
        setDirty();
        return remove;
    }

    public void setDelegates(List<String> delegates) {
        this.delegates = delegates;
        setDirty();
    }
    public void setDelegateUUIDs(List<UUID> envoys) {
        List<String> strings = new ArrayList<>();
        for (UUID uuid : envoys) {
            strings.add(uuid.toString());
        }
        this.delegates = strings;
        setDirty();
    }

    public boolean containsDelegate(String uuid) {
        return this.delegates.contains(uuid);
    }
    public boolean containsDelegate(UUID uuid) {
        return this.delegates.contains(uuid.toString());
    }

    public static SavedCharterDelegateData getDelegateData(MinecraftServer server) {
        // See `Level#getDataStorage()` for `Level`-specific data. Our example is global.
        // The first time the following 'computeIfAbsent' function is called, it creates a new 'SavedBlockData'
        // instance and stores it inside the 'DimensionDataStorage'.
        // Subsequent calls to 'computeIfAbsent' returns the saved 'SavedBlockData' NBT on disk to the Codec in our type,
        // using the Codec to decode the NBT into our saved data.
        return server.getDataStorage().computeIfAbsent(TYPE);
    }

}
