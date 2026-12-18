package com.salimware.config;

public class NumberSetting extends Setting<Double> {

private final double min;
private final double max;
private final double step;

public NumberSetting(String name, double defaultValue,
                     double min, double max, double step) {
    super(name, clamp(defaultValue, min, max));
    this.min = min;
    this.max = max;
    this.step = step;
}

public double getMin() {
    return min;
}

public double getMax() {
    return max;
}

public double getStep() {
    return step;
}

@Override
public void setValue(Double value) {
    super.setValue(clamp(value, min, max));
}

private static double clamp(double value, double min, double max) {
    return Math.max(min, Math.min(max, value));
}

}
