package com.bonelessdev.bonelesshorse.mixin;

import com.bonelessdev.bonelesshorse.entity.FreezableWalkAnimation;
import net.minecraft.world.entity.WalkAnimationState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WalkAnimationState.class)
public abstract class WalkAnimationStateMixin implements FreezableWalkAnimation {
    @Shadow
    private float speed;

    @Shadow
    private float position;

    @Unique
    private boolean bonelesshorse$frozen;

    @Override
    public void bonelesshorse$setFrozen(boolean frozen) {
        this.bonelesshorse$frozen = frozen;
    }

    @Inject(method = "speed(F)F", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$holdStrideStrength(float partialTick, CallbackInfoReturnable<Float> cir) {
        if (this.bonelesshorse$frozen) {
            cir.setReturnValue(this.speed);
        }
    }

    @Inject(method = "position(F)F", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$holdStridePosition(float partialTick, CallbackInfoReturnable<Float> cir) {
        if (this.bonelesshorse$frozen) {
            cir.setReturnValue(this.position);
        }
    }
}
