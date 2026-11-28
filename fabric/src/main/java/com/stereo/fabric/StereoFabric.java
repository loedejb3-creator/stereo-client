package com.stereo.fabric;

import com.stereo.common.StereoState;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class StereoFabric implements ClientModInitializer {
    public static KeyBinding zoomKey;
    public static KeyBinding fullbrightKey;

    @Override
    public void onInitializeClient() {
        StereoState.init(net.fabricmc.loader.api.FabricLoader.getInstance().getConfigDir().toFile());

        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.stereo.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, "key.categories.stereo"));
        fullbrightKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.stereo.fullbright", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G, "key.categories.stereo"));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            StereoState.zoomActive = zoomKey.isPressed();
            while (fullbrightKey.wasPressed()) {
                StereoState.CONFIG.fullbright = !StereoState.CONFIG.fullbright;
                StereoState.CONFIG.save();
            }
        });
    }
}
