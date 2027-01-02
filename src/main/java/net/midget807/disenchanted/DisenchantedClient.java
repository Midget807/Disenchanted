package net.midget807.disenchanted;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.midget807.disenchanted.entity.client.EchoArrowRenderer;
import net.midget807.disenchanted.entity.client.ExplosiveArrowRenderer;
import net.midget807.disenchanted.entity.client.FrostArrowRenderer;
import net.midget807.disenchanted.entity.client.MagicArrowRenderer;
import net.midget807.disenchanted.entity.client.RicochetArrowRenderer;
import net.midget807.disenchanted.entity.client.WarpArrowRenderer;
import net.midget807.disenchanted.event.client.ClientTickEventListener;
import net.midget807.disenchanted.event.client.ClientTooltipComponentListener;
import net.midget807.disenchanted.particle.BrightSuspendedParticle;
import net.midget807.disenchanted.particle.BrightSuspendedTownParticle;
import net.midget807.disenchanted.particle.ExpandParticle;
import net.midget807.disenchanted.particle.ReverseExpandParticle;
import net.midget807.disenchanted.particle.SonarPulseParticle;
import net.midget807.disenchanted.registry.DisenchantedEntities;
import net.midget807.disenchanted.registry.DisenchantedMenus;
import net.midget807.disenchanted.registry.DisenchantedModEffects;
import net.midget807.disenchanted.registry.DisenchantedParticles;
import net.midget807.disenchanted.registry.client.DisenchantedKeys;
import net.midget807.disenchanted.registry.client.DisenchantedRenderPipelines;
import net.midget807.disenchanted.render.CharterMarkPipeline;
import net.midget807.disenchanted.screen.FletchingScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.particle.PortalParticle;
import net.minecraft.client.particle.ReversePortalParticle;
import net.minecraft.client.particle.SuspendedParticle;
import net.minecraft.client.particle.SuspendedTownParticle;
import net.minecraft.client.particle.TotemParticle;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;

public class DisenchantedClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DisenchantedRenderPipelines.registerModRenderPipelines();
        DisenchantedKeys.registerModKeys();

        CharterMarkPipeline.init();

        MenuScreens.register(DisenchantedMenus.FLETCHING, FletchingScreen::new);

        EntityRenderers.register(DisenchantedEntities.FROST_ARROW, FrostArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.EXPLOSIVE_ARROW, ExplosiveArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.WARP_ARROW, WarpArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.RICOCHET_ARROW, RicochetArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.MAGIC_ARROW, MagicArrowRenderer::new);
        EntityRenderers.register(DisenchantedEntities.ECHO_ARROW, EchoArrowRenderer::new);

        ParticleProviderRegistry.getInstance().register(DisenchantedParticles.SONAR_PULSE, SonarPulseParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(DisenchantedParticles.GILDED_STRAND, ExpandParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(DisenchantedParticles.REVERSE_GILDED_STRAND, ReverseExpandParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(DisenchantedParticles.GILDED_DUST, BrightSuspendedParticle.SporeProvider::new);
        ParticleProviderRegistry.getInstance().register(DisenchantedParticles.GILDED_SPARK, BrightSuspendedTownParticle.Provider::new);
        ParticleProviderRegistry.getInstance().register(DisenchantedParticles.GILDED_STAR, TotemParticle.Provider::new);

        ClientTooltipComponentListener.execute();
        ClientTickEventListener.execute();

        hideWhenHaemorrhaged(VanillaHudElements.HEALTH_BAR);
        hideWhenHaemorrhaged(VanillaHudElements.FOOD_BAR);
        hideWhenHaemorrhaged(VanillaHudElements.MOB_EFFECTS);
    }

    private static void hideWhenHaemorrhaged(Identifier element) {
        HudElementRegistry.replaceElement(element, vanilla -> (graphics, delta) -> {
                    var player = Minecraft.getInstance().player;
                    if (player == null || !player.hasEffect(DisenchantedModEffects.HAEMORRHAGED)) {
                        vanilla.extractRenderState(graphics, delta);
                    }
                }
        );
    }
}
