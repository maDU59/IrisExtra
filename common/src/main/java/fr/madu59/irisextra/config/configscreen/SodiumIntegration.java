package fr.madu59.irisextra.config.configscreen;

import fr.madu59.irisextra.Constants;
import fr.madu59.irisextra.config.Option;
import fr.madu59.irisextra.config.SettingsManager;
import fr.madu59.irisextra.culling.ShadowBackFaceCullingState;
import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.structure.*;
import net.caffeinemc.mods.sodium.api.util.ColorARGB;
import net.caffeinemc.mods.sodium.client.gui.options.control.ControlValueFormatterImpls;
import net.minecraft.network.chat.Component;
import net.caffeinemc.mods.sodium.api.config.StorageEventHandler;
import net.minecraft.resources.Identifier;

public class SodiumIntegration implements ConfigEntryPoint {

    private final StorageEventHandler handler =  new StorageEventHandler() {
        public void afterSave(){
            SettingsManager.saveSettings();
        }
    };
    
    @Override
    public void registerConfigLate(ConfigBuilder builder) {
        builder.registerOwnModOptions()
        .setIcon(Identifier.parse("irisextra:icon-white.png"))
        .setColorTheme(builder.createColorTheme().setFullThemeRGB(
            ColorARGB.pack(191,146,255), ColorARGB.pack(214,185,255), ColorARGB.pack(137,104,184)
        ))
        .addPage(builder.createOptionPage()
            .setName(Component.translatable("irisextra.config.category.general"))

            .addOptionGroup(builder.createOptionGroup()
                .setName(Component.translatable("irisextra.config.category.general"))
                .addOption(createEnumOption(builder, SettingsManager.SHADOW_BACK_FACE_CULLING, ShadowBackFaceCullingState.class))
                .addOption(createBooleanOption(builder, SettingsManager.CUSTOM_DEFINES))
                .addOption(createIntegerOption(builder, SettingsManager.SHADOW_CACHING_FRAMES, 0, 8, 1))
            )
        );
    }

    public BooleanOptionBuilder createBooleanOption(ConfigBuilder builder, Option<Boolean> option){
        return builder.createBooleanOption(Identifier.parse("irisextra:"+option.getId()))
        .setName(Component.translatable(option.getName()))
        .setTooltip(Component.translatable(option.getDescription()))
        .setStorageHandler(this.handler)
        .setBinding(option::setValue, option::getValue)
        .setDefaultValue(option.getDefaultValue())
        .setApplyHook(configState -> option.getRunnable());
    }

    public BooleanOptionBuilder createBooleanOption(ConfigBuilder builder, Option<Boolean> option, Option<Boolean> dependency){
        Identifier dependencyId = Identifier.parse("irisextra:" + dependency.getId());
        return createBooleanOption(builder, option).setEnabledProvider((i) -> i.readBooleanOption(dependencyId), dependencyId);
    }

    public IntegerOptionBuilder createIntegerOption(ConfigBuilder builder, Option<Integer> option, Integer min, Integer max, Integer step){
        return builder.createIntegerOption(Identifier.parse("irisextra:"+option.getId()))
        .setName(Component.translatable(option.getName()))
        .setTooltip(Component.translatable(option.getDescription()))
        .setStorageHandler(this.handler)
        .setRange(min, max, step)
        .setBinding(option::setValue, option::getValue)
        .setValueFormatter(ControlValueFormatterImpls.number())
        .setDefaultValue(option.getDefaultValue())
        .setApplyHook(configState -> option.getRunnable());
    }

    public <T extends Enum<T>> EnumOptionBuilder<T> createEnumOption(ConfigBuilder builder, Option<T> option, Class<T> enumClass){
        return builder.createEnumOption(Identifier.parse("irisextra:"+option.getId()), enumClass)
                .setName(Component.translatable(option.getName()))
                .setTooltip(Component.translatable(option.getDescription()))
                .setStorageHandler(this.handler)
                .setBinding(option::setValue, option::getValue)
                .setDefaultValue(option.getDefaultValue())
                .setElementNameProvider(value -> Component.translatable(Constants.MOD_ID + ".config.value." + value.toString().toLowerCase()))
                .setApplyHook(configState -> option.getRunnable());
    }
}