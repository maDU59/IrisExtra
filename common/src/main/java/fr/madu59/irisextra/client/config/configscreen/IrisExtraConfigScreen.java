package fr.madu59.irisextra.client.config.configscreen;

import fr.madu59.irisextra.client.config.SettingsManager;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class IrisExtraConfigScreen extends Screen {
    
    private MyConfigListWidget list;
    private final Screen parent;

    public IrisExtraConfigScreen(Screen parent) {
        super(Component.literal("Iris Extra configuration screen"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();
        this.list = new MyConfigListWidget(this.minecraft, this.width, this.height - 80, 40, 26);

        list.category("irisextra.config.category.general").build();
        list.button(SettingsManager.SHADOW_BACK_FACE_CULLING).build();
        list.button(SettingsManager.CUSTOM_DEFINES_AND_UNIFORMS).build();
        list.slider(SettingsManager.SHADOW_CACHING_FRAMES).range(0,8).step(1).build();
        list.button(SettingsManager.SHADOW_MAPPING_OPTIMIZATION).build();

        Button doneButton = Button.builder(Component.translatable("irisextra.config.done"), b -> {
            this.minecraft.setScreen(this.parent);
            SettingsManager.saveSettings();
        }).bounds(this.width / 2 - 50, this.height - 30, 100, 20).build();

        this.addRenderableWidget(this.list);
        this.addRenderableWidget(doneButton);
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(this.parent);
        SettingsManager.saveSettings();
    }

    @Override
    public void render(GuiGraphics context, int mouseX, int mouseY, float delta) {
        this.list.render(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredString(this.font, this.title, this.width / 2, 15, 0xFFFFFF);
    }
}
