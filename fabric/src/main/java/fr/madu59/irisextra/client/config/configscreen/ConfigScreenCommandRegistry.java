package fr.madu59.irisextra.client.config.configscreen;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommandManager.literal;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.client.Minecraft;

public class ConfigScreenCommandRegistry {
    public static void registerCommand() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) -> {
            dispatcher.register(
                literal("irisExtraConfig")
                    .executes(context -> {
                        Minecraft.getInstance().schedule(() -> Minecraft.getInstance().setScreen(new IrisExtraConfigScreen(null)));
                        return 1;
                    })
            );
        });
    }
}
