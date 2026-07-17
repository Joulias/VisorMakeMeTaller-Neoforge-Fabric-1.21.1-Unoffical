package org.vmstudio.make_me_taller;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class HeightSettingsScreen extends Screen {
    private final Screen backScreen;
    private Button modeButton;
    private Button adjustmentButton;
    private CustomHeightSlider heightSlider;

    public HeightSettingsScreen(Screen backScreen) {
        super(Component.literal("VisorMakeMeTaller"));
        this.backScreen = backScreen;
    }

    @Override protected void init() {
        int center = width / 2;
        modeButton = addRenderableWidget(Button.builder(modeText(), button -> {
            HeightSettings.setMode(HeightSettings.mode().next());
            button.setMessage(modeText());
            updateSliderState();
        }).bounds(center - 100, height / 2 - 60, 200, 20).build());

        adjustmentButton = addRenderableWidget(Button.builder(adjustmentText(), button -> {
            HeightSettings.setAdjustmentStyle(HeightSettings.adjustmentStyle().next());
            button.setMessage(adjustmentText());
        }).bounds(center - 100, height / 2 - 32, 200, 20).build());

        heightSlider = addRenderableWidget(new CustomHeightSlider(
                center - 100, height / 2 - 4, 200, 20));
        updateSliderState();

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .bounds(center - 100, height / 2 + 55, 200, 20).build());
    }

    private Component modeText() {
        return Component.literal("Height mode: " + HeightSettings.mode().label());
    }

    private Component adjustmentText() {
        return Component.literal("Adjustment: " + HeightSettings.adjustmentStyle().label());
    }

    private void updateSliderState() {
        if (heightSlider != null) heightSlider.active = HeightSettings.mode() == HeightMode.CUSTOM;
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, height / 2 - 90, 0xFFFFFF);
        String help = switch (HeightSettings.mode()) {
            case CALIBRATED -> "Uses Visor's normal calibrated tracking height";
            case MINECRAFT -> "Targets the normal Minecraft camera height (1.62 m / 5 ft 4 in)";
            case CUSTOM -> "Targets your chosen camera height";
        };
        String adjustmentHelp;
        if (HeightSettings.mode() == HeightMode.CALIBRATED) {
            adjustmentHelp = "Choose Minecraft or Custom to apply an adjustment";
        } else if (HeightSettings.adjustmentStyle() == HeightAdjustmentStyle.WORLD_SCALE) {
            adjustmentHelp = "Changes perceived block size; recenter before enabling";
        } else {
            adjustmentHelp = "Changes viewpoint height only";
        }
        graphics.drawCenteredString(font, help, width / 2, height / 2 + 23, 0xA0A0A0);
        graphics.drawCenteredString(font, adjustmentHelp, width / 2, height / 2 + 35, 0xA0A0A0);
    }

    @Override public void onClose() { minecraft.setScreen(backScreen); }

    private static final class CustomHeightSlider extends AbstractSliderButton {
        private CustomHeightSlider(int x, int y, int width, int height) {
            super(x, y, width, height, Component.empty(),
                    (HeightSettings.customFeet() - HeightSettings.MIN_FEET)
                            / (HeightSettings.MAX_FEET - HeightSettings.MIN_FEET));
            updateMessage();
        }

        @Override protected void updateMessage() {
            setMessage(Component.literal("Custom height: " + HeightSettings.formattedCustomHeight()));
        }

        @Override protected void applyValue() {
            float feet = HeightSettings.MIN_FEET
                    + (float) value * (HeightSettings.MAX_FEET - HeightSettings.MIN_FEET);
            // One-inch steps make the displayed and saved values predictable.
            feet = Math.round(feet * 12.0f) / 12.0f;
            HeightSettings.setCustomFeet(feet);
            updateMessage();
        }
    }
}
