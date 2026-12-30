package net.midget807.disenchanted.util;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

public class DisenchantedParticleUtil {
    public static void spawnBeam(ServerLevel level, ParticleOptions particle, Vec3 start, Vec3 end, double spacing, double speed) {
        Vec3 vecDelta = end.subtract(start);
        double distance = vecDelta.length();

        if (distance < spacing || distance <= 0) return;

        Vec3 direction = vecDelta.normalize();
        Vec3 velocity = direction.scale(speed);

        int numberOfPoints = Math.max(1, (int) Math.ceil(distance / spacing));
        for (int i = 0; i < numberOfPoints; i++) {
            double t = (double) i / numberOfPoints;

            Vec3 pos = start.lerp(end, t);

            level.sendParticles(particle, pos.x, pos.y, pos.z, 0, velocity.x, velocity.y, velocity.z, 0);
        }
    }
}
