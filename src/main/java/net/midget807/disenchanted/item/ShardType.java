package net.midget807.disenchanted.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;

public enum ShardType {
    FRACTURED("fractured", "Fractured Shard", ParticleTypes.SOUL_FIRE_FLAME,
            "The Heavens Split. Sky Fracture has Descended.", FracturedShardItem::finishRitual),
    ABYSSOPALEGIC("abyssopalegic", "Abyssopalegic Shard", ParticleTypes.SOUL,
            "The Abyss Stares Back. The Scylla Fang has Emerged.", AbyssopalegicShardItem::finishRitual),
    INFERNAL("infernal", "Infernal Shard", ParticleTypes.FLAME,
            "The Draconic Inferno Blazes. The Draconian Edge has Manifested.", InfernalShardItem::finishRitual),
    HERETIC("heretic", "Heretic Crystal", new DustParticleOptions( 0xAA0000, 1.0F),
            "Ancient blood hungers for retribution. The Blood Tithe has Manifested.", HereticCrystalItem::finishRitual),
    COVERTOUS("tempest", "Tempest Fragment", ParticleTypes.POOF,
            "The ceaseless storm reaches it's zenith. The Storm's Eye has made Landfall.", CovertousCrystalItem::finishRitual),
    GILDED("unstable", "Unstable Fragment", ParticleTypes.POOF,
            "§k123§r Reality unthreads. The Dissonance has Entered. §k123§r", HereticCrystalItem::finishRitual);

    @FunctionalInterface
    public interface Finisher {
        void finish(ServerLevel level, BlockPos pos);
    }

    private final String id;
    private final String displayName;
    private final ParticleOptions particle;
    private final String completeMessage;
    private final Finisher finisher;

    ShardType(String id, String displayName, ParticleOptions particle, String completeMessage, Finisher finisher) {
        this.id = id;
        this.displayName = displayName;
        this.particle = particle;
        this.completeMessage = completeMessage;
        this.finisher = finisher;
    }

    public String id() { return id; }
    public String displayName() { return displayName; }
    public ParticleOptions particle() { return particle; }
    public String completeMessage() { return completeMessage; }
    public void finish(ServerLevel level, BlockPos pos) { finisher.finish(level, pos); }

    public static ShardType byId(String id) {
        for (ShardType type : values()) {
            if (type.id.equals(id)) return type;
        }
        return null;
    }
}
