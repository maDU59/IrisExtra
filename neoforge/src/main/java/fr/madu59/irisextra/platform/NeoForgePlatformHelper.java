package fr.madu59.irisextra.platform;

import fr.madu59.irisextra.client.defines.CustomDefineRegistry;
import fr.madu59.irisextra.platform.services.IPlatformHelper;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforgespi.language.IModInfo;

import java.nio.file.Path;

public class NeoForgePlatformHelper implements IPlatformHelper {

    @Override
    public String getPlatformName() {
        return "NeoForge";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return FMLLoader.getCurrent().getLoadingModList().getModFileById(modId) != null;
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return !FMLLoader.getCurrent().isProduction();
    }

    @Override
    public Path getConfigDir() {
        return FMLPaths.CONFIGDIR.get();
    }

    @Override
    public String getModVersion(String id) {
        return ModList.get().getModContainerById(id).orElseThrow().getModInfo().getVersion().toString();
    }

    @Override
    public Iterable<String> getModIds() {
        return ModList.get().getMods().stream()
                .map(IModInfo::getModId)
                .filter(id -> !CustomDefineRegistry.IGNORED_MODS.contains(id) && !id.startsWith("neoforge-"))
                .distinct()
                .toList();
    }
}