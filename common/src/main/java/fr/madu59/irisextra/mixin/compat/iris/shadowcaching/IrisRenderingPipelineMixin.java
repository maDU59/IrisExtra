package fr.madu59.irisextra.mixin.compat.iris.shadowcaching;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import fr.madu59.irisextra.client.shadowcaching.ShadowCacheAccess;
import net.irisshaders.iris.pipeline.IrisRenderingPipeline;
import net.irisshaders.iris.shadows.ShadowRenderTargets;
import net.irisshaders.iris.shadows.ShadowRenderer;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(value = IrisRenderingPipeline.class, remap = false)
public abstract class IrisRenderingPipelineMixin {
    @Final
    @Shadow
    private ShadowRenderer shadowRenderer;

    @ModifyExpressionValue(method = "beginLevelRendering", at = @At(value = "FIELD", opcode = Opcodes.GETFIELD, ordinal = 0, target = "Lnet/irisshaders/iris/pipeline/IrisRenderingPipeline;shadowRenderTargets:Lnet/irisshaders/iris/shadows/ShadowRenderTargets;"))
    private ShadowRenderTargets irisextra$gateShadowClears(ShadowRenderTargets original) {
        if (this.shadowRenderer != null && !((ShadowCacheAccess) this.shadowRenderer).irisextra$shouldUpdate()) {
            return null;
        }
        return original;
    }
}