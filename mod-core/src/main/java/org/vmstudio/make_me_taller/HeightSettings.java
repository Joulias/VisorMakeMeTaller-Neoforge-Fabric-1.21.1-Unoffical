package org.vmstudio.make_me_taller;

import org.vmstudio.visor.api.ModLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class HeightSettings {
    public static final float MIN_FEET = 3.0f;
    public static final float MAX_FEET = 7.0f;
    public static final float DEFAULT_CUSTOM_FEET = 5.5f;
    public static final float MINECRAFT_EYE_HEIGHT_METERS = 1.62f;
    private static final float FEET_TO_METERS = 0.3048f;
    private static final float MIN_WORLD_SCALE = 0.5f;
    private static final float MAX_WORLD_SCALE = 3.0f;

    private static HeightMode mode = HeightMode.CALIBRATED;
    private static HeightAdjustmentStyle adjustmentStyle = HeightAdjustmentStyle.CAMERA_OFFSET;
    private static float customFeet = DEFAULT_CUSTOM_FEET;
    private static float trackedBaselineMeters = Float.NaN;

    private HeightSettings() {}

    public static HeightMode mode() { return mode; }
    public static HeightAdjustmentStyle adjustmentStyle() { return adjustmentStyle; }
    public static float customFeet() { return customFeet; }

    public static void setMode(HeightMode value) {
        mode = value;
        trackedBaselineMeters = Float.NaN;
        save();
    }

    public static void setAdjustmentStyle(HeightAdjustmentStyle value) {
        adjustmentStyle = value;
        trackedBaselineMeters = Float.NaN;
        save();
    }

    public static void setCustomFeet(float value) {
        customFeet = clampCustomFeet(value);
        save();
    }

    public static float cameraOffsetMeters(float currentTrackedHeightMeters) {
        if (mode == HeightMode.CALIBRATED
                || adjustmentStyle == HeightAdjustmentStyle.WORLD_SCALE) {
            return 0.0f;
        }
        if (!Float.isFinite(currentTrackedHeightMeters) || currentTrackedHeightMeters < 0.2f) {
            return 0.0f;
        }
        if (!Float.isFinite(trackedBaselineMeters)) {
            trackedBaselineMeters = currentTrackedHeightMeters;
        }
        return targetHeightMeters() - trackedBaselineMeters;
    }

    public static float worldScale(float visorWorldScale, float currentTrackedHeightMeters) {
        if (adjustmentStyle != HeightAdjustmentStyle.WORLD_SCALE
                || mode == HeightMode.CALIBRATED) {
            return visorWorldScale;
        }
        if (!Float.isFinite(trackedBaselineMeters)) {
            if (!Float.isFinite(currentTrackedHeightMeters)
                    || currentTrackedHeightMeters < 0.2f) {
                return visorWorldScale;
            }
            trackedBaselineMeters = currentTrackedHeightMeters;
        }

        float scale = targetHeightMeters() / trackedBaselineMeters;
        if (!Float.isFinite(scale) || scale <= 0.0f) return visorWorldScale;
        return Math.max(MIN_WORLD_SCALE, Math.min(MAX_WORLD_SCALE, scale));
    }

    public static String formattedCustomHeight() {
        int inches = Math.round(customFeet * 12.0f);
        return (inches / 12) + " ft " + (inches % 12) + " in";
    }

    public static void load() {
        Properties properties = new Properties();
        Path path = configPath();
        if (Files.isRegularFile(path)) {
            try (Reader reader = Files.newBufferedReader(path)) {
                properties.load(reader);
                mode = HeightMode.valueOf(properties.getProperty("mode", mode.name()));
                adjustmentStyle = HeightAdjustmentStyle.valueOf(properties.getProperty(
                        "adjustmentStyle", adjustmentStyle.name()));
                customFeet = clampCustomFeet(Float.parseFloat(properties.getProperty(
                        "customHeightFeet", Float.toString(customFeet))));
            } catch (IOException | IllegalArgumentException ignored) {
                mode = HeightMode.CALIBRATED;
                adjustmentStyle = HeightAdjustmentStyle.CAMERA_OFFSET;
                customFeet = DEFAULT_CUSTOM_FEET;
            }
        }
        trackedBaselineMeters = Float.NaN;
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("mode", mode.name());
        properties.setProperty("adjustmentStyle", adjustmentStyle.name());
        properties.setProperty("customHeightFeet", Float.toString(customFeet));
        Path path = configPath();
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path)) {
                properties.store(writer, "VisorMakeMeTaller settings");
            }
        } catch (IOException ignored) {}
    }

    private static float clampCustomFeet(float value) {
        if (!Float.isFinite(value)) return DEFAULT_CUSTOM_FEET;
        return Math.max(MIN_FEET, Math.min(MAX_FEET, value));
    }

    private static float targetHeightMeters() {
        return mode == HeightMode.MINECRAFT
                ? MINECRAFT_EYE_HEIGHT_METERS
                : customFeet * FEET_TO_METERS;
    }

    private static Path configPath() {
        return ModLoader.get().getConfigFolder().toPath()
                .resolve("VisorMakeMeTaller.properties");
    }
}
