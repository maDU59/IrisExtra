package fr.madu59.irisextra.mixin.compat.iris.uniforms;

import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.uniforms.CustomUniformRegistry;
import net.irisshaders.iris.gl.uniform.UniformHolder;
import net.irisshaders.iris.shaderpack.IdMap;
import net.irisshaders.iris.shaderpack.properties.PackDirectives;
import net.irisshaders.iris.uniforms.CommonUniforms;
import net.irisshaders.iris.uniforms.FrameUpdateNotifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(value = CommonUniforms.class, remap = false)
public abstract class CommonUniformsMixin {
    @Inject(method = "addNonDynamicUniforms", at = @At("RETURN"))
    private static void irisextra$register(UniformHolder uniforms, IdMap idMap, PackDirectives directives, FrameUpdateNotifier updateNotifier, CallbackInfo ci) {
        if(SettingsManager.CUSTOM_DEFINES_AND_UNIFORMS.getValue()) CustomUniformRegistry.applyTo(uniforms);
    }
}