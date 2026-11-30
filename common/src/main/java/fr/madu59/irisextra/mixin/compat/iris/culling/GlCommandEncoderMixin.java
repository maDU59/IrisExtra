package fr.madu59.irisextra.mixin.compat.iris.culling;

import com.mojang.renderpearl.backend.opengl.GlProgram;
import com.mojang.renderpearl.backend.opengl.GlRenderPass;
import com.mojang.renderpearl.backend.opengl.GlStateManager;
import fr.madu59.irisextra.config.SettingsManager;
import fr.madu59.irisextra.culling.ShadowBackFaceCullingState;
import net.irisshaders.iris.Iris;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.pipeline.WorldRenderingPipeline;
import net.irisshaders.iris.pipeline.programs.ShaderKey;
import net.irisshaders.iris.pipeline.programs.ShaderMap;
import net.irisshaders.iris.shadows.ShadowRenderingState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "com.mojang.renderpearl.backend.opengl.GlCommandEncoder", remap = false)
public abstract class GlCommandEncoderMixin {
    @Inject(method = "setupDraw", at = @At("RETURN"))
    private void shadowCull$apply(GlRenderPass renderPass, CallbackInfo ci) {
        ShadowBackFaceCullingState cullState = SettingsManager.SHADOW_BACK_FACE_CULLING.getValue();
        if (ShadowRenderingState.areShadowsCurrentlyBeingRendered() && cullState != ShadowBackFaceCullingState.DISABLED) {
            WorldRenderingPipeline pipeline = Iris.getPipelineManager().getPipelineNullable();
            if (pipeline instanceof IrisRenderingPipeline irisPipeline && ShadowRenderingState.areShadowsCurrentlyBeingRendered()) {
                GlProgram prog = renderPass.pipeline.program();
                ShaderMap map = irisPipeline.getShaderMap();
                if (prog == map.getShader(ShaderKey.SHADOW_SODIUM_TERRAIN_CUTOUT) && cullState != ShadowBackFaceCullingState.ENTITIES_ONLY) {
                    GlStateManager._enableCull();
                } else if (prog == map.getShader(ShaderKey.SHADOW_SODIUM_TERRAIN_SOLID) && cullState == ShadowBackFaceCullingState.ALL) {
                    GlStateManager._enableCull();
                } else if (prog == map.getShader(ShaderKey.SHADOW_ENTITIES_CUTOUT)) {
                    GlStateManager._enableCull();
                }
            }
        }
    }
}
