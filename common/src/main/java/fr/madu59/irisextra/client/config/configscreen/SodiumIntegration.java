//package fr.madu59.irisextra.client.config.configscreen;
//
//import fr.madu59.irisextra.Constants;
//import fr.madu59.irisextra.client.config.Option;
//import fr.madu59.irisextra.client.config.SettingsManager;
//import fr.madu59.irisextra.client.culling.ShadowBackFaceCullingState;
//import net.caffeinemc.mods.sodium.api.config.structure.*;
//import net.minecraft.network.chat.Component;
//import net.caffeinemc.mods.sodium.api.config.StorageEventHandler;
//import net.caffeinemc.mods.sodium.client.gui.options.control.ControlValueFormatterImpls;
//import net.minecraft.resources.ResourceLocation;
//
//public class SodiumIntegration {
//
//    private static final StorageEventHandler handler =  new StorageEventHandler() {
//        public void afterSave(){
//            SettingsManager.saveSettings();
//        }
//    };
//
//    public static void registerConfigLate(ConfigBuilder builder) {
//        builder.registerOwnModOptions()
//        .setIcon(ResourceLocation.parse("irisextra:icon-white.png"))
//        .addPage(builder.createOptionPage()
//            .setName(Component.translatable("irisextra.config.category.general"))
//
//            .addOptionGroup(builder.createOptionGroup()
//                .setName(Component.translatable("irisextra.config.category.general"))
//                .addOption(createEnumOption(builder, SettingsManager.SHADOW_BACK_FACE_CULLING, ShadowBackFaceCullingState.class))
//                .addOption(createBooleanOption(builder, SettingsManager.CUSTOM_DEFINES_AND_UNIFORMS))
//                .addOption(createIntegerOption(builder, SettingsManager.SHADOW_CACHING_FRAMES, 0, 8, 1))
//                .addOption(createBooleanOption(builder, SettingsManager.SHADOW_MAPPING_OPTIMIZATION))
//            )
//        );
//    }
//
//    public static BooleanOptionBuilder createBooleanOption(ConfigBuilder builder, Option<Boolean> option){
//        return builder.createBooleanOption(ResourceLocation.parse("irisextra:"+option.getId()))
//        .setName(Component.translatable(option.getName()))
//        .setTooltip(Component.translatable(option.getDescription()))
//        .setStorageHandler(handler)
//        .setBinding(option::setValue, option::getValue)
//        .setDefaultValue(option.getDefaultValue())
//        .setApplyHook(configState -> option.getRunnable());
//    }
//
//    public static BooleanOptionBuilder createBooleanOption(ConfigBuilder builder, Option<Boolean> option, Option<Boolean> dependency){
//        ResourceLocation dependencyId = ResourceLocation.parse("irisextra:" + dependency.getId());
//        return createBooleanOption(builder, option).setEnabledProvider((i) -> i.readBooleanOption(dependencyId), dependencyId);
//    }
//
//    public static IntegerOptionBuilder createIntegerOption(ConfigBuilder builder, Option<Integer> option, Integer min, Integer max, Integer step){
//        return builder.createIntegerOption(ResourceLocation.parse("irisextra:"+option.getId()))
//        .setName(Component.translatable(option.getName()))
//        .setTooltip(Component.translatable(option.getDescription()))
//        .setStorageHandler(handler)
//        .setRange(min, max, step)
//        .setBinding(option::setValue, option::getValue)
//        .setValueFormatter(ControlValueFormatterImpls.number())
//        .setDefaultValue(option.getDefaultValue())
//        .setApplyHook(configState -> option.getRunnable());
//    }
//
//    public static <T extends Enum<T>> EnumOptionBuilder<T> createEnumOption(ConfigBuilder builder, Option<T> option, Class<T> enumClass){
//        return builder.createEnumOption(ResourceLocation.parse("irisextra:"+option.getId()), enumClass)
//                .setName(Component.translatable(option.getName()))
//                .setTooltip(Component.translatable(option.getDescription()))
//                .setStorageHandler(handler)
//                .setBinding(option::setValue, option::getValue)
//                .setDefaultValue(option.getDefaultValue())
//                .setElementNameProvider(value -> Component.translatable(Constants.MOD_ID + ".config.value." + value.toString().toLowerCase()))
//                .setApplyHook(configState -> option.getRunnable());
//    }
//}