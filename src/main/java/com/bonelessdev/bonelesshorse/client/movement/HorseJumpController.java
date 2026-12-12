package com.bonelessdev.bonelesshorse.client.movement;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.item.ModItems;
import com.bonelessdev.bonelesshorse.movement.HorseJump;
import com.bonelessdev.bonelesshorse.network.HorseJumpPayload;
import com.bonelessdev.bonelesshorse.network.HorseJumpPayload.Action;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = BonelessHorse.MODID, value = Dist.CLIENT)
public class HorseJumpController {
  private static int jumpTicks;
  private static boolean preparingJump;

  public static float getJumpScale() {
    return HorseJump.chargeScale(jumpTicks);
  }

  public static boolean isOnCooldown() {
    Player player = Minecraft.getInstance().player;
    return player != null && player.getCooldowns().isOnCooldown(ModItems.HORSE_BOOTS.get());
  }

  @SubscribeEvent
  public static void onMovementInput(MovementInputUpdateEvent event) {
    Player player = event.getEntity();
    if (!HorseJump.canCharge(player)) {
      if (preparingJump) send(Action.CANCEL);
      reset();
      return;
    }

    // Leave vanilla input intact for swimming and creative flight toggling.
    // The boots' jump-strength attribute already suppresses ordinary ground jumps.
    if (event.getInput().jumping) {
      if (!preparingJump) {
        send(Action.START);
        preparingJump = true;
      }
      jumpTicks = Math.min(jumpTicks + 1, HorseJump.MAX_CHARGE_TICKS);
    } else if (preparingJump) {
      send(Action.RELEASE);
      reset();
      // Immediate HUD feedback; the server's item-cooldown packet supplies authoritative timing.
      player.getCooldowns().addCooldown(ModItems.HORSE_BOOTS.get(), HorseJump.COOLDOWN_TICKS);
    }
  }

  @SubscribeEvent
  public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
    reset();
  }

  @SubscribeEvent
  public static void onClone(ClientPlayerNetworkEvent.Clone event) {
    reset();
  }

  private static void send(Action action) {
    PacketDistributor.sendToServer(new HorseJumpPayload(action));
  }

  private static void reset() {
    jumpTicks = 0;
    preparingJump = false;
  }
}
