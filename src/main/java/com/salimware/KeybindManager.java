
package com.salimware;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class KeybindManager {

    private static KeyBinding openGuiKey;

    private KeybindManager() {
    }

    public static void register() {
        openGuiKey = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.salimware.open_gui",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_RIGHT_SHIFT,
                        "key.categories.salimware"
                )
        );
    }

    public static boolean wasOpenGuiPressed() {
        return openGuiKey != null && openGuiKey.wasPressed();
    }
}
