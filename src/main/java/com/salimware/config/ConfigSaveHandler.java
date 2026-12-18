
package com.salimware.config;

import com.salimware.SalimWareClient;

import java.io.IOException;

public final class ConfigSaveHandler {

    private ConfigSaveHandler() {
    }

    public static void save() {
        if (SalimWareClient.configManager == null) {
            return;
        }

        try {
            SalimWareClient.configManager.save();
            System.out.println("[SalimWare] Configuration saved!");
        } catch (IOException exception) {
            System.err.println("[SalimWare] Could not save configuration!");
            exception.printStackTrace();
        }
    }
}
