package com.bonelessdev.bonelesshorse.movement;

import com.bonelessdev.bonelesshorse.item.ModItems;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;

public final class HorseJump {
  public static final int COOLDOWN_TICKS = 10;
  public static final int MAX_CHARGE_TICKS = 90;

  private HorseJump() {}

  public static boolean canCharge(Player player) {
    return player.isAlive() && !player.isSpectator() && !player.isPassenger()
        && !player.getAbilities().flying && !player.isSleeping() && player.onGround()
        && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.HORSE_BOOTS.get())
        && !player.getCooldowns().isOnCooldown(ModItems.HORSE_BOOTS.get());
  }

  public static float chargeScale(int ticks) {
    if (ticks <= 0) return 0;
    return ticks < 10 ? ticks * 0.1f : 0.8f + 2.0f / (ticks - 9) * 0.1f;
  }

  public static float jumpPower(int ticks) {
    if (ticks <= 0) return 0;
    // Preserve the original boots' charge curve, including the long-hold bonus.
    return ticks >= MAX_CHARGE_TICKS ? 1.0f
        : 0.4f + 0.4f * (float) Math.floor(chargeScale(ticks) * 100.0f) / 90.0f;
  }
}
