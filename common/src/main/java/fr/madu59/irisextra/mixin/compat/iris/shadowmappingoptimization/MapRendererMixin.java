package fr.madu59.irisextra.mixin.compat.iris.shadowmappingoptimization;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.renderer.MapRenderer;

import fr.madu59.irisextra.client.config.SettingsManager;

import net.irisshaders.iris.api.v0.IrisApi;

@Mixin(MapRenderer.class)
public abstract class MapRendererMixin {
    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    public <S> void irisextra$cancelMapRendering(CallbackInfo ci) {
        if(SettingsManager.SHADOW_MAPPING_OPTIMIZATION.getValue() && IrisApi.getInstance().isRenderingShadowPass()) {
            ci.cancel();
        }
    }
}