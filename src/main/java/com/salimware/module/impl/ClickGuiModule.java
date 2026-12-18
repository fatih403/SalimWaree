
package com.salimware.module.impl;

import com.salimware.config.NumberSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;
import com.salimware.setting.ColorSetting;
import com.salimware.setting.SliderSetting;

public class ClickGuiModule extends Module {

    private final SliderSetting guiScale;
    private final ColorSetting primaryPurple;
    private final ColorSetting panelBg;

    public ClickGuiModule() {
        super("Click GUI", Category.RENDER);

        guiScale = new SliderSetting(
                "GUI Scale",
                "Customizable Click GUI scale",
                1.0,
                0.7,
                1.5,
                0.05
        );

        primaryPurple = new ColorSetting(
                "Primary Purple",
                "Main Astolfo violet accent",
                0xFF9D4EDD
        );

        panelBg = new ColorSetting(
                "Panel Background",
                "Dark obsidian panel fill",
                0xE6110D18
        );

        addSetting(guiScale);
        addSetting(primaryPurple);
        addSetting(panelBg);
    }

    public double getGuiScale() {
        return guiScale.getValue();
    }

    public int getPrimaryPurple() {
        return primaryPurple.getColor();
    }

    public int getPanelBackground() {
        return panelBg.getColor();
    }
}
