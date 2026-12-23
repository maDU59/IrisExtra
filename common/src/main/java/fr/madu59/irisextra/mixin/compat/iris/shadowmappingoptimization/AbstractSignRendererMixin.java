package fr.madu59.irisextra.mixin.compat.iris.shadowmappingoptimization;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;

import fr.madu59.irisextra.client.config.SettingsManager;

import net.irisshaders.iris.api.v0.IrisApi;

@Mixin(AbstractSignRenderer.class)
public abstract class AbstractSignRendererMixin {
    @Inject(method = "submitSignText", at = @At("HEAD"), cancellable = true)
    public void irisextra$cancelSignTextRendering(CallbackInfo ci){
        if(SettingsManager.SHADOW_MAPPING_OPTIMIZATION.getValue() && IrisApi.getInstance().isRenderingShadowPass()) ci.cancel();
    }
}