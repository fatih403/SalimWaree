
package com.salimware.module;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;

import java.util.HashMap;
import java.util.Map;

public final class ModuleKeybind {

    private static final Map<Module, KeyBinding> BINDS = new HashMap<>();

    private ModuleKeybind() {
    }

    public static void register(Module module, int defaultKey) {
        KeyBinding binding = new KeyBinding(
                "key.salimware.module." +
                        module.getName().toLowerCase().replace(" ", "_"),
                InputUtil.Type.KEYSYM,
                defaultKey,
                "key.categories.salimware"
        );

        BINDS.put(module, binding);
    }

    public static void update() {
        for (Map.Entry<Module, KeyBinding> entry : BINDS.entrySet()) {
            while (entry.getValue().wasPressed()) {
                entry.getKey().toggle();
            }
        }
    }
}
