package net.midget807.disenchanted.world.data;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.networking.payload.s2c.SyncSavedEnvoyDataPayload;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import org.w3c.dom.Attr;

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

    public void addEnvoy(MinecraftServer server, String uuid) {
        this.envoys.add(uuid);
        setDirty(server);
    }
    public void addEnvoy(MinecraftServer server, UUID uuid) {
        addEnvoy(server, uuid.toString());
    }

    public boolean removeEnvoy(MinecraftServer server, String uuid) {
        boolean remove = this.envoys.remove(uuid);
        setDirty(server);
        return remove;
    }
    public boolean removeEnvoy(MinecraftServer server, UUID uuid) {
        return removeEnvoy(server, uuid.toString());
    }

    public void setEnvoys(MinecraftServer server, List<String> envoys) {
        this.envoys = envoys;
        setDirty(server);
    }
    public void setEnvoyUUIDs(MinecraftServer server, List<UUID> envoys) {
        List<String> strings = new ArrayList<>();
        for (UUID uuid : envoys) {
            strings.add(uuid.toString());
        }
        this.setEnvoys(server, strings);
    }

    public boolean containsEnvoy(String uuid) {
        return this.envoys.contains(uuid);
    }
    public boolean containsEnvoy(UUID uuid) {
        return this.envoys.contains(uuid.toString());
    }

    public void clear(MinecraftServer server) {
        this.envoys.clear();
        setDirty(server);
    }

    public static SavedCharterEnvoyData getEnvoyData(MinecraftServer server) {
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
            ServerPlayNetworking.send(serverPlayer, new SyncSavedEnvoyDataPayload(this.envoys));
        }
    }

    public static boolean contains(MinecraftServer server, Player player) {
        SavedCharterEnvoyData data = getEnvoyData(server);
        return data.containsEnvoy(player.getUUID());
    }
    public static boolean contains(MinecraftServer server, UUID playerUUID) {
        SavedCharterEnvoyData data = getEnvoyData(server);
        return data.containsEnvoy(playerUUID);
    }
    public static boolean contains(MinecraftServer server, String playerUUID) {
        SavedCharterEnvoyData data = getEnvoyData(server);
        return data.containsEnvoy(playerUUID);
    }

    public static class ClientData {
        public static List<String> envoys = new ArrayList<String>();

        public static boolean containsEnvoy(String uuid) {
            return envoys.contains(uuid);
        }
        public static boolean containsEnvoy(UUID uuid) {
            return envoys.contains(uuid.toString());
        }

        public static void update(List<String> uuids) {
            envoys.clear();
            envoys.addAll(uuids);
        }
    }
}
