
package com.salimware.module;

import com.salimware.module.impl.AutoSprintModule;
import com.salimware.module.impl.ElytraHelperModule;
import com.salimware.module.impl.TargetHudModule;
import com.salimware.module.impl.TargetPracticeModule;
import com.salimware.module.impl.VelocityLabModule;
import com.salimware.module.impl.FakeLagSimulatorModule;

public final class ModuleRegistry {

    private final ModuleManager moduleManager = new ModuleManager();

    public ModuleRegistry() {
        registerModules();
    }

    private void registerModules() {
        moduleManager.register(new AutoSprintModule());
        moduleManager.register(new ElytraHelperModule());
        moduleManager.register(new TargetHudModule());

        moduleManager.register(new TargetPracticeModule());
        moduleManager.register(new VelocityLabModule());
        moduleManager.register(new FakeLagSimulatorModule());
    }

    public ModuleManager getModuleManager() {
        return moduleManager;
    }
}
