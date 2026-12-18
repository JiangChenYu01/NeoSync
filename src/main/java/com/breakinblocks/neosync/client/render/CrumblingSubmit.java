package com.breakinblocks.neosync.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.jetbrains.annotations.Nullable;

/**
 * 26.3: {@code submitCrumblingOverlay} dereferences the overlay unconditionally,
 * so passing {@code null} (the normal, not-breaking case) crashes. Route to the
 * plain {@code submitModel} path when there is no overlay.
 */
public final class CrumblingSubmit {
    private CrumblingSubmit() {}

    public static <S> void submit(
            SubmitNodeCollector collector,
            Model<? super S> model,
            S state,
            PoseStack poseStack,
            RenderType renderType,
            int lightCoords,
            int overlayCoords,
            int color,
            @Nullable CrumblingOverlay breakProgress) {
        if (breakProgress == null) {
            collector.submitModel(model, state, poseStack, renderType, lightCoords, overlayCoords, color);
        } else {
            collector.submitCrumblingOverlay(
                    model, state, poseStack, renderType, lightCoords, overlayCoords, color, breakProgress);
        }
    }
}
