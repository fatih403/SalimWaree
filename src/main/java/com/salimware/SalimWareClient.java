
package com.salimware;

import com.salimware.config.ConfigManager;
import com.salimware.config.ConfigKeybind;
import com.salimware.config.ConfigSaveHandler;
import com.salimware.gui.ClickGuiScreen;
import com.salimware.hud.ElytraHud;
import com.salimware.hud.TargetHudRenderer;
import com.salimware.module.ModuleKeybind;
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
        ConfigKeybind.register();

        ModuleKeybind.registerDefaults(
                moduleRegistry.getModuleManager()
        );

        ElytraHud.register();
        TargetHudRenderer.register();

        ClientTickEvents.END_CLIENT_TICK.register(
                SalimWareClient::onClientTick
        );

        System.out.println("[SalimWare] Initialized!");
    }

    private static void onClientTick(MinecraftClient client) {

        if (KeybindManager.wasOpenGuiPressed()) {
            client.setScreen(new ClickGuiScreen());
        }

        ModuleKeybind.update();

        if (ConfigKeybind.savePressed()) {
            ConfigSaveHandler.save();
        }

        if (ConfigKeybind.loadPressed()) {
            try {
                configManager.load();
                System.out.println("[SalimWare] Config loaded!");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        moduleRegistry.getModuleManager()
                .getModule("Auto Sprint")
                .ifPresent(module -> {
                    if (module instanceof AutoSprintModule autoSprint) {
                        autoSprint.tick(client);
                    }
                });
    }
}
