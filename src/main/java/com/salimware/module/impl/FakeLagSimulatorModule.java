package com.salimware.module.impl;

import com.salimware.config.BooleanSetting;
import com.salimware.config.NumberSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;

public class FakeLagSimulatorModule extends Module {

    private final NumberSetting delay =
            new NumberSetting("Simulated Delay", 150, 0, 1000, 25);

    private final BooleanSetting showStatus =
            new BooleanSetting("Show Status", true);

    public FakeLagSimulatorModule() {
        super("Fake Lag Simulator", Category.MISC);
        addSetting(delay);
        addSetting(showStatus);
    }

    public int getSimulatedDelay() {
        return delay.getValue().intValue();
    }

    public boolean shouldShowStatus() {
        return showStatus.isEnabled();
    }
}
