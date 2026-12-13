package com.bonelessdev.bonelesshorse.event;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.entity.FreezableWalkAnimation;
import com.bonelessdev.bonelesshorse.entity.Glueable;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID)
public class GlueEvents {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Pre event) {
        if (!(event.getEntity() instanceof LivingEntity entity)) {
            return;
        }
        if (freezeTick(entity)) {
            event.setCanceled(true);
        }
    }

    /** Also used by rideTick, which bypasses EntityTickEvent in Minecraft 1.21.1. */
    public static boolean freezeTick(LivingEntity entity) {
        Glueable glueable = (Glueable) entity;
        boolean glued = glueable.bonelesshorse$isGlued();
        // Normal animation updates do not run while the entity tick is cancelled.
        ((FreezableWalkAnimation) entity.walkAnimation).bonelesshorse$setFrozen(glued && entity.isAlive());
        if (!glued) {
            return false;
        }

        // Allow death processing and removal to finish normally.
        glueable.bonelesshorse$tickGlue();
        return entity.isAlive();
    }
}
