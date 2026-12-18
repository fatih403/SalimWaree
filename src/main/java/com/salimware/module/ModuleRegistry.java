
package com.salimware.module;

import com.salimware.module.impl.AutoSprintModule;
import com.salimware.module.impl.ElytraHelperModule;
import com.salimware.module.impl.TargetHudModule;

public final class ModuleRegistry {

    private final ModuleManager moduleManager = new ModuleManager();

    public ModuleRegistry() {
        registerModules();
    }

    private void registerModules() {
        moduleManager.register(new AutoSprintModule());
        moduleManager.register(new ElytraHelperModule());
        moduleManager.register(new TargetHudModule());
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }
}
