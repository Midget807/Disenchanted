package net.midget807.disenchanted.world.event;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.midget807.disenchanted.DisenchantedMain;
import net.midget807.disenchanted.registry.DisenchantedParticles;
import net.midget807.disenchanted.util.DisenchantedParticleUtil;
import net.midget807.disenchanted.world.data.SavedCharterEnvoyData;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CandleBlock;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class EnvoyAscensionManager extends SavedData {
    public static final Codec<EnvoyAscensionManager> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    EnvoyAscensionEvent.CODEC.listOf().fieldOf("events").forGetter(EnvoyAscensionManager::getEvents)
            ).apply(i, EnvoyAscensionManager::new)
    );
    public static final SavedDataType<EnvoyAscensionManager> TYPE = new SavedDataType<>(
            DisenchantedMain.id("saved_envoy_ascension_manager_data"),
            EnvoyAscensionManager::new,
            CODEC,
            null
    );
    private Map<String, EnvoyAscensionEvent> events = new HashMap<>();

    public EnvoyAscensionManager() {
    }
    public EnvoyAscensionManager(List<EnvoyAscensionEvent> events) {
        this.events = new HashMap<>();
        for (EnvoyAscensionEvent event : events) {
            String uuid = event.getUUIDString();
            this.events.put(uuid, event);
        }
    }

    public void addEvent(EnvoyAscensionEvent event) {
        events.put(event.getUUIDString(), event);
        setDirty();
    }

    public void removeEvent(String uuid) {
        events.remove(uuid);
        setDirty();
    }

    public List<EnvoyAscensionEvent> getEvents() {
        return events.values().stream().toList();
    }

    public void tick(ServerLevel level) {
        for (EnvoyAscensionEvent event : getEvents()) {
            if (event.timer > EnvoyAscensionEvent.MAX_TIMER) {
                events.remove(event.getUUIDString());
                continue;
            }
            event.tick(level);

        }

        if (this.events.size() > 0) {
            setDirty();
        }
    }

    public void removeAllEvents() {
        this.events.clear();
        setDirty();
    }

    public static EnvoyAscensionManager getManager(MinecraftServer server) {
        // See `Level#getDataStorage()` for `Level`-specific data. Our example is global.
        // The first time the following 'computeIfAbsent' function is called, it creates a new 'SavedBlockData'
        // instance and stores it inside the 'DimensionDataStorage'.
        // Subsequent calls to 'computeIfAbsent' returns the saved 'SavedBlockData' NBT on disk to the Codec in our type,
        // using the Codec to decode the NBT into our saved data.
        return server.getDataStorage().computeIfAbsent(TYPE);
    }


    /**EVENT*/
    public static class EnvoyAscensionEvent {
        public static final Codec<EnvoyAscensionEvent> CODEC = RecordCodecBuilder.create(
                i -> i.group(
                        Codec.STRING.fieldOf("uuid").forGetter(EnvoyAscensionEvent::getUUIDString),
                        Codec.INT.fieldOf("timer").forGetter(EnvoyAscensionEvent::getTimer),
                        Codec.STRING.fieldOf("player").forGetter(EnvoyAscensionEvent::getUUIDString),
                        BlockPos.CODEC.fieldOf("pos").forGetter(EnvoyAscensionEvent::getPos)
                ).apply(i, EnvoyAscensionEvent::new)
        );
        public static final int MAX_TIMER = 600;
        private UUID uuid;
        private int timer;
        private UUID player;
        private BlockPos pos;

        public EnvoyAscensionEvent(UUID uuid, int timer, UUID player, BlockPos pos) {
            this.uuid = uuid;
            this.timer = timer;
            this.player = player;
            this.pos = pos;
        }
        public EnvoyAscensionEvent(String uuid, int timer, String player, BlockPos pos) {
            this.uuid = UUID.fromString(uuid);
            this.timer = timer;
            this.player = UUID.fromString(player);
            this.pos = pos;
        }

        public UUID getUUID() {
            return uuid;
        }
        public String getUUIDString() {
            return uuid.toString();
        }
        public void setUUID(UUID uuid) {
            this.uuid = uuid;
        }
        public void setUUID(String uuid) {
            this.uuid = UUID.fromString(uuid);
        }

        public int getTimer() {
            return timer;
        }
        public void incrementTimer() {
            timer++;
        }
        public void setTimer(int timer) {
            this.timer = timer;
        }

        public UUID getPlayerUUID() {
            return player;
        }
        public String getPlayerUUIDString() {
            return player.toString();
        }
        public void setPlayer(Player player) {
            this.player = player.getUUID();
        }
        public void setPlayer(UUID player) {
            this.player = player;
        }
        public void setPlayer(String player) {
            this.player = UUID.fromString(player);
        }

        public BlockPos getPos() {
            return pos;
        }
        public void setPos(BlockPos pos) {
            this.pos = pos;
        }

        public void tick(ServerLevel level) {
            List<BlockPos> candlePositions = new ArrayList<>();
            this.checkCandlePositions(level, candlePositions, this.pos);
            if (this.timer == MAX_TIMER) {
                this.completeEvent(level);
                this.extinguishCandles(candlePositions, level);
            }
            if (candlePositions.size() == 8 && this.checkDeepslatePositions(level) && this.checkRawGold(level)) {
                this.incrementTimer();
                if (this.timer < 560) {
                    for (BlockPos candlePos : candlePositions) {
                        Player player = level.getPlayerByUUID(this.player);
                        if (player != null) {
                            Vec3 start = new Vec3(candlePos.getX() + 0.5, candlePos.getY() + 0.3, candlePos.getZ() + 0.5);
                            Vec3 end = player.position().add(0, player.getScale(), 0);
                            if (this.timer % 10 == 0) {
                                DisenchantedParticleUtil.spawnBeam(level, DisenchantedParticles.GILDED_SPARK, start, end, 0.1, 0.0);
                            }
                        }
                    }
                    level.sendParticles(DisenchantedParticles.GILDED_DUST, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 20, 2, 3, 2, 0.0);
                }
            }
        }

        private boolean checkRawGold(ServerLevel level) {
            return level.getBlockState(this.pos).is(Blocks.RAW_GOLD_BLOCK);
        }

        private boolean checkDeepslatePositions(ServerLevel level) {
            List<BlockPos> deepslatePositions = new ArrayList<>();
            for (int y = -3; y < 4; y++) {
                for (int x = -3; x < 4; x++) {
                    BlockPos checkPos = pos.offset(x, 0, y);
                    switch (y) {
                        case -1, 1, -3, 3: {
                            if (x == 0) {
                                if (level.getBlockState(checkPos).is(Blocks.CHISELED_DEEPSLATE)) {
                                    deepslatePositions.add(checkPos);
                                }
                            }
                            break;
                        }
                        case -2, 2: {
                            if (x == -2 || x == 2) {
                                if (level.getBlockState(checkPos).is(Blocks.CHISELED_DEEPSLATE)) {
                                    deepslatePositions.add(checkPos);
                                }
                            }
                            break;
                        }
                        case 0: {
                            if (x == -3 || x == 3 || x == -1 || x == 1) {
                                if (level.getBlockState(checkPos).is(Blocks.CHISELED_DEEPSLATE)) {
                                    deepslatePositions.add(checkPos);
                                }
                            }
                            break;
                        }
                        default: {
                            break;
                        }
                    }
                }
            }
            return deepslatePositions.size() == 12;
        }

        private void extinguishCandles(List<BlockPos> candlePositions, ServerLevel level) {
            for (BlockPos candlePos : candlePositions) {
                if (level.getBlockState(candlePos).is(BlockTags.CANDLES) && level.getBlockState(candlePos).getValue(CandleBlock.LIT)) {
                    level.getBlockState(candlePos).setValue(CandleBlock.LIT, false);
                    level.updateNeighborsAt(candlePos, level.getBlockState(candlePos).getBlock());
                }
            }
        }

        private void discard(ServerLevel level) {
            EnvoyAscensionManager manager = EnvoyAscensionManager.getManager(level.getServer());
            manager.events.remove(this.uuid);
        }

        private void checkCandlePositions(ServerLevel level, List<BlockPos> candlePositions, BlockPos pos) {
            for (int y = -3; y < 4; y++) {
                for (int x = -3; x < 4; x++) {
                    BlockPos checkPos = pos.offset(x, 1, y);
                    switch (y) {
                        case -3, 3: {
                            if (x == 0) {
                                if (level.getBlockState(checkPos).is(BlockTags.CANDLES) && level.getBlockState(checkPos).getValue(CandleBlock.LIT)) {
                                    candlePositions.add(checkPos);
                                }
                            }
                            break;
                        }
                        case -2, 2: {
                            if (x == -2 || x == 2) {
                                if (level.getBlockState(checkPos).is(BlockTags.CANDLES) && level.getBlockState(checkPos).getValue(CandleBlock.LIT)) {
                                    candlePositions.add(checkPos);
                                }
                            }
                            break;
                        }
                        case 0: {
                            if (x == -3 || x == 3) {
                                if (level.getBlockState(checkPos).is(BlockTags.CANDLES) && level.getBlockState(checkPos).getValue(CandleBlock.LIT)) {
                                    candlePositions.add(checkPos);
                                }
                            }
                            break;
                        }
                        default: {
                            break;
                        }
                    }
                }
            }
        }

        private void completeEvent(ServerLevel level) {
            level.sendParticles(DisenchantedParticles.REVERSE_GILDED_STRAND, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 100, 0, 0, 0, 2.0);

            level.playSound(null, this.pos.above(), SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.NEUTRAL, 1.0f, 1.0f);
            level.playSound(null, this.pos.above(), SoundEvents.WITHER_SPAWN, SoundSource.NEUTRAL, 1.0f, 1.0f);
            SavedCharterEnvoyData envoyData = SavedCharterEnvoyData.getEnvoyData(level.getServer());
            envoyData.addEnvoy(level.getServer(), this.player);
            this.discard(level);
        }
    }
}
