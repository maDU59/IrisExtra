package fr.madu59.irisextra.platform;

import fr.madu59.irisextra.client.defines.CustomDefineRegistry;
import fr.madu59.irisextra.platform.services.IPlatformHelper;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

public class FabricPlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {

        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {

        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public Path getConfigDir() {
        return FabricLoader.getInstance().getConfigDir();
    }

    @Override
    public String getModVersion(String modId) {
        return FabricLoader.getInstance().getModContainer(modId).map(container -> container.getMetadata().getVersion().getFriendlyString()).orElse("0.0.0");
    }

    @Override
    public Iterable<String> getModIds() {
        return FabricLoader.getInstance().getAllMods().stream()
            .map(container -> container.getMetadata().getId())
            .filter(id -> !CustomDefineRegistry.IGNORED_MODS.contains(id) && !id.startsWith("fabric-"))
            .distinct()
            .toList();
    }
}
