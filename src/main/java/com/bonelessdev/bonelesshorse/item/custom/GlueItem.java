package com.bonelessdev.bonelesshorse.item.custom;

import com.bonelessdev.bonelesshorse.entity.projectile.Glue;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public class GlueItem extends Item implements ProjectileItem {
    public GlueItem(Properties properties) {
        super(properties);
    }

    public Glue createGlue(Level level, ItemStack itemStack, LivingEntity livingEntity, @Nullable ItemStack itemStack2) {
        return new Glue(level, livingEntity, itemStack.copyWithCount(1), itemStack2);
    }

    @Override
    public Projectile asProjectile(Level level, Position position, ItemStack itemStack, Direction direction) {
        Glue glue = new Glue(level, position.x(), position.y(), position.z(), itemStack.copyWithCount(1), null);
        return glue;
    }
}
