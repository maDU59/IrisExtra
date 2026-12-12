package fr.madu59.irisextra.mixin.compat.iris.culling;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.culling.ShadowBackFaceCullingState;
import net.irisshaders.iris.backend.PipelineState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = PipelineState.class, remap = false)
public abstract class PipelineStateMixin {
    @ModifyReturnValue(method = "cull", at = @At("RETURN"))
    private static boolean irisextra$shadowCull(boolean original, RenderPipeline pipeline, boolean shadow) {
        if (!shadow || pipeline == null || !pipeline.isCull()) return original;

        ShadowBackFaceCullingState mode = SettingsManager.SHADOW_BACK_FACE_CULLING.getValue();
        if (mode == ShadowBackFaceCullingState.DISABLED) return original;

        if (!pipeline.getLocation().getNamespace().contains("sodium")) return original;
        if (pipeline.getColorTargetStates().getFirst().blendFunction().isPresent()) return original;
        boolean cutout = pipeline.getShaderDefines().asSourceDirectives().contains("CUTOUT");
        return cutout || mode == ShadowBackFaceCullingState.TERRAIN;
    }
}
