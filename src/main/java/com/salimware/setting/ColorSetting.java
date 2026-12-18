
package com.salimware.setting;

import com.salimware.config.Setting;

public class ColorSetting extends Setting<Integer> {

    private final String description;

    public ColorSetting(String name, String description, int defaultColor) {
        super(name, defaultColor);
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public int getColor() {
        return getValue();
    }

    public void setColor(int color) {
        setValue(color);
    }
}
