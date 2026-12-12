package com.bonelessdev.bonelesshorse.movement;

import java.util.HashMap;
import java.util.Map;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.item.ModItems;
import com.bonelessdev.bonelesshorse.network.HorseJumpPayload.Action;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID)
public final class HorseJumpService {
  // Only accessed on the logical server thread. Player instances do not survive respawns.
  private static final Map<ServerPlayer, Long> CHARGES = new HashMap<>();

  private HorseJumpService() {}

  public static void handle(ServerPlayer player, Action action) {
    if (action == Action.CANCEL || !HorseJump.canCharge(player)) {
      CHARGES.remove(player);
      return;
    }

    long now = player.serverLevel().getGameTime();
    if (action == Action.START) {
      CHARGES.putIfAbsent(player, now);
      return;
    }

    Long started = CHARGES.remove(player);
    if (started == null) return;

    // A quick tap can arrive in the same server tick as START; give it minimum charge.
    int ticks = (int) Math.min(HorseJump.MAX_CHARGE_TICKS, Math.max(1, now - started));

    float currentFactor = player.level().getBlockState(player.blockPosition()).getBlock().getJumpFactor();
    float belowFactor = player.level().getBlockState(player.getBlockPosBelowThatAffectsMyMovement())
        .getBlock().getJumpFactor();
    double power = HorseJump.jumpPower(ticks) * (currentFactor == 1 ? belowFactor : currentFactor);
    Vec3 velocity = player.getDeltaMovement();
    player.setDeltaMovement(velocity.x, power, velocity.z);
    // Vanilla entity tracking sends this velocity to the player AND tracking clients.
    player.hurtMarked = true;
    player.getCooldowns().addCooldown(ModItems.HORSE_BOOTS.get(), HorseJump.COOLDOWN_TICKS);
  }

  @SubscribeEvent
  public static void onPlayerTick(PlayerTickEvent.Post event) {
    if (event.getEntity() instanceof ServerPlayer player && CHARGES.containsKey(player)
        && !HorseJump.canCharge(player)) {
      CHARGES.remove(player);
    }
  }

  @SubscribeEvent
  public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
    CHARGES.remove(event.getEntity());
  }

  @SubscribeEvent
  public static void onClone(PlayerEvent.Clone event) {
    CHARGES.remove(event.getOriginal());
  }

  @SubscribeEvent
  public static void onDimensionChange(PlayerEvent.PlayerChangedDimensionEvent event) {
    CHARGES.remove(event.getEntity());
  }

  @SubscribeEvent
  public static void onServerStopped(ServerStoppedEvent event) {
    CHARGES.clear();
  }
}
