package com.bonelessdev.bonelesshorse.client.model;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.item.custom.GlueGunItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class GlueGunModel extends GeoModel<GlueGunItem> {
    private static final ResourceLocation MODEL = ResourceLocation.fromNamespaceAndPath(
            BonelessHorse.MODID, "geo/glue_gun.geo.json");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            BonelessHorse.MODID, "textures/item/glue_gun_texture.png");
    private static final ResourceLocation ANIMATION = ResourceLocation.fromNamespaceAndPath(
            BonelessHorse.MODID, "animations/glue_gun_shoot.animation.json");

    @Override
    public ResourceLocation getModelResource(GlueGunItem item) {
        return MODEL;
    }

    @Override
    public ResourceLocation getTextureResource(GlueGunItem item) {
        return TEXTURE;
    }

    @Override
    public ResourceLocation getAnimationResource(GlueGunItem item) {
        return ANIMATION;
    }
}
