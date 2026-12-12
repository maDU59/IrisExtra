package fr.madu59.irisextra.client;

import fr.madu59.irisextra.Constants;
import fr.madu59.irisextra.client.config.configscreen.IrisExtraConfigScreen;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

import static net.minecraft.commands.Commands.literal;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class IrisExtraClientNeoforge {
    public IrisExtraClientNeoforge(ModContainer container, IEventBus bus) {
        IrisExtraClient.init();

        container.registerExtensionPoint(IConfigScreenFactory.class, (client, parent) -> {
            return new IrisExtraConfigScreen(parent);
        });
    }


    @SubscribeEvent
    public static void onRegisterClientCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(
            literal("irisExtraConfig")
                .executes(context -> {
                    Minecraft.getInstance().execute(() -> Minecraft.getInstance().gui.setScreen(new IrisExtraConfigScreen(null)));
                    return 1;
                })
        );
    }
}
