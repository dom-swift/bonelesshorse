package com.bonelessdev.bonelesshorse;

import com.bonelessdev.bonelesshorse.entity.ModEntityTypes;
import com.bonelessdev.bonelesshorse.client.renderer.GlueRenderer;
import com.bonelessdev.bonelesshorse.item.ModFluidTypes;
import com.bonelessdev.bonelesshorse.item.ModFluids;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID, value = Dist.CLIENT)
public class BonelessHorseClient {
  @SubscribeEvent
  static void registerClientExtensions(RegisterClientExtensionsEvent event) {
    event.registerFluidType(new IClientFluidTypeExtensions() {
      @Override
      public ResourceLocation getStillTexture() {
        return ResourceLocation.withDefaultNamespace("block/water_still");
      }

      @Override
      public ResourceLocation getFlowingTexture() {
        return ResourceLocation.withDefaultNamespace("block/water_flow");
      }

      @Override
      public int getTintColor() {
        return 0xFF79503A; // ARGB brown; the water textures supply transparency.
      }
    }, ModFluidTypes.HORSE_FLUID_TYPE.get());
  }

  @SubscribeEvent
  static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
    event.registerEntityRenderer(ModEntityTypes.GLUE.get(), GlueRenderer::new);
  }

  @SubscribeEvent
  static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
    event.register(GlueRenderer.MODEL);
  }

  @SubscribeEvent
  static void onClientSetup(FMLClientSetupEvent event) {
    event.enqueueWork(() -> {
      ItemBlockRenderTypes.setRenderLayer(ModFluids.HORSE_SOURCE.get(), RenderType.translucent());
      ItemBlockRenderTypes.setRenderLayer(ModFluids.HORSE_FLOWING.get(), RenderType.translucent());
    });
  }
}
