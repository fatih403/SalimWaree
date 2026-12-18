package com.salimware.module.impl;

import com.salimware.config.BooleanSetting;
import com.salimware.config.NumberSetting;
import com.salimware.config.ModeSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

import java.util.List;

public class KillAuraTestModule extends Module {

    private final NumberSetting range =
            new NumberSetting("Range", 4.0, 2.0, 6.0, 0.5);

    private final NumberSetting rotationSpeed =
            new NumberSetting("Rotation Speed", 90, 10, 180, 5);

    private final NumberSetting delay =
            new NumberSetting("Test Delay", 150, 0, 1000, 25);

    private final BooleanSetting targetHud =
            new BooleanSetting("Target HUD", true);

    private final ModeSetting targetMode =
            new ModeSetting(
                    "Target Mode",
                    "Nearest",
                    List.of("Nearest", "Lowest Health")
            );

    public KillAuraTestModule() {
        super("Kill Aura Test", Category.COMBAT);

        addSetting(range);
        addSetting(rotationSpeed);
        addSetting(delay);
        addSetting(targetHud);
        addSetting(targetMode);
    }

    public LivingEntity findTarget(MinecraftClient client) {

        if (!isEnabled()
                || client == null
                || !client.isInSingleplayer()
                || client.player == null
                || client.world == null) {
            return null;
        }

        List<LivingEntity> targets =
                client.world.getEntitiesByClass(
                        LivingEntity.class,
                        client.player.getBoundingBox()
                                .expand(range.getValue()),
                        entity -> entity != client.player
                                && entity.isAlive()
                                && !entity.isRemoved()
                );

        if (targets.isEmpty()) {
            return null;
        }

        if ("Lowest Health".equals(targetMode.getValue())) {
            return targets.stream()
                    .min((a, b) -> Float.compare(
                            a.getHealth(),
                            b.getHealth()
                    ))
                    .orElse(null);
        }

        return targets.stream()
                .min((a, b) -> Double.compare(
                        client.player.squaredDistanceTo(a),
                        client.player.squaredDistanceTo(b)
                ))
                .orElse(null);
    }

    public double getRange() {
        return range.getValue();
    }

    public double getRotationSpeed() {
        return rotationSpeed.getValue();
    }

    public int getDelay() {
        return delay.getValue().intValue();
    }

    public boolean shouldShowTargetHud() {
        return targetHud.isEnabled();
    }
}
