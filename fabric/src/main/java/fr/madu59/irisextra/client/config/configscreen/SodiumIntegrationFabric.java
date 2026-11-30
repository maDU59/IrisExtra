package fr.madu59.irisextra.client.config.configscreen;

import fr.madu59.irisextra.config.configscreen.SodiumIntegration;
import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.structure.ConfigBuilder;

public class SodiumIntegrationFabric implements ConfigEntryPoint {

    @Override
    public void registerConfigLate(ConfigBuilder builder) {
        SodiumIntegration.registerConfigLate(builder);
    }
}
