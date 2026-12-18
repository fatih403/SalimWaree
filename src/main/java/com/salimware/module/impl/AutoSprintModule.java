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
    if (!isEnabled() || client.player == null) return;

    if (omniDirection.isEnabled()) {
        client.player.setSprinting(
                client.player.input.hasForwardMovement()
                || client.player.input.hasBackwardMovement()
                || client.player.input.hasLeftMovement()
                || client.player.input.hasRightMovement()
        );
    } else {
        client.player.setSprinting(
                client.player.input.hasForwardMovement()
        );
    }
}

}
