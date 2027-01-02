package net.midget807.disenchanted.registry.client;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.client.renderer.RenderPipelines;

public class DisenchantedRenderPipelines {
    public static final RenderPipeline CHARTER_MARK = RenderPipelines.register(RenderPipeline.builder(RenderPipelines.DEBUG_FILLED_SNIPPET)
            .withLocation(DisenchantedMain.id("pipeline/charter_mark"))
            .build()
    );

    public static void registerModRenderPipelines() {
        DisenchantedMain.LOGGER.info("(Client) Registering Disenchanted Render Pipelines");
    }
}
