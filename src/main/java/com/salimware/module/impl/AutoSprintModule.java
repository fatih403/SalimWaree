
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

        boolean movingForward = client.player.input.pressingForward;
        boolean movingBackward = client.player.input.pressingBack;
        boolean movingLeft = client.player.input.pressingLeft;
        boolean movingRight = client.player.input.pressingRight;

        boolean shouldSprint = omniDirection.isEnabled()
                ? movingForward || movingBackward || movingLeft || movingRight
                : movingForward;

        client.player.setSprinting(shouldSprint);
    }
}
