package com.bonelessdev.bonelesshorse.item.custom;

import com.bonelessdev.bonelesshorse.client.model.GlueGunModel;
import com.bonelessdev.bonelesshorse.entity.projectile.Glue;
import com.bonelessdev.bonelesshorse.item.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.renderer.GeoItemRenderer;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class GlueGunItem extends ProjectileWeaponItem implements GeoItem {
    private AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);
    private static final RawAnimation SHOOT = RawAnimation.begin().thenPlay("shoot");

    public GlueGunItem(Properties properties) {
        super(properties);
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    @Override
    public @NotNull Predicate<ItemStack> getAllSupportedProjectiles() {
        return itemStack -> itemStack.is(ModItems.GLUE);
    }

    @Override
    protected Projectile createProjectile(Level level, LivingEntity shooter, ItemStack weapon, ItemStack ammo, boolean isCrit) {
        GlueItem glueItem = ammo.getItem() instanceof GlueItem glue ? glue : (GlueItem)ModItems.GLUE.get();
        Glue glue = glueItem.createGlue(level, glueItem.getDefaultInstance(), shooter, ammo);

        return glue;
    }

    @Override
    public int getDefaultProjectileRange() {
        return 10;
    }

    @Override
    protected void shootProjectile(LivingEntity livingEntity, Projectile projectile, int i, float v, float v1, float v2, @Nullable LivingEntity livingEntity1) {
        projectile.shootFromRotation(livingEntity, livingEntity.getXRot(), livingEntity.getYRot() + v2, 0.0f, v, v1);
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private final GeoItemRenderer<GlueGunItem> renderer = new GeoItemRenderer<>(new GlueGunModel());

            @Override
            public GeoItemRenderer<GlueGunItem> getGeoItemRenderer() {
                return renderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, state -> PlayState.STOP).triggerableAnim("shoot", SHOOT));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);

        if(level instanceof ServerLevel serverLevel){

            ItemStack projectile = player.getProjectile(stack);

            if(projectile.isEmpty()){
                player.displayClientMessage(
                        Component.literal("No ammo to fire glue gun"), true
                );
            } else {

                player.displayClientMessage(
                        Component.literal("Glue gun fired"), true
                );

                triggerAnim(
                        player,
                        GeoItem.getOrAssignId(stack, serverLevel),
                        "controller",
                        "shoot"
                );

                List<ItemStack> list = draw(stack, projectile, player);
                if(!list.isEmpty()){
                    this.shoot(serverLevel, player, player.getUsedItemHand(), stack, list, 1.5f, 1.0f, false, null);
                }

                player.getCooldowns()
                        .addCooldown(this, 20);

                stack.hurtAndBreak(1, player, LivingEntity.getSlotForHand(usedHand));

                player.awardStat(Stats.ITEM_USED.get(this));
            }
        }

        return InteractionResultHolder.consume(stack);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged || !oldStack.is(newStack.getItem());
    }
}
