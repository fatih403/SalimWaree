
package com.salimware;

import com.salimware.config.ConfigManager;
import com.salimware.module.ModuleRegistry;
import com.salimware.module.impl.AutoSprintModule;
import com.salimware.gui.ClickGuiScreen;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;

import java.io.IOException;

public class SalimWareClient implements ClientModInitializer {

    public static final String MOD_ID = "salimware";

    public static ModuleRegistry moduleRegistry;
    public static ConfigManager configManager;

    @Override
    public void onInitializeClient() {

        moduleRegistry = new ModuleRegistry();

        configManager = new ConfigManager(
                FabricLoader.getInstance().getConfigDir(),
                moduleRegistry.getModuleManager()
        );

        try {
            configManager.load();
        } catch (IOException e) {
            e.printStackTrace();
        }

        KeybindManager.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (KeybindManager.wasOpenGuiPressed()) {
                client.setScreen(new ClickGuiScreen());
            }

            moduleRegistry.getModuleManager()
                    .getModule("Auto Sprint")
                    .ifPresent(module -> {
                        if (module instanceof AutoSprintModule autoSprint) {
                            autoSprint.tick(client);
                        }
                    });
        });

        System.out.println("[SalimWare] Ready!");
    }
}
