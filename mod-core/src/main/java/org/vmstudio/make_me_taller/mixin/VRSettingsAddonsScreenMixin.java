package org.vmstudio.make_me_taller.mixin;

import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.vmstudio.visor.api.common.addon.VisorAddon;
import org.vmstudio.visor.core.client.gui.screens.settings.VRSettingsAddonsScreen;

import java.util.Collection;
import java.util.stream.Stream;

/**
 * Works around Visor 0.4.0 skipping an addon after it encounters an addon
 * without a settings screen while assembling its two-column addon list.
 */
@Mixin(value = VRSettingsAddonsScreen.class, remap = false)
public abstract class VRSettingsAddonsScreenMixin {
    @Redirect(
            method = "init()V",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Collection;stream()Ljava/util/stream/Stream;"
            ),
            require = 1,
            remap = false
    )
    private Stream<VisorAddon> visorMakeMeTaller$onlyConfigurableAddons(
            Collection<VisorAddon> addons
    ) {
        Screen currentScreen = (Screen) (Object) this;
        return addons.stream().filter(
                addon -> addon.createAddonSettingsScreen(currentScreen) != null
        );
    }
}