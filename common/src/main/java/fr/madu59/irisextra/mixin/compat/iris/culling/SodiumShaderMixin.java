package fr.madu59.irisextra.mixin.compat.iris.culling;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.opengl.GlStateManager;
import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.culling.ShadowBackFaceCullingState;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.DefaultTerrainRenderPasses;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.TerrainRenderPass;
import net.irisshaders.iris.pipeline.programs.SodiumShader;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = SodiumShader.class, remap = false)
public class SodiumShaderMixin {
    @WrapOperation(method = "setupState",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/opengl/GlStateManager;_disableCull()V"))
    private void irisextra$cull(Operation<Void> original, @Local(argsOnly = true) TerrainRenderPass pass) {
        var mode = SettingsManager.SHADOW_BACK_FACE_CULLING.getValue();
        boolean cull = mode != ShadowBackFaceCullingState.DISABLED && (pass == DefaultTerrainRenderPasses.CUTOUT || (mode == ShadowBackFaceCullingState.TERRAIN && pass == DefaultTerrainRenderPasses.SOLID));
        if (cull) GlStateManager._enableCull(); else original.call();
    }
}
