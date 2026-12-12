package fr.madu59.irisextra.client;

import fr.madu59.irisextra.client.config.configscreen.ConfigScreenCommandRegistry;
import net.fabricmc.api.ClientModInitializer;

public class IrisExtraClientFabric implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        IrisExtraClient.init();
        ConfigScreenCommandRegistry.registerCommand();
    }
}
