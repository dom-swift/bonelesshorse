package com.bonelessdev.bonelesshorse.mixin;

import com.bonelessdev.bonelesshorse.entity.Glueable;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {
    @Inject(method = "getOverlayCoords", at = @At("HEAD"), cancellable = true)
    private static void bonelesshorse$glueOverlay(
            LivingEntity entity,
            float f,
            CallbackInfoReturnable<Integer> cir
    ) {
      if(((Glueable) entity).bonelesshorse$isGlued()){
          cir.setReturnValue(OverlayTexture.pack(0.7f, false));
      }
    }
}
