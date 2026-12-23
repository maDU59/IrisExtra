package fr.madu59.irisextra.mixin.compat.iris.shadowmappingoptimization;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.world.item.ItemStack;

import fr.madu59.irisextra.client.config.SettingsManager;

import net.irisshaders.iris.api.v0.IrisApi;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Inject(method = "hasFoil", at = @At("HEAD"), cancellable = true)
    private void fastershadowmapper$cancelGlintRendering(CallbackInfoReturnable<Boolean> cir){
        if(SettingsManager.SHADOW_MAPPING_OPTIMIZATION.getValue() && IrisApi.getInstance().isRenderingShadowPass()) cir.setReturnValue(false);
    }
}