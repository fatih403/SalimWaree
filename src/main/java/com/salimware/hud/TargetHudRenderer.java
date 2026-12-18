
package com.salimware.hud;

import com.salimware.module.Module;
import com.salimware.module.impl.TargetHudModule;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.EntityHitResult;

public final class TargetHudRenderer {

    private TargetHudRenderer() {
    }

    public static void register() {
        HudRenderCallback.EVENT.register((context, tickCounter) -> {
            MinecraftClient client = MinecraftClient.getInstance();

            if (client.player == null || client.world == null) {
                return;
            }

            Module module = com.salimware.SalimWareClient
                    .moduleRegistry.getModuleManager()
                    .getModule("Target HUD")
                    .orElse(null);

            if (!(module instanceof TargetHudModule hud) || !hud.isEnabled()) {
                return;
            }

            if (!(client.crosshairTarget instanceof EntityHitResult hit)) {
                return;
            }

            Entity target = hit.getEntity();

            if (!(target instanceof LivingEntity living)) {
                return;
            }

            int x = 10;
            int y = 35;

            context.drawTextWithShadow(
                    client.textRenderer,
                    "Target: " + living.getName().getString(),
                    x,
                    y,
                    0xFFB56CFF
            );

            if (hud.shouldShowHealth()) {
                String health = "Health: " + String.format(
                        "%.1f",
                        living.getHealth()
                );

                context.drawTextWithShadow(
                        client.textRenderer,
                        health,
                        x,
                        y + 12,
                        0xFFFFFFFF
                );
            }

            if (hud.shouldShowDistance()) {
                String distance = "Distance: " + String.format(
                        "%.1f",
                        client.player.distanceTo(living)
                );

                context.drawTextWithShadow(
                        client.textRenderer,
                        distance,
                        x,
                        y + 24,
                        0xFFFFFFFF
                );
            }
        });
    }
}
