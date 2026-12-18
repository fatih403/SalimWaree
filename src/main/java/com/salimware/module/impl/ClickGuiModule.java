package com.salimware.module.impl;

import com.salimware.gui.ClickGuiScreen;
import com.salimware.module.Category;
import com.salimware.module.Module;
import com.salimware.setting.ColorSetting;
import com.salimware.setting.SliderSetting;
import net.minecraft.client.MinecraftClient;

public class ClickGuiModule extends Module {
    private final SliderSetting guiScale = addSetting(new SliderSetting("GUI Scale", "Customizable Click GUI scale", 1.0, 0.7, 1.5, 0.05));
    private final ColorSetting primaryPurple = addSetting(new ColorSetting("Primary Purple", "Main Astolfo violet accent", 0xFF9D4EDD));
    private final ColorSetting panelBg = addSetting(new ColorSetting("Panel Background", "Dark obsidian panel fill", 0xE6110D18));

    public ClickGuiModule() {
        super("click_gui", "Click GUI", "Astolfo-inspired dark purple modular interface", Category.CLIENT);
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && !(client.currentScreen instanceof ClickGuiScreen)) {
            client.setScreen(new ClickGuiScreen());
        }
        setEnabled(false, false);
    }

    public double getGuiScale() {
        return guiScale.getValue();
    }

    public int getPrimaryPurple() {
        return primaryPurple.getValue();
    }

    public int getPanelBg() {
        return panelBg.getValue();
    }
}
