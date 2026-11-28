package com.stereo.mixin;

import com.stereo.common.StereoState;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightTexture.class)
public abstract class LightTextureMixin {
    @Shadow
    @Final
    private DynamicTexture lightTexture;

    @Shadow
    @Final
    private NativeImage lightPixels;

    @Inject(method = "updateLightTexture(F)V", at = @At("TAIL"))
    private void stereo$fullbright(float delta, CallbackInfo ci) {
        if (!StereoState.CONFIG.fullbright) return;
        for (int y = 0; y < this.lightPixels.getHeight(); y++) {
            for (int x = 0; x < this.lightPixels.getWidth(); x++) {
                this.lightPixels.setPixelRGBA(x, y, 0xFFFFFFFF);
            }
        }
        this.lightTexture.upload();
    }
}
