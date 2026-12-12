package com.bonelessdev.bonelesshorse.client.movement;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.item.ModItems;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.MovementInputUpdateEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID, value = Dist.CLIENT)
public class HorseJumpController {
  private static float pendingJumpScale = 0;
  private static float jumpRidingScale = 0;
  private static int jumpTicks = 0;
  private static boolean preparingJump = false;
  private static int cooldown = 0;

  public static float getJumpScale() {
    return jumpRidingScale;
  }

  public static int getCooldown() {
    return cooldown;
  }

  @SubscribeEvent
  public static void onMovementInput(MovementInputUpdateEvent event) {
    Player player = event.getEntity();

    if (cooldown > 0) {
      cooldown--;
      return;
    }

    if (!player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.HORSE_BOOTS.get()) || !player.onGround()) {
      jumpTicks = 0;
      pendingJumpScale = 0;
      jumpRidingScale = 0;
      return;
    }

    if (event.getInput().jumping) {
      preparingJump = true;
      jumpTicks++;

      if (jumpTicks < 10) {
        jumpRidingScale = jumpTicks * 0.1f;
      } else {
        jumpRidingScale = 0.8f + 2.0f / (jumpTicks - 9) * 0.1f;
      }

      if (jumpTicks >= 90) {
        pendingJumpScale = 1.0f;
      } else {
        pendingJumpScale = 0.4f + 0.4f * (Mth.floor(jumpRidingScale * 100.0f)) / 90.0f;
      }
    } else if (preparingJump) {
      executeJump(player);
      pendingJumpScale = 0.0f;
      jumpRidingScale = 0.0f;
      jumpTicks = 0;
      preparingJump = false;
      cooldown = 10;
    }
  }

  private static void executeJump(Player player) {
    if (pendingJumpScale <= 0.0f)
      return;
    float f = player.level().getBlockState(player.blockPosition()).getBlock().getJumpFactor();
    float g = player.level().getBlockState(player.getBlockPosBelowThatAffectsMyMovement()).getBlock().getJumpFactor();
    float blockJumpFactor = f == 1 ? g : f;
    double power = pendingJumpScale * blockJumpFactor;
    Vec3 vec32 = player.getDeltaMovement();
    player.setDeltaMovement(vec32.x, power, vec32.z);
  }
}
