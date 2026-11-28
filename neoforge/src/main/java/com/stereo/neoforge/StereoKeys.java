package com.stereo.neoforge;

import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

public final class StereoKeys {
    public static final KeyMapping ZOOM = new KeyMapping("key.stereo.zoom", GLFW.GLFW_KEY_C, "key.categories.stereo");
    public static final KeyMapping FULLBRIGHT = new KeyMapping("key.stereo.fullbright", GLFW.GLFW_KEY_G, "key.categories.stereo");

    private StereoKeys() {}
}
