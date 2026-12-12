package fr.madu59.irisextra.mixin.compat.iris.culling;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.culling.ShadowBackFaceCullingState;
import com.mojang.blaze3d.opengl.GlCommandEncoder;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.programs.ShaderMap;
import net.irisshaders.iris.shadows.ShadowRenderingState;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "com.mojang.blaze3d.opengl.GlCommandEncoder", remap = false)
public abstract class GlCommandEncoderMixin {
    @Shadow
    @Nullable
    private RenderPipeline lastPipeline;

    @Inject(method = "trySetup", at = @At("HEAD"))
    private void irisextra$forceReapply(CallbackInfoReturnable<Boolean> cir) {
        if (ShadowRenderingState.areShadowsCurrentlyBeingRendered()
                && SettingsManager.SHADOW_BACK_FACE_CULLING.getValue() != ShadowBackFaceCullingState.DISABLED) {
            this.lastPipeline = null;
        }
    }

    @Inject(method = "applyPipelineState", at = @At("RETURN"))
    private void irisextra$shadowCull(RenderPipeline pipeline, CallbackInfo ci) {
        if (!ShadowRenderingState.areShadowsCurrentlyBeingRendered() || !pipeline.isCull()) return;
        ShadowBackFaceCullingState mode = SettingsManager.SHADOW_BACK_FACE_CULLING.getValue();
        if (mode == ShadowBackFaceCullingState.DISABLED) return;
        if (!pipeline.getLocation().getNamespace().contains("sodium")) return;
        if (pipeline.getColorTargetState().blendFunction().isPresent()) return;
        boolean cutout = pipeline.getShaderDefines().asSourceDirectives().contains("CUTOUT");
        if (cutout || mode == ShadowBackFaceCullingState.TERRAIN) GlStateManager._enableCull();
    }
}
