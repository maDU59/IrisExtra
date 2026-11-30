package fr.madu59.irisextra.config.configscreen;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class ModMenuIntegration implements ModMenuApi {
        @Override
        public ConfigScreenFactory<IrisExtraConfigScreen> getModConfigScreenFactory() {
                return IrisExtraConfigScreen::new;
        }
}