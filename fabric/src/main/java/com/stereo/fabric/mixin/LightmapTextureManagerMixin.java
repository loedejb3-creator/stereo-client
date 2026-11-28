package com.stereo.fabric.mixin;

import com.stereo.common.StereoState;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
    @Shadow
    @Final
    private NativeImageBackedTexture texture;

    @Inject(method = "update(F)V", at = @At("TAIL"))
    private void stereo$fullbright(float delta, CallbackInfo ci) {
        if (!StereoState.CONFIG.fullbright) return;
        NativeImage img = this.texture.getImage();
        if (img != null) {
            for (int y = 0; y < img.getHeight(); y++) {
                for (int x = 0; x < img.getWidth(); x++) {
                    img.setColor(x, y, 0xFFFFFFFF);
                }
            }
            this.texture.upload();
        }
    }
}
