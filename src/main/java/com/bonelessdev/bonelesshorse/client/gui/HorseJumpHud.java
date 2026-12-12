package com.bonelessdev.bonelesshorse.client.gui;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.client.movement.HorseJumpController;
import com.bonelessdev.bonelesshorse.item.ModItems;
import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID, value = Dist.CLIENT)
public class HorseJumpHud {
  private static final ResourceLocation JUMP_BAR_BACKGROUND_SPRITE = ResourceLocation
      .withDefaultNamespace("hud/jump_bar_background");
  private static final ResourceLocation JUMP_BAR_COOLDOWN_SPRITE = ResourceLocation
      .withDefaultNamespace("hud/jump_bar_cooldown");
  private static final ResourceLocation JUMP_BAR_PROGRESS_SPRITE = ResourceLocation
      .withDefaultNamespace("hud/jump_bar_progress");

  @SubscribeEvent
  public static void register(RegisterGuiLayersEvent event) {
    event.registerAboveAll(ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "horse_boots_jump_bar"),
        HorseJumpHud::render);
  }

  public static void render(GuiGraphics graphics, DeltaTracker delta) {

    var minecraft = Minecraft.getInstance();
    if (minecraft.player == null || minecraft.options.hideGui || minecraft.player.isSpectator()
        || minecraft.player.isPassenger()
        || !minecraft.player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.HORSE_BOOTS.get()))
      return;

    float scale = HorseJumpController.getJumpScale();

    int i = graphics.guiWidth() / 2 - 91;
    int j = 182;
    int k = (int) (scale * 183.0f);
    int l = graphics.guiHeight() - 29;
    RenderSystem.enableBlend();
    graphics.blitSprite(JUMP_BAR_BACKGROUND_SPRITE, i, l, j, 5);
    if (HorseJumpController.isOnCooldown()) {
      graphics.blitSprite(JUMP_BAR_COOLDOWN_SPRITE, i, l, j, 5);
    } else if (k > 0) {
      graphics.blitSprite(JUMP_BAR_PROGRESS_SPRITE, j, 5, 0, 0, i, l, k, 5);
    }

    RenderSystem.disableBlend();

  }

}
