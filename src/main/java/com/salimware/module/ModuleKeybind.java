
package com.salimware.module;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Map;

public final class ModuleKeybind {

    private static final Map<Module, KeyBinding> BINDS = new HashMap<>();

    private ModuleKeybind() {
    }

    public static void register(Module module, int defaultKey) {
        KeyBinding binding = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.salimware.module." +
                                module.getName().toLowerCase().replace(" ", "_"),
                        InputUtil.Type.KEYSYM,
                        defaultKey,
                        "key.categories.salimware"
                )
        );

        BINDS.put(module, binding);
    }

    public static void registerDefaults(ModuleManager manager) {

        manager.getModule("Auto Sprint").ifPresent(
                module -> register(module, GLFW.GLFW_KEY_V));

        manager.getModule("Elytra Helper").ifPresent(
                module -> register(module, GLFW.GLFW_KEY_B));

        manager.getModule("Target HUD").ifPresent(
                module -> register(module, GLFW.GLFW_KEY_H));

        manager.getModule("Target Practice").ifPresent(
                module -> register(module, GLFW.GLFW_KEY_J));

        manager.getModule("Velocity Lab").ifPresent(
                module -> register(module, GLFW.GLFW_KEY_K));

        manager.getModule("Fake Lag Simulator").ifPresent(
                module -> register(module, GLFW.GLFW_KEY_L));
    }

    public static void update() {
        for (Map.Entry<Module, KeyBinding> entry : BINDS.entrySet()) {
            while (entry.getValue().wasPressed()) {
                entry.getKey().toggle();
            }
        }
    }
}
