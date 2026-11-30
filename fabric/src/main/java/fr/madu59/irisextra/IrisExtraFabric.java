package fr.madu59.irisextra;

import fr.madu59.irisextra.config.configscreen.ConfigScreenCommandRegistry;
import net.fabricmc.api.ModInitializer;

public class IrisExtraFabric implements ModInitializer {

    @Override
    public void onInitialize() {

        // This method is invoked by the Fabric mod loader when it is ready
        // to load your mod. You can access Fabric and Common code in this
        // project.

        // Use Fabric to bootstrap the Common mod.
        CommonClass.init();
        ConfigScreenCommandRegistry.registerCommand();
    }
}
