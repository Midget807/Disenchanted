package net.midget807.disenchanted.util;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class CharterEnvoyUtil {
    /**Environment: CLIENT ONLY*/
    public static boolean entityIsNearScreenEdge(Entity entity, float partialTicks) {
        Minecraft client = Minecraft.getInstance();
        Camera camera = client.gameRenderer.mainCamera();

        Vec3 cameraPos = camera.position();
        Vec3 entityPos = entity.getPosition(partialTicks).add(0, entity.getBbHeight() / 2, 0);

        Vec3 direction = entityPos.subtract(cameraPos);

        if (camera.entity() == null) return false;

        Vec3 camForwardVec =  new Vec3(camera.forwardVector());
        Vec3 camRightVec = new Vec3(camera.leftVector()).reverse();
        Vec3 camUpVec =  new Vec3(camera.upVector());

        double x = direction.dot(camRightVec);
        double y = direction.dot(camUpVec);
        double z = direction.dot(camForwardVec);

        if (z <= 0) return false;

        double fov = Math.toRadians(client.options.fov().get());
        double aspectRatio = (double) client.getWindow().getWidth() / client.getWindow().getHeight();
        double halfHeight = Math.tan(fov / 2) * z;
        double halfWidth = halfHeight * aspectRatio;

        double screenX = x / halfWidth;
        double screenY = y / halfHeight;
        /**
         * 0.0	50% of screen
         * 0.2	40% of screen
         * 0.5	25% of screen
         * 0.6	20% of screen
         * 0.8	10% of screen
         * 0.9	5% of screen
         * 0.95	2.5% of screen
         * 1.0	At or beyond screen edge
         */
        double threshold = 0.8;

        return Math.abs(screenX) >= threshold || Math.abs(screenY) >= threshold;
    }
}
