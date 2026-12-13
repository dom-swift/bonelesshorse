package com.bonelessdev.bonelesshorse.mixin;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.entity.Glueable;
import com.bonelessdev.bonelesshorse.entity.FreezableWalkAnimation;
import com.bonelessdev.bonelesshorse.event.GlueEvents;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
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
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import javax.annotation.Nullable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin implements Glueable {
    @Unique
    private static final ResourceLocation SPEED_MODIFIER_GLUE_ID = ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "glue");
    @Unique
    private static final ResourceLocation JUMP_MODIFIER_GLUE_ID = ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "glue");
    @Unique
    private static final EntityDataAccessor<Boolean> BONELESSHORSE_GLUED =
            SynchedEntityData.defineId(LivingEntity.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private int glued_for = 0;

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void bonelesshorse$defineGlueData(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(BONELESSHORSE_GLUED, false);
    }

    @Override
    public boolean bonelesshorse$isGlued() {
        return ((LivingEntity) (Object) this).getEntityData().get(BONELESSHORSE_GLUED);
    }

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
        self.getEntityData().set(BONELESSHORSE_GLUED, true);
    }

    @Override
    public void bonelesshorse$tickGlue(){
        LivingEntity self = (LivingEntity) (Object) this;
        if(self.level().isClientSide() || glued_for <= 0){
            return;
        }

        if(--glued_for <= 0){
            self.getEntityData().set(BONELESSHORSE_GLUED, false);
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
        boolean glued = bonelesshorse$isGlued();
        LivingEntity self = (LivingEntity) (Object) this;
        ((FreezableWalkAnimation) self.walkAnimation).bonelesshorse$setFrozen(glued);
        if (glued) {
            // Keep the stride position and strength; resume vanilla updates on expiry.
            ci.cancel();
        }
    }

    @Inject(method = "rideTick", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$freezePassenger(CallbackInfo ci) {
        if (GlueEvents.freezeTick((LivingEntity) (Object) this)) {
            ci.cancel();
        }
    }

    @Inject(method = "lookAt", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$glueTurning(EntityAnchorArgument.Anchor anchor, Vec3 vec3, CallbackInfo ci){
        boolean glued = bonelesshorse$isGlued();
        if(glued) {
            // Should stop the entity from rotating.
            // Mobs typically always look at the player they're following, now they stay frozen.
            ci.cancel();
        }
    }

    @Inject(method = "lerpHeadTo", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$glueTurningHead(float f, int i, CallbackInfo ci){
        boolean glued = bonelesshorse$isGlued();
        if(glued) {
            // Should stop the entity from rotating.
            // Mobs typically always look at the player they're following, now they stay frozen.
            ci.cancel();
        }
    }

    @Inject(method = "isInvulnerableTo", at = @At("HEAD"), cancellable = true)
    private void bonelesshorse$glueinvulnerable(DamageSource source, CallbackInfoReturnable<Boolean> cir){
        // Glued enemies can't be hurt hehe
        if(bonelesshorse$isGlued()){
            cir.setReturnValue(true);
        }
    }
}
