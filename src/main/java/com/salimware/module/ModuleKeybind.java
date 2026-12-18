
package com.salimware.module;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class ModuleKeybind {

    private static final Map<Module, KeyBinding> BINDS = new HashMap<>();
    private static final Map<Module, Integer> KEY_CODES = new HashMap<>();
    private static final Set<Integer> PREVIOUS_KEYS = new HashSet<>();

    private static Module bindingModule;

    private ModuleKeybind() {
    }

    public static void register(Module module, int defaultKey) {
        KeyBinding binding = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.salimware.module."
                                + module.getName().toLowerCase().replace(" ", "_"),
                        InputUtil.Type.KEYSYM,
                        defaultKey,
                        "key.categories.salimware"
                )
        );

        BINDS.put(module, binding);
        KEY_CODES.put(module, defaultKey);
    }

    public static void registerDefaults(ModuleManager manager) {
        manager.getModule("Auto Sprint").ifPresent(
                m -> register(m, GLFW.GLFW_KEY_V));

        manager.getModule("Elytra Helper").ifPresent(
                m -> register(m, GLFW.GLFW_KEY_B));

        manager.getModule("Target HUD").ifPresent(
                m -> register(m, GLFW.GLFW_KEY_H));

        manager.getModule("Target Practice").ifPresent(
                m -> register(m, GLFW.GLFW_KEY_J));

        manager.getModule("Velocity Lab").ifPresent(
                m -> register(m, GLFW.GLFW_KEY_K));

        manager.getModule("Fake Lag Simulator").ifPresent(
                m -> register(m, GLFW.GLFW_KEY_L));
    }

    public static void startBinding(Module module) {
        if (BINDS.containsKey(module)) {
            bindingModule = module;
        }
    }

    public static boolean isBinding() {
        return bindingModule != null;
    }

    public static String getBindName(Module module) {
        Integer key = KEY_CODES.get(module);

        if (key == null || key == GLFW.GLFW_KEY_UNKNOWN) {
            return "NONE";
        }

        String name = GLFW.glfwGetKeyName(key, 0);

        if (name != null) {
            return name.toUpperCase();
        }

        return "KEY " + key;
    }

    public static void update() {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client == null || client.getWindow() == null) {
            return;
        }

        long window = client.getWindow().getHandle();

        if (bindingModule != null) {
            for (int key = GLFW.GLFW_KEY_SPACE;
                 key <= GLFW.GLFW_KEY_LAST; key++) {

                boolean down =
                        GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;

                if (down && !PREVIOUS_KEYS.contains(key)) {
                    if (key == GLFW.GLFW_KEY_ESCAPE) {
                        bindingModule = null;
                    } else {
                        BINDS.get(bindingModule).setBoundKey(
                                InputUtil.fromKeyCode(key, 0)
                        );

                        KEY_CODES.put(bindingModule, key);
                        KeyBinding.updateKeysByCode();
                        bindingModule = null;
                    }
                    break;
                }
            }
        } else {
            for (Map.Entry<Module, KeyBinding> entry : BINDS.entrySet()) {
                while (entry.getValue().wasPressed()) {
                    entry.getKey().toggle();
                }
            }
        }

        PREVIOUS_KEYS.clear();

        for (int key = GLFW.GLFW_KEY_SPACE;
             key <= GLFW.GLFW_KEY_LAST; key++) {

            if (GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS) {
                PREVIOUS_KEYS.add(key);
            }
        }
    }
}
