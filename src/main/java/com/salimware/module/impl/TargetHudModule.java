package com.salimware.module.impl;

import com.salimware.config.BooleanSetting;
import com.salimware.config.NumberSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;

public class TargetHudModule extends Module {

private final BooleanSetting showHealth =
        new BooleanSetting("Show Health", true);

private final BooleanSetting showDistance =
        new BooleanSetting("Show Distance", true);

private final NumberSetting scale =
        new NumberSetting("Scale", 1.0, 0.5, 2.0, 0.1);

public TargetHudModule() {
    super("Target HUD", Category.RENDER);
    addSetting(showHealth);
    addSetting(showDistance);
    addSetting(scale);
}

public boolean shouldShowHealth() {
    return showHealth.isEnabled();
}

public boolean shouldShowDistance() {
    return showDistance.isEnabled();
}

public double getScale() {
    return scale.getValue();
}

}
