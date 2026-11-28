package com.stereo.fabric.mixin;

import com.stereo.common.StereoState;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
    @Inject(method = "onMouseButton(JIII)V", at = @At("HEAD"))
    private void stereo$cps(long window, int button, int action, int mods, CallbackInfo ci) {
        if (action == 1) {
            if (button == 0) StereoState.CPS.leftClick();
            else if (button == 1) StereoState.CPS.rightClick();
        }
    }
}
