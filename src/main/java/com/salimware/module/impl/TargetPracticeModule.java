package com.salimware.module.impl;

import com.salimware.config.BooleanSetting;
import com.salimware.config.NumberSetting;
import com.salimware.module.Category;
import com.salimware.module.Module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

public class TargetPracticeModule extends Module {

    private final NumberSetting range =
            new NumberSetting("Range", 5.0, 2.0, 10.0, 0.5);

    private final BooleanSetting showHealth =
            new BooleanSetting("Show Health", true);

    public TargetPracticeModule() {
        super("Target Practice", Category.COMBAT);
        addSetting(range);
        addSetting(showHealth);
    }

    public LivingEntity findTarget(MinecraftClient client) {
        if (!isEnabled()
                || client == null
                || !client.isInSingleplayer()
                || client.player == null
                || client.world == null) {
            return null;
        }

        return client.world.getEntitiesByClass(
                LivingEntity.class,
                client.player.getBoundingBox().expand(range.getValue()),
                entity -> entity != client.player
                        && entity.isAlive()
                        && !entity.isRemoved()
        ).stream()
                .min((a, b) -> Double.compare(
                        client.player.squaredDistanceTo(a),
                        client.player.squaredDistanceTo(b)
                ))
                .orElse(null);
    }

    public boolean shouldShowHealth() {
        return showHealth.isEnabled();
    }

    public double getRange() {
        return range.getValue();
    }
}
