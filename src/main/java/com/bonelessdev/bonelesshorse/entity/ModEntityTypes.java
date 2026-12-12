package com.bonelessdev.bonelesshorse.entity;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.entity.projectile.Glue;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, BonelessHorse.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<Glue>> GLUE = ENTITY_TYPES.register(
            "glue",
            id -> EntityType.Builder.<Glue>of(Glue::new, MobCategory.MISC)
                    .sized(0.5f, 0.5f)
                    .eyeHeight(0.13f)
                    .clientTrackingRange(4)
                    .updateInterval(20)
                    .build(id.toString()));
}
