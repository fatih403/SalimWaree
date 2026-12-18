
package com.salimware.config;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class ConfigKeybind {

    private static KeyBinding saveKey;
    private static KeyBinding loadKey;

    private ConfigKeybind() {
    }

    public static void register() {
        saveKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.salimware.save_config",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_F6,
                        "key.categories.salimware"
                )
        );

        loadKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.salimware.load_config",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_F7,
                        "key.categories.salimware"
                )
        );
    }

    public static boolean savePressed() {
        return saveKey != null && saveKey.wasPressed();
    }

    public static boolean loadPressed() {
        return loadKey != null && loadKey.wasPressed();
    }
}
