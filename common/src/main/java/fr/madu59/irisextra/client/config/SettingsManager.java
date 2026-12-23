package fr.madu59.irisextra.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import fr.madu59.irisextra.Constants;
import fr.madu59.irisextra.client.culling.ShadowBackFaceCullingState;
import fr.madu59.irisextra.platform.Services;
import net.minecraft.client.Minecraft;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.*;
import java.util.*;

public class SettingsManager {

    public static Map<String, Option<?>> ALL_OPTIONS = new HashMap<>();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = Services.PLATFORM.getConfigDir().resolve(Constants.MOD_ID + ".json");
    private static Map<String, String> loadedSettings = loadSettings();

    private static final Runnable EMPTY_ACTION = () -> {};
    private static final Runnable RELOAD_CHUNKS_ACTION = () -> {
        Minecraft.getInstance().levelRenderer.allChanged();
    };

    public static Option<ShadowBackFaceCullingState> SHADOW_BACK_FACE_CULLING = loadOptionWithDefaults("shadow_back_face_culling",
            "irisextra.config.value.shadow_back_face_culling",
            ShadowBackFaceCullingState.CUTOUT_TERRAIN_ONLY,
            EMPTY_ACTION
    );

    public static Option<Boolean> CUSTOM_DEFINES_AND_UNIFORMS = loadOptionWithDefaults("custom_defines_and_uniforms",
            "irisextra.config.value.custom_defines_and_uniforms",
            true,
            EMPTY_ACTION
    );

    public static Option<Integer> SHADOW_CACHING_FRAMES = loadOptionWithDefaults("shadow_caching_frames",
            "irisextra.config.value.shadow_caching_frames",
            0,
            EMPTY_ACTION
    );

    public static Option<Boolean> SHADOW_MAPPING_OPTIMIZATION = loadOptionWithDefaults("shadow_mapping_optimization",
            "irisextra.config.value.shadow_mapping_optimization",
            true,
            EMPTY_ACTION
    );

    public static void saveSettings() {
        Map<String, String> map = toMap(ALL_OPTIONS.values());
        Set<Runnable> actions = new HashSet<Runnable>();

        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH)) {
                GSON.toJson(map, writer);
            }
            Set<String> allEntries = new HashSet<>();

            allEntries.addAll(map.keySet());
            allEntries.addAll(loadedSettings.keySet());
            for(String key : allEntries){
                if(!Objects.equals(map.get(key), loadedSettings.get(key))){
                    if(SettingsManager.ALL_OPTIONS.containsKey(key)){
                        Runnable action = SettingsManager.ALL_OPTIONS.get(key).getRunnable();
                        if(actions.add(action)) action.run();
                    }
                }
            }
            if(map != null) loadedSettings = map;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Map<String, String> toMap(Collection<Option<?>> options) {
        Map<String, String> map = new LinkedHashMap<>();
        for (Option<?> option : options) {
            if (option.getValue() != option.getDefaultValue()) map.put(option.getId(), option.getValue().toString());
        }
        return map;
    }

    private static Map<String, String> loadSettings() {
        try (Reader reader = Files.newBufferedReader(CONFIG_PATH)) {
            Type type = new TypeToken<Map<String, String>>() {}.getType();
            Map<String, String> map = GSON.fromJson(reader, type);
            return map;
        } catch (Exception e) {
            Constants.LOG.info("Config file not found or invalid, using default");
            return new HashMap<>();
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> T getOptionValue(String key, T defaultValue) {
        try{
            if (loadedSettings == null || !loadedSettings.containsKey(key)) return null;
            else if (defaultValue instanceof Enum<?> e){
                return (T) Enum.valueOf(e.getDeclaringClass(), loadedSettings.get(key));
            }
            else if (defaultValue instanceof Float){
                return (T) Float.valueOf(loadedSettings.get(key));
            }
            else if (defaultValue instanceof Double){
                return (T) Double.valueOf(loadedSettings.get(key));
            }
            else if (defaultValue instanceof Integer){
                return (T) Integer.valueOf(loadedSettings.get(key));
            }
            else if (defaultValue instanceof Boolean){
                return (T) (Boolean) Boolean.parseBoolean(loadedSettings.get(key));
            }
            else return null;
        } catch (Exception e){
            Constants.LOG.error("Failed to load option value for key: " + key, e);
            return null;
        }
    }

    private static <T> Option<T> loadOptionWithDefaults(String id, String name, T defaultValue, Runnable action) {
        T optionValue= getOptionValue(id, defaultValue);
        if (optionValue == null) optionValue = defaultValue;
        Option<T> option = new Option<T>(
                id,
                name,
                name + "_desc",
                optionValue,
                defaultValue,
                action
        );
        return option;
    }
}