
package com.salimware.setting;

import com.salimware.config.NumberSetting;

public class SliderSetting extends NumberSetting {

    private final String description;

    public SliderSetting(
            String name,
            String description,
            double defaultValue,
            double min,
            double max,
            double step
    ) {
        super(name, defaultValue, min, max, step);
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
