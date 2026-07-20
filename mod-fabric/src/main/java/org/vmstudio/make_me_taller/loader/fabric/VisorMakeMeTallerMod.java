package org.vmstudio.make_me_taller.loader.fabric;

import net.fabricmc.api.ModInitializer;
import org.vmstudio.make_me_taller.VisorMakeMeTallerAddon;
import org.vmstudio.visor.api.VisorAPI;

public final class VisorMakeMeTallerMod implements ModInitializer {
    @Override
    public void onInitialize() {
        VisorAPI.registerAddon(new VisorMakeMeTallerAddon());
    }
}