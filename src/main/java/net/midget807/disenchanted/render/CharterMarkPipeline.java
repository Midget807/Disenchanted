package net.midget807.disenchanted.render;

import com.mojang.renderpearl.api.commands.RenderPass;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionContext;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelTerrainRenderContext;
import net.midget807.disenchanted.world.data.SavedCharterMarkData;
import net.minecraft.client.renderer.StagedVertexBuffer;
import net.minecraft.client.renderer.rendertype.RenderType;

import java.util.List;

public class CharterMarkPipeline {
    private static CharterMarkPipeline instance;
    private List<CharterMarkRenderState> markStates;

    private static final StagedVertexBuffer STAGED_BUFFER = new StagedVertexBuffer(() -> "Charter Mark Buffer", RenderType.SMALL_BUFFER_SIZE);
    private StagedVertexBuffer.Draw draw;

    private CharterMarkPipeline() {
        LevelExtractionEvents.END_EXTRACTION.register(instance::extractMark);
        LevelRenderEvents.BEFORE_RENDER_PASS.register(instance::prepare);
        LevelRenderEvents.END_MAIN.register(_ -> STAGED_BUFFER.endFrame());
    }


    public static void init() {
        if (instance == null) {
            instance = new CharterMarkPipeline();
        }
    }

    public static CharterMarkPipeline getInstance() {
        return instance;
    }

    private void extractMark(LevelExtractionContext context) {
        SavedCharterMarkData.ClientData.getCharterMarks().forEach(charterMarkData -> {
            markStates.add(new CharterMarkRenderState(
                    charterMarkData.uuid(),
                    charterMarkData.startTime(),
                    charterMarkData.maxAge(),
                    charterMarkData.x(),
                    charterMarkData.y(),
                    charterMarkData.z()
            ));
        });
    }

    private void prepare(LevelTerrainRenderContext context) {
    }

    public void draw(RenderPass renderPass) {

    }

    public static void close() {
        STAGED_BUFFER.close();
    }
}
