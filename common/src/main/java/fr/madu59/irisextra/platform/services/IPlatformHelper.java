package fr.madu59.irisextra.platform.services;

import java.nio.file.Path;

public interface IPlatformHelper {

    /**
     * Gets the name of the current platform
     *
     * @return The name of the current platform.
     */
    String getPlatformName();

    /**
     * Checks if a mod with the given id is loaded.
     *
     * @param modId The mod to check if it is loaded.
     * @return True if the mod is loaded, false otherwise.
     */
    boolean isModLoaded(String modId);

    /**
     * Check if the game is currently in a development environment.
     *
     * @return True if in a development environment, false otherwise.
     */
    boolean isDevelopmentEnvironment();

    /**
     * Gets the name of the environment type as a string.
     *
     * @return The name of the environment type.
     */
    default String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }

    /**
     * Gets the path of the config directory
     *
     * @return The path of the config directory
     */
    Path getConfigDir();

    /**
     * Gets the version of a mod.
     *
     * @param id The ID of the mod.
     * @return The version of the mod.
     */
    String getModVersion(String id);

    /**
     * Gets the IDs of all loaded mods.
     *
     * @return An iterable of all loaded mod IDs.
     */
    Iterable<String> getModIds();
}