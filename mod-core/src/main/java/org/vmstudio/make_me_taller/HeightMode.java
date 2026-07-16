package org.vmstudio.make_me_taller;

public enum HeightMode {
    CALIBRATED("Calibrated"),
    MINECRAFT("Minecraft"),
    CUSTOM("Custom");

    private final String label;
    HeightMode(String label) { this.label = label; }
    public String label() { return label; }
    public HeightMode next() { return values()[(ordinal() + 1) % values().length]; }
}
