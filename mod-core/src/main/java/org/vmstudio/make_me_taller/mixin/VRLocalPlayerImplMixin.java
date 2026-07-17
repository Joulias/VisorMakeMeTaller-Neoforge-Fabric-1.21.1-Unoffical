package org.vmstudio.make_me_taller.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.vmstudio.make_me_taller.HeightSettings;
import org.vmstudio.visor.core.client.ClientContext;
import org.vmstudio.visor.core.client.player.VRLocalPlayerImpl;
import org.vmstudio.visor.core.client.settings.VRClientSettings;

@Mixin(value = VRLocalPlayerImpl.class, remap = false)
public abstract class VRLocalPlayerImplMixin {
    @Redirect(
            method = "preTick()V",
            at = @At(
                    value = "INVOKE",
                    target = "Lorg/vmstudio/visor/core/client/settings/VRClientSettings;getWorldScale()F"
            ),
            require = 1,
            remap = false
    )
    private float visorMakeMeTaller$effectiveWorldScale() {
        float trackedHeight = Float.NaN;
        if (ClientContext.rawPoseHandler != null) {
            var hmd = ClientContext.rawPoseHandler.getHmdData();
            if (hmd != null && hmd.isTracking()) {
                trackedHeight = hmd.getHeadsetPosition().y();
            }
        }
        return HeightSettings.worldScale(
                VRClientSettings.getWorldScale(),
                trackedHeight
        );
    }
}
