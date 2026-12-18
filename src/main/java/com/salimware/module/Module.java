package com.salimware.module;

import com.salimware.config.Setting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Module {

private final String name;
private final Category category;
private final List<Setting<?>> settings = new ArrayList<>();
private boolean enabled;

protected Module(String name, Category category) {
    this.name = name;
    this.category = category;
}

public void toggle() {
    setEnabled(!enabled);
}

public void setEnabled(boolean enabled) {
    if (this.enabled == enabled) return;
    this.enabled = enabled;
    if (enabled) onEnable();
    else onDisable();
}

protected void onEnable() {}
protected void onDisable() {}

protected void addSetting(Setting<?> setting) {
    settings.add(setting);
}

public String getName() { return name; }
public Category getCategory() { return category; }
public boolean isEnabled() { return enabled; }

public List<Setting<?>> getSettings() {
    return Collections.unmodifiableList(settings);
}

}
