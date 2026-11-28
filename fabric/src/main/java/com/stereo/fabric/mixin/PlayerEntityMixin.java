package com.stereo.fabric.mixin;

import com.stereo.common.StereoState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Shadow
    public abstract void resetLastAttackedTicks();

    @Inject(method = "attack(Lnet/minecraft/entity/Entity;)V", at = @At("TAIL"))
    private void stereo$hitDelayFix(Entity target, CallbackInfo ci) {
        if (StereoState.CONFIG.hitDelayFix) {
            this.resetLastAttackedTicks();
        }
    }
}
