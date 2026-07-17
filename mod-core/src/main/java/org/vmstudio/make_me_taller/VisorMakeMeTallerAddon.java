package org.vmstudio.make_me_taller;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.vmstudio.visor.api.common.addon.VisorAddon;

public final class VisorMakeMeTallerAddon implements VisorAddon {
    public static final String MOD_ID = "visor_make_me_taller";

    @Override public void onAddonRegister() {}
    @Override public void onAddonLoad() { HeightSettings.load(); }
    @Override public @NotNull String getAddonId() { return MOD_ID; }
    @Override public @NotNull Component getAddonName() { return Component.literal("VisorMakeMeTaller"); }
    @Override public String getModId() { return MOD_ID; }
    @Override public Screen createAddonSettingsScreen(@NotNull Screen backScreen) {
        return new HeightSettingsScreen(backScreen);
    }
}
