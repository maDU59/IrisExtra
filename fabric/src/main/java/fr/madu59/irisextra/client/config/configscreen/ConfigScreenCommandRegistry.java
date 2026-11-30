package fr.madu59.irisextra.client.config.configscreen;

import fr.madu59.irisextra.config.configscreen.IrisExtraConfigScreen;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.Minecraft;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class ConfigScreenCommandRegistry {
    public static void registerCommand() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(
                literal("irisExtraConfig")
                    .executes(context -> {
                        Minecraft.getInstance().execute(() -> Minecraft.getInstance().gui.setScreen(new IrisExtraConfigScreen(null)));
                        return 1;
                    })
            );
        });
    }
}
