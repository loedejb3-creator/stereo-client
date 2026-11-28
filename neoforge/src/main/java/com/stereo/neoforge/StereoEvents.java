package com.stereo.neoforge;

import com.stereo.common.StereoState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = "stereo", value = Dist.CLIENT)
public final class StereoEvents {
    private StereoEvents() {}

    @SubscribeEvent
    public static void onFov(ViewportEvent.ComputeFov event) {
        if (StereoState.zoomActive && StereoState.CONFIG.zoomFactor > 1.0) {
            event.setFOV(event.getFOV() / StereoState.CONFIG.zoomFactor);
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        StereoState.zoomActive = StereoKeys.ZOOM.isDown();
        while (StereoKeys.FULLBRIGHT.consumeClick()) {
            StereoState.CONFIG.fullbright = !StereoState.CONFIG.fullbright;
            StereoState.CONFIG.save();
        }
    }
}
