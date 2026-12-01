package fr.madu59.irisextra.api.client.defines;

import fr.madu59.irisextra.client.defines.CustomDefineRegistry;

public class CustomDefineRegistryAPI {
    /**
     * Registers a custom define to be used in shaders.
     * @param name the name of the define
     * @param value the value of the define
     * @since 1.0.0
     */
    public static void registerDefine(String name, String value) {
        CustomDefineRegistry.registerDefine(name, value);
    }

    /**
     * Registers a custom define to be used in shaders.
     * @param name the name of the define
     * @since 1.0.0
     */
    public static void registerDefine(String name) {
        CustomDefineRegistry.registerDefine(name);
    }
}
