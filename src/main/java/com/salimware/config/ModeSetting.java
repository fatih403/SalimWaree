package com.salimware.config;

import java.util.List;

public class ModeSetting extends Setting<String> {

private final List<String> modes;

public ModeSetting(String name, String defaultValue, List<String> modes) {
    super(name, defaultValue);
    if (modes == null || modes.isEmpty() || !modes.contains(defaultValue)) {
        throw new IllegalArgumentException("Invalid modes or default value");
    }
    this.modes = List.copyOf(modes);
}

public List<String> getModes() {
    return modes;
}

@Override
public void setValue(String value) {
    if (!modes.contains(value)) {
        throw new IllegalArgumentException("Unknown mode: " + value);
    }
    super.setValue(value);
}

public void cycle() {
    int index = modes.indexOf(getValue());
    setValue(modes.get((index + 1) % modes.size()));
}

}
