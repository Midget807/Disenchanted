package net.midget807.disenchanted.item;

import net.midget807.disenchanted.registry.DisenchantedItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;

public enum ShardType {
    FRACTURED("fractured", "Fractured Shard", ParticleTypes.SOUL_FIRE_FLAME,
            "The Heavens Split. Sky Fracture has Descended.", FracturedShardItem::finishRitual),
    ABYSSOPALEGIC("abyssopalegic", "Abyssopalegic Shard", ParticleTypes.SOUL,
            "The Abyss Stares Back. The Scylla Fang has Emerged.", AbyssopalegicShardItem::finishRitual),
    INFERNAL("infernal", "Infernal Shard", ParticleTypes.FLAME,
            "The Draconic Inferno Blazes. The Draconian Edge has Manifested.", InfernalShardItem::finishRitual),
    HERETIC("heretic", "Heretic Shard", new DustParticleOptions( 0xAA0000, 1.0F),
            "Ancient blood hungers for retribution. The Sin of Malice has Manifested.", HereticShardItem::finishRitual),
    COVERTOUS("covertous", "Covertous Shard", new DustParticleOptions( 0x006400, 1.0F),
            "The ceaseless greed of man blights the world. The Sin of Avarice has Manifested.", CovertousShardItem::finishRitual),
    AMETHYST("amethyst", "Amethyst", new DustParticleOptions( 0x800080, 1.0F),
            "Enchanted power concentrates at the ritual altar. A Crystalised Affinity has Formed.", GreaterAmethystShardItem::finishRitual);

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
