package com.stereo.forge;

import com.stereo.common.StereoState;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;
import org.lwjgl.glfw.GLFW;

@Mod("stereo")
public class StereoClientForge {
    public static final KeyMapping ZOOM = new KeyMapping("key.stereo.zoom", GLFW.GLFW_KEY_C, "key.categories.stereo");
    public static final KeyMapping FULLBRIGHT = new KeyMapping("key.stereo.fullbright", GLFW.GLFW_KEY_G, "key.categories.stereo");

    public StereoClientForge() {
        StereoState.init(FMLPaths.CONFIGDIR.get().toFile());
    }
}
