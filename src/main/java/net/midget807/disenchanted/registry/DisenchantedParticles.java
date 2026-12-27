package net.midget807.disenchanted.registry;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public class DisenchantedParticles {
    public static final SimpleParticleType SONAR_PULSE = registerSimple("sonar_pulse", true);
    public static final SimpleParticleType GILDED_STRAND = registerSimple("gilded_strand", true);
    public static final SimpleParticleType REVERSE_GILDED_STRAND = registerSimple("reverse_gilded_strand", true);
    public static final SimpleParticleType GILDED_DUST = registerSimple("gilded_dust", true);
    public static final SimpleParticleType GILDED_SPARK = registerSimple("gilded_spark", true);
    public static final SimpleParticleType GILDED_STAR = registerSimple("gilded_star", true);

    private static SimpleParticleType registerSimple(String name, boolean alwaysShow) {
        return Registry.register(BuiltInRegistries.PARTICLE_TYPE, DisenchantedMain.id(name), FabricParticleTypes.simple(alwaysShow));
    }



    public static void registerModParticles() {
        DisenchantedMain.LOGGER.info("Registering Disenchanted Particles");
    }
}
