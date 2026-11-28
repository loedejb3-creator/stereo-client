package com.stereo.neoforge;

import com.stereo.common.StereoState;
import com.stereo.neoforge.StereoKeys;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@Mod("stereo")
public class StereoClientNeoForge {
    public StereoClientNeoForge(IEventBus modEventBus, ModContainer container) {
        StereoState.init(FMLPaths.CONFIGDIR.get().toFile());
        modEventBus.addListener(this::registerKeys);
    }

    private void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(StereoKeys.ZOOM);
        event.register(StereoKeys.FULLBRIGHT);
    }
}
