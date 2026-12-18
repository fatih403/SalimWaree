package com.salimware.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.salimware.module.Module;
import com.salimware.module.ModuleManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigManager {

private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .create();

private final Path configFile;
private final ModuleManager moduleManager;

public ConfigManager(Path configDir, ModuleManager moduleManager) {
    this.configFile = configDir.resolve("salimware.json");
    this.moduleManager = moduleManager;
}

public void save() throws IOException {
    Files.createDirectories(configFile.getParent());

    JsonObject root = new JsonObject();
    JsonObject modules = new JsonObject();

    for (Module module : moduleManager.getModules()) {
        JsonObject entry = new JsonObject();
        entry.addProperty("enabled", module.isEnabled());

        JsonObject settings = new JsonObject();
        for (Setting<?> setting : module.getSettings()) {
            settings.add(setting.getName(),
                    GSON.toJsonTree(setting.getValue()));
        }

        entry.add("settings", settings);
        modules.add(module.getName(), entry);
    }

    root.add("modules", modules);
    Files.writeString(configFile, GSON.toJson(root));
}

public void load() throws IOException {
    if (!Files.exists(configFile)) return;

    JsonObject root = GSON.fromJson(
            Files.readString(configFile), JsonObject.class);

    if (root == null || !root.has("modules")) return;

    JsonObject modules = root.getAsJsonObject("modules");

    for (Module module : moduleManager.getModules()) {
        if (!modules.has(module.getName())) continue;

        JsonObject entry = modules.getAsJsonObject(module.getName());

        if (entry.has("settings")) {
            JsonObject settings = entry.getAsJsonObject("settings");

            for (Setting<?> setting : module.getSettings()) {
                if (settings.has(setting.getName())) {
                    loadSetting(setting, settings.get(setting.getName()));
                }
            }
        }

        if (entry.has("enabled")) {
            module.setEnabled(entry.get("enabled").getAsBoolean());
        }
    }
}

@SuppressWarnings("unchecked")
private static <T> void loadSetting(Setting<T> setting,
                                   com.google.gson.JsonElement value) {
    T parsed = GSON.fromJson(value,
            (Class<T>) setting.getValue().getClass());
    setting.setValue(parsed);
}

}
