package fr.madu59.irisextra.mixin.compat.iris.culling;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.culling.ShadowBackFaceCullingState;
import net.irisshaders.iris.shadows.ShadowRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = ShadowRenderer.class, remap = false)
public class ShadowRendererMixin {
//    @WrapOperation(
//            method = "renderShadowPass",
//            at = @At(
//                    value = "INVOKE",
//                    target = "Lcom/mojang/renderpearl/backend/opengl/GlStateManager;_disableCull()V"
//            )
//    )
//    public void irisextra$disableCull(Operation<Void> original) {
//        if(SettingsManager.SHADOW_BACK_FACE_CULLING.getValue() == ShadowBackFaceCullingState.DISABLED) original.call();
//    }
}
