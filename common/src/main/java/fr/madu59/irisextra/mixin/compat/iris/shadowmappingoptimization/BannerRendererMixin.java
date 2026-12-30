package fr.madu59.irisextra.mixin.compat.iris.shadowmappingoptimization;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.MaterialSet;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fr.madu59.irisextra.client.config.SettingsManager;

import net.irisshaders.iris.api.v0.IrisApi;
import org.jetbrains.annotations.Nullable;

@Mixin(BannerRenderer.class)
public abstract class BannerRendererMixin {

    @Shadow
    private static <S> void submitPatternLayer(MaterialSet materialSet, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, int j, Model<S> model, S object, Material material, DyeColor dyeColor, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay) {
        throw new AssertionError();
    }

    @Inject(method = "submitPatterns", at = @At("HEAD"), cancellable = true)
    private static <S> void irisextra$cancelSubmitPatterns(MaterialSet materialSet, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int i, int j, Model<S> model, S object, Material material, boolean bl, DyeColor dyeColor, BannerPatternLayers bannerPatternLayers, boolean bl2, ModelFeatureRenderer.@Nullable CrumblingOverlay crumblingOverlay, int k, CallbackInfo ci) {
        if(SettingsManager.SHADOW_MAPPING_OPTIMIZATION.getValue() && IrisApi.getInstance().isRenderingShadowPass()) {
            submitPatternLayer(materialSet, poseStack, submitNodeCollector, i, j, model, object, material, dyeColor, crumblingOverlay);
            ci.cancel();
        }
    }
}