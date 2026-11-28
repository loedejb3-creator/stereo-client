package com.stereo.forge;

import com.stereo.common.StereoState;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "stereo", value = Dist.CLIENT)
public final class StereoEventsForge {
    private StereoEventsForge() {}

    @Mod.EventBusSubscriber(modid = "stereo", value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class Keys {
        @SubscribeEvent
        public static void onRegisterKeys(RegisterKeyMappingsEvent event) {
            event.register(StereoClientForge.ZOOM);
            event.register(StereoClientForge.FULLBRIGHT);
        }
    }

    @SubscribeEvent
    public static void onFov(ViewportEvent.ComputeFov event) {
        if (StereoState.zoomActive && StereoState.CONFIG.zoomFactor > 1.0) {
            event.setFOV(event.getFOV() / StereoState.CONFIG.zoomFactor);
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent.Post event) {
        StereoState.zoomActive = StereoClientForge.ZOOM != null && StereoClientForge.ZOOM.isDown();
        while (StereoClientForge.FULLBRIGHT.consumeClick()) {
            StereoState.CONFIG.fullbright = !StereoState.CONFIG.fullbright;
            StereoState.CONFIG.save();
        }
    }
}
