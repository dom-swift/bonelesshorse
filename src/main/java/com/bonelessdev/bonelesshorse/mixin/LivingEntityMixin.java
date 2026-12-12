package com.bonelessdev.bonelesshorse.mixin;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.entity.Glueable;
import com.bonelessdev.bonelesshorse.entity.FreezableWalkAnimation;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import javax.annotation.Nullable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements Glueable {
    @Unique
    private static final ResourceLocation SPEED_MODIFIER_GLUE_ID = ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "glue");
    @Unique
    private static final ResourceLocation JUMP_MODIFIER_GLUE_ID = ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "glue");
    @Unique
    private int glued_for = 0;

    @Shadow
    @Nullable
    public abstract AttributeInstance getAttribute(Holder<Attribute> attribute);

    @Override
    public void bonelesshorse$applyGlue() {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.level().isClientSide()) {
            return;
        }

        AttributeInstance attributeInstance = this.getAttribute(Attributes.MOVEMENT_SPEED);
        if (attributeInstance != null && !attributeInstance.hasModifier(SPEED_MODIFIER_GLUE_ID)) {
            attributeInstance.addTransientModifier(new AttributeModifier(SPEED_MODIFIER_GLUE_ID, -1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        }

        attributeInstance = this.getAttribute(Attributes.JUMP_STRENGTH);
        if (attributeInstance != null && !attributeInstance.hasModifier(JUMP_MODIFIER_GLUE_ID)) {
            attributeInstance.addTransientModifier(new AttributeModifier(JUMP_MODIFIER_GLUE_ID, -1.0, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        }

        // Repeated hits refresh the five-second duration without stacking modifiers.
        glued_for = 100;
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void bonelesshorse$tickGlue(CallbackInfo ci){
        LivingEntity self = (LivingEntity) (Object) this;
        if(self.level().isClientSide() || glued_for <= 0){
            return;
        }

        if(--glued_for <= 0){
            AttributeInstance speed = this.getAttribute(Attributes.MOVEMENT_SPEED);
            if(speed != null) {
                speed.removeModifier(SPEED_MODIFIER_GLUE_ID);
            }
            AttributeInstance jump = this.getAttribute(Attributes.JUMP_STRENGTH);
            if(jump != null) {
                jump.removeModifier(JUMP_MODIFIER_GLUE_ID);
            }
        }
    }

    @Inject(method = "updateWalkAnimation", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$glueAnimation(float movement, CallbackInfo ci) {
        // The timer is server-only; movement speed modifiers also reach the client.
        AttributeInstance speed = this.getAttribute(Attributes.MOVEMENT_SPEED);
        boolean glued = speed != null && speed.hasModifier(SPEED_MODIFIER_GLUE_ID);
        LivingEntity self = (LivingEntity) (Object) this;
        ((FreezableWalkAnimation) self.walkAnimation).bonelesshorse$setFrozen(glued);
        if (glued) {
            // Keep the stride position and strength; resume vanilla updates on expiry.
            ci.cancel();
        }
    }

    @Inject(method = "lookAt", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$glueTurning(EntityAnchorArgument.Anchor anchor, Vec3 vec3, CallbackInfo ci){
        AttributeInstance speed = this.getAttribute(Attributes.MOVEMENT_SPEED);
        boolean glued = speed != null && speed.hasModifier(SPEED_MODIFIER_GLUE_ID);
        if(glued) {
            // Should stop the entity from rotating.
            // Mobs typically always look at the player they're following, now they stay frozen.
            ci.cancel();
        }
    }

    @Inject(method = "lerpHeadTo", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$glueTurningHead(float f, int i, CallbackInfo ci){
        AttributeInstance speed = this.getAttribute(Attributes.MOVEMENT_SPEED);
        boolean glued = speed != null && speed.hasModifier(SPEED_MODIFIER_GLUE_ID);
        if(glued) {
            // Should stop the entity from rotating.
            // Mobs typically always look at the player they're following, now they stay frozen.
            ci.cancel();
        }
    }
}
