package org.vmstudio.make_me_taller.mixin;

import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.vmstudio.make_me_taller.HeightSettings;
import org.vmstudio.visor.core.client.player.pose.LocalPlayerPose;

@Mixin(LocalPlayerPose.class)
public abstract class LocalPlayerPoseMixin {
    @ModifyVariable(
            method = "updateTracking",
            at = @At(value = "STORE"),
            // Vector3f local 0 is the raw headset pose. Offsetting it is
            // subtracted back out when Visor derives the two eye poses.
            // Local 1 is headsetPosFinal, the shared origin used by the HMD,
            // both eyes, and both controllers.
            ordinal = 1,
            remap = false
    )
    private Vector3f visorMakeMeTaller$offsetTrackedPose(Vector3f position) {
        position.y += HeightSettings.cameraOffsetMeters(position.y);
        return position;
    }
}
