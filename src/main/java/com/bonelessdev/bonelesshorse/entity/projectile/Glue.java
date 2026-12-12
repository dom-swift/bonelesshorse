package com.bonelessdev.bonelesshorse.entity.projectile;

import com.bonelessdev.bonelesshorse.entity.ModEntityTypes;
import com.bonelessdev.bonelesshorse.entity.Glueable;
import com.bonelessdev.bonelesshorse.item.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

import javax.annotation.Nullable;

public class Glue extends ThrowableItemProjectile {
    private static final EntityDataAccessor<Byte> ID_FLAGS = SynchedEntityData.defineId(Glue.class, EntityDataSerializers.BYTE);
    private ItemStack firedFromWeapon = null;

    public Glue(EntityType<? extends Glue> entityType, Level level) {
        super(entityType, level);
    }

    public Glue(Level level, LivingEntity livingEntity, ItemStack itemStack, @Nullable ItemStack itemStack2) {
        this(ModEntityTypes.GLUE.get(), level);
        setOwner(livingEntity);
        setPos(livingEntity.getX(), livingEntity.getEyeY() - 0.1, livingEntity.getZ());
    }

    public Glue(Level level, double d, double e, double f, ItemStack itemStack, @Nullable ItemStack itemStack2){
        this(ModEntityTypes.GLUE.get(), level);
        this.setCustomName((Component)itemStack.get(DataComponents.CUSTOM_NAME));
        Unit unit = itemStack.remove(DataComponents.INTANGIBLE_PROJECTILE);
        this.setPos(d, e, f);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.GLUE.get();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ID_FLAGS, (byte)0);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if(!level().isClientSide()){
            discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!level().isClientSide() && result.getEntity() instanceof LivingEntity entity) {
            ((Glueable) entity).bonelesshorse$applyGlue();
        }
    }
}
