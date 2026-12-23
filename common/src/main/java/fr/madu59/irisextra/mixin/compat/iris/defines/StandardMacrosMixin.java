package fr.madu59.irisextra.mixin.compat.iris.defines;

import com.google.common.collect.ImmutableList;
import fr.madu59.irisextra.client.config.SettingsManager;
import fr.madu59.irisextra.client.defines.CustomDefineRegistry;
import net.irisshaders.iris.gl.shader.StandardMacros;
import net.irisshaders.iris.helpers.StringPair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Pseudo
@Mixin(value = StandardMacros.class, remap = false)
public abstract class StandardMacrosMixin {

    @Inject(method = "createStandardEnvironmentDefines", at = @At("RETURN"), cancellable = true)
    private static void irisextra$injectCustomDefines(CallbackInfoReturnable<ImmutableList<StringPair>> cir) {
        if(!SettingsManager.CUSTOM_DEFINES_AND_UNIFORMS.getValue()) return;
        ImmutableList<StringPair> originalDefines = cir.getReturnValue();

        List<StringPair> customDefines = new ArrayList<>(originalDefines);

        CustomDefineRegistry.getRegisteredDefines().forEach((key, value) -> {
            if (value == null || value.isEmpty()) {
                customDefines.add(new StringPair(key, ""));
            } else {
                customDefines.add(new StringPair(key, value));
            }
        });
        cir.setReturnValue(ImmutableList.copyOf(customDefines));
    }
}