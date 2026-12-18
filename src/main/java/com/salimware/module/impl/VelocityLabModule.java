
package com.salimware.module.impl;

import com.salimware.config.BooleanSetting;
import com.salimweare.config.NumberSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;

public class VelocityLabModule extends Module {

    private final BooleanSetting showStatus =
            new BooleanSetting("Show Status", true);

    private final NumberSetting testScale =
            new NumberSetting("Test Scale", 1.0, 0.0, 2.0, 0.1);

    public VelocityLabModule() {
        super("Velocity Lab", Category.PLAYER);
        addSetting(showStatus);
        addSetting(testScale);
    }

    public boolean shouldShowStatus() {
        return showStatus.isEnabled();
    }

    public double getTestScale() {
        return testScale.getValue();
    }
}
