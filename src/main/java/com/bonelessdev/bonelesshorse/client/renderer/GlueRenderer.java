package com.bonelessdev.bonelesshorse.client.renderer;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.entity.projectile.Glue;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;

public class GlueRenderer extends EntityRenderer<Glue> {
    public static final ModelResourceLocation MODEL = ModelResourceLocation.standalone(
            ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "entity/glue_ball"));
    private final ItemRenderer itemRenderer;

    public GlueRenderer(EntityRendererProvider.Context context) {
        super(context);
        itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(Glue entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        // Render from the first frame, without the vanilla thrown-item proximity delay.
        float age = entity.tickCount + partialTicks;
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(age * 20.0F));
        poseStack.mulPose(Axis.XP.rotationDegrees(age * 12.0F));
        itemRenderer.render(entity.getItem(), ItemDisplayContext.NONE, false, poseStack, buffer,
                packedLight, OverlayTexture.NO_OVERLAY,
                itemRenderer.getItemModelShaper().getModelManager().getModel(MODEL));
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(Glue entity) {
        return TextureAtlas.LOCATION_BLOCKS;
    }
}
