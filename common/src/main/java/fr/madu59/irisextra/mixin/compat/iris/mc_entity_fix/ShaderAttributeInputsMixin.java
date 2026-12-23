package fr.madu59.irisextra.mixin.compat.iris.mc_entity_fix;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import fr.madu59.irisextra.client.mc_entity_fix.ShaderAttributeInputsExt;
import net.irisshaders.iris.gl.state.ShaderAttributeInputs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = ShaderAttributeInputs.class, remap = false)
public abstract class ShaderAttributeInputsMixin implements ShaderAttributeInputsExt {
    @Unique
    private int irisextra$entityComponents = 0;

    @Inject(method = "<init>", at = @At("TAIL"))
    public void irisextra$init(VertexFormat format, boolean isFullbright, boolean isLines, boolean glint, boolean text, boolean ie, CallbackInfo ci) {
        List<String> names = format.getElementAttributeNames();
        List<VertexFormatElement> elements = format.getElements();
        for (int index = 0; index < names.size(); index++) {
            VertexFormatElement element = elements.get(index);
            String name = names.get(index);

            if (element.type() == VertexFormatElement.Type.FLOAT) {
                continue;
            }

            if ("mc_Entity".equals(name)) {
                irisextra$entityComponents = element.count();
            }
        }
    }

    @Inject(method = "hashCode", at = @At("RETURN"), cancellable = true)
    private void irisextra$hashCode(CallbackInfoReturnable<Integer> cir, @Local(ordinal = 0) int prime) {
        cir.setReturnValue(prime * cir.getReturnValue() + irisextra$entityComponents);
    }

    @Inject(method = "equals", at = @At("RETURN"), cancellable = true)
    private void irisextra$equals(Object obj, CallbackInfoReturnable<Boolean> cir){
        if(!cir.getReturnValue() || obj == this) return;
        cir.setReturnValue(irisextra$entityComponents == ((ShaderAttributeInputsExt)obj).irisextra$getEntityComponents());
    }

    @Override
    public int irisextra$getEntityComponents() {
        return irisextra$entityComponents;
    }
}
