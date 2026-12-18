
package com.salimware;

import com.salimware.config.ConfigManager;
import com.salimware.module.ModuleRegistry;
import com.salimware.module.impl.AutoSprintModule;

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

        System.out.println("[SalimWare] Initializing...");

        moduleRegistry = new ModuleRegistry();

        configManager = new ConfigManager(
                FabricLoader.getInstance().getConfigDir(),
                moduleRegistry.getModuleManager()
        );

        try {
            configManager.load();
        } catch (IOException e) {
            System.err.println("[SalimWare] Config load failed!");
            e.printStackTrace();
        }

        KeybindManager.register();

        ClientTickEvents.END_CLIENT_TICK.register(
                SalimWareClient::onClientTick
        );

        System.out.println("[SalimWare] Loaded successfully!");
    }

    private static void onClientTick(MinecraftClient client) {

        moduleRegistry.getModuleManager()
                .getModule("Auto Sprint")
                .ifPresent(module -> {
                    if (module instanceof AutoSprintModule autoSprint) {
                        autoSprint.tick(client);
                    }
                });
    }
}
