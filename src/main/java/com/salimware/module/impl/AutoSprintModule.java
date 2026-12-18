
package com.salimware.module.impl;

import com.salimware.config.BooleanSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;

import net.minecraft.client.MinecraftClient;

public class AutoSprintModule extends Module {

    private final BooleanSetting omniDirection =
            new BooleanSetting("Omni Direction", false);

    public AutoSprintModule() {
        super("Auto Sprint", Category.MOVEMENT);
        addSetting(omniDirection);
    }

    public void tick(MinecraftClient client) {
        if (!isEnabled() || client.player == null) {
            return;
        }

        boolean forward = client.options.forwardKey.isPressed();
        boolean backward = client.options.backKey.isPressed();
        boolean left = client.options.leftKey.isPressed();
        boolean right = client.options.rightKey.isPressed();

        boolean shouldSprint;

        if (omniDirection.isEnabled()) {
            shouldSprint = forward || backward || left || right;
        } else {
            shouldSprint = forward;
        }

        client.player.setSprinting(shouldSprint);
    }
}
