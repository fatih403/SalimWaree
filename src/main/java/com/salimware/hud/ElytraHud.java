
package com.salimware.hud;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;

public final class ElytraHud {

    private ElytraHud() {
    }

    public static void register() {
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null) {
                return;
            }

            if (client.player.isGliding()) {
                drawContext.drawTextWithShadow(
                        client.textRenderer,
                        "SalimWare | Elytra: ACTIVE",
                        8,
                        8,
                        0xFFB56CFF
                );
            }
        });
    }
}
