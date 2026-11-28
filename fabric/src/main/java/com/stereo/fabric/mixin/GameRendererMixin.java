package com.stereo.fabric.mixin;

import com.stereo.common.StereoConfig;
import com.stereo.common.StereoState;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "getFov(Lnet/minecraft/client/render/Camera;FZ)D", at = @At("RETURN"), cancellable = true)
    private void stereo$zoom(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Double> cir) {
        StereoConfig c = StereoState.CONFIG;
        if (StereoState.zoomActive && c.zoomFactor > 1.0) {
            cir.setReturnValue(cir.getReturnValue() / c.zoomFactor);
        }
    }
}
