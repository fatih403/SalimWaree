package com.salimware.module.impl;

import com.salimware.config.BooleanSetting;
import com.salimware.config.NumberSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;
import net.minecraft.client.MinecraftClient;

public class ElytraHelperModule extends Module {

private final NumberSetting horizontalSpeed =
        new NumberSetting("Horizontal Speed", 1.0, 0.1, 2.0, 0.1);

private final BooleanSetting showStatus =
        new BooleanSetting("Show Status", true);

public ElytraHelperModule() {
    super("Elytra Helper", Category.MOVEMENT);
    addSetting(horizontalSpeed);
    addSetting(showStatus);
}

public double getHorizontalSpeed() {
    return horizontalSpeed.getValue();
}

public boolean shouldShowStatus() {
    return showStatus.isEnabled();
}

public boolean isFlying(MinecraftClient client) {
    return client.player != null
            && client.player.isGliding();
}

}
