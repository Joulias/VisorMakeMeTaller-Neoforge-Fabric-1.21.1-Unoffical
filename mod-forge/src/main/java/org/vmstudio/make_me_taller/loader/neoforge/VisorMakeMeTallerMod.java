package org.vmstudio.make_me_taller.loader.neoforge;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import org.vmstudio.make_me_taller.VisorMakeMeTallerAddon;
import org.vmstudio.visor.api.VisorAPI;

@Mod(value = VisorMakeMeTallerAddon.MOD_ID, dist = Dist.CLIENT)
public final class VisorMakeMeTallerMod {
    public VisorMakeMeTallerMod() {
        VisorAPI.registerAddon(new VisorMakeMeTallerAddon());
    }
}
