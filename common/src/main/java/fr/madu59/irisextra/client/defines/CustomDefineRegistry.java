package fr.madu59.irisextra.client.defines;

import fr.madu59.irisextra.platform.Services;
import fr.madu59.irisextra.client.util.FormattingUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class CustomDefineRegistry {
    public static final Set<String> IGNORED_MODS = Set.of("java", "fabricloader");
    private static final Map<String, String> defines = new HashMap<>();

    public static Map<String, String> getRegisteredDefines() {
        return defines;
    }

    public static void registerDefine(String key, String value) {
        defines.put(key, value);
    }

    public static void registerDefine(String key) {
        defines.put(key, "");
    }

    public static void init() {
        for(String id: Services.PLATFORM.getModIds()){
            String formattedId = id.toUpperCase();
            registerDefine("MOD_IS_" + formattedId + "_LOADED");

            registerDefine("MOD_" + formattedId + "_VERSION", FormattingUtil.formatVersionNumber(Services.PLATFORM.getModVersion(id)));
        }
    }
}
