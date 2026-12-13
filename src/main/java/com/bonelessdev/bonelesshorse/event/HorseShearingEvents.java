package com.bonelessdev.bonelesshorse.event;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID)
public class HorseShearingEvents {
  @SubscribeEvent
  public static void onHorseInteract(PlayerInteractEvent.EntityInteract event) {
    if (!(event.getTarget() instanceof Horse horse))
      return;

    ItemStack stack = event.getItemStack();
    if (!stack.is(Items.SHEARS))
      return;

    // Let the shears call the horse mixin's isShearable and onSheared.
    stack.interactLivingEntity(event.getEntity(), horse, event.getHand());

    // Claim this click so the horse doesn't also try to mount the player.
    event.setCancellationResult(
        InteractionResult.sidedSuccess(horse.level().isClientSide()));
    event.setCanceled(true);
  }
}
