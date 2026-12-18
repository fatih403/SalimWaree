package com.salimware.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class ModuleManager {

private final List<Module> modules = new ArrayList<>();

public void register(Module module) {
    if (getModule(module.getName()).isPresent()) {
        throw new IllegalArgumentException("Module already registered: " + module.getName());
    }
    modules.add(module);
}

public Optional<Module> getModule(String name) {
    return modules.stream()
            .filter(module -> module.getName().equalsIgnoreCase(name))
            .findFirst();
}

public List<Module> getModules() {
    return Collections.unmodifiableList(modules);
}

public List<Module> getModules(Category category) {
    return modules.stream()
            .filter(module -> module.getCategory() == category)
            .toList();
}

}
