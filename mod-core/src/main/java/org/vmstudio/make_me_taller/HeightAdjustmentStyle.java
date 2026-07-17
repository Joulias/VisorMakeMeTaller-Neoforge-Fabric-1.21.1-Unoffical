package org.vmstudio.make_me_taller;

public enum HeightAdjustmentStyle {
    CAMERA_OFFSET("Camera offset"),
    WORLD_SCALE("World scale (test)");

    private final String label;

    HeightAdjustmentStyle(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    public HeightAdjustmentStyle next() {
        return values()[(ordinal() + 1) % values().length];
    }
}
