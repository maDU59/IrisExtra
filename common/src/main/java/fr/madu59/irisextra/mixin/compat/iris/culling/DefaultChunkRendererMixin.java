package fr.madu59.irisextra.mixin.compat.iris.culling;

import org.joml.Matrix4f;

import com.mojang.renderpearl.api.pipeline.RenderPipeline;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import net.caffeinemc.mods.sodium.client.SodiumClientMod;
import net.caffeinemc.mods.sodium.client.model.quad.properties.ModelQuadFacing;
import net.caffeinemc.mods.sodium.client.render.chunk.DefaultChunkRenderer;
import net.caffeinemc.mods.sodium.client.render.chunk.terrain.TerrainRenderPass;

import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.culling.ShadowBackFaceCullingState;
import fr.madu59.irisextra.client.culling.TerrainPipelines;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.irisshaders.iris.shadows.ShadowRenderer;
import net.irisshaders.iris.shadows.ShadowRenderingState;

@Pseudo
@Mixin(value = DefaultChunkRenderer.class, remap = false)
public abstract class DefaultChunkRendererMixin {
    @ModifyArg(
            method = "prepare",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/DefaultChunkRenderer;fillCommandBuffer(Lnet/caffeinemc/mods/sodium/client/gpu/device/batch/MultiDrawBatch;Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegion;Lnet/caffeinemc/mods/sodium/client/render/chunk/data/SectionRenderDataStorage;Lnet/caffeinemc/mods/sodium/client/render/chunk/lists/ChunkRenderList;Lnet/caffeinemc/mods/sodium/client/render/viewport/CameraTransform;Lnet/caffeinemc/mods/sodium/client/render/chunk/terrain/TerrainRenderPass;ZZ)V"
            ),
            index = 6
    )
    private boolean irisextra$modifyBlockFaceCulling(boolean original, @Local TerrainRenderPass pass) {
        if(ShadowRenderingState.areShadowsCurrentlyBeingRendered()){
            if(!SodiumClientMod.options().performance.useBlockFaceCulling) return original;

            ShadowBackFaceCullingState mode = SettingsManager.SHADOW_BACK_FACE_CULLING.getValue();
            if (mode == ShadowBackFaceCullingState.DISABLED) return original;

            RenderPipeline pipeline = pass.getPipeline();
            return (mode == ShadowBackFaceCullingState.TERRAIN && TerrainPipelines.isSolidOrCutout(pipeline)) || TerrainPipelines.isCutout(pipeline);
        }
        return original;
    }

    @WrapOperation(
            method = "fillCommandBuffer",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/DefaultChunkRenderer;getVisibleFaces(IIIIII)I"
            )
    )
    private static int irisextra$modifyVisibleFaces(int camX, int camY, int camZ, int chunkX, int chunkY, int chunkZ, Operation<Integer> original) {
        if (ShadowRenderingState.areShadowsCurrentlyBeingRendered()) {
            return irisextra$getDirectionalVisibleFaces();
        }
        return original.call(camX, camY, camZ, chunkX, chunkY, chunkZ);
    }

    @Unique
    private static int irisextra$getDirectionalVisibleFaces() {
        Matrix4f shadowModelView = ShadowRenderer.MODELVIEW;
        float lx = shadowModelView.m02();
        float ly = shadowModelView.m12();
        float lz = shadowModelView.m22();

        final float eps = 0.0001f;

        int planes = 1 << ModelQuadFacing.UNASSIGNED.ordinal();

        if (lx > -eps) planes |= 1 << ModelQuadFacing.POS_X.ordinal();
        if (lx <  eps) planes |= 1 << ModelQuadFacing.NEG_X.ordinal();

        if (ly > -eps) planes |= 1 << ModelQuadFacing.POS_Y.ordinal();
        if (ly <  eps) planes |= 1 << ModelQuadFacing.NEG_Y.ordinal();

        if (lz > -eps) planes |= 1 << ModelQuadFacing.POS_Z.ordinal();
        if (lz <  eps) planes |= 1 << ModelQuadFacing.NEG_Z.ordinal();

        return planes;
    }
}
