package com.stereo.fabric.mixin;

import com.stereo.common.StereoState;
import com.stereo.fabric.StereoFabricHud;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("TAIL"))
    private void stereo$afterHud(DrawContext graphics, net.minecraft.client.render.RenderTickCounter tickCounter, CallbackInfo ci) {
        StereoState.FPS.frame();
        StereoFabricHud.draw(graphics);
    }
}
