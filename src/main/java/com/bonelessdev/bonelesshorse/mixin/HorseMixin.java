package com.bonelessdev.bonelesshorse.mixin;

import java.util.List;
import javax.annotation.Nullable;

import org.spongepowered.asm.mixin.Mixin;

import com.bonelessdev.bonelesshorse.BonelessHorse;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.IShearable;

@Mixin(Horse.class)
public abstract class HorseMixin implements IShearable {
  @Override
  public boolean isShearable(@Nullable Player player, ItemStack shears, Level level, BlockPos pos) {
    return true;
  }

  @Override
  public List<ItemStack> onSheared(@Nullable Player player, ItemStack shears, Level level, BlockPos pos) {
    if (!(level instanceof ServerLevel serverLevel))
      return List.of();

    Horse horse = (Horse) (Object) this;
    if (!horse.isAlive() || horse.isBaby())
      return List.of();

    horse.kill();
    if (horse.isAlive())
      return List.of();
    horse.remove(Entity.RemovalReason.KILLED);

    var ownerId = horse.getOwnerUUID();
    if (ownerId != null && level.getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES)) {
      var owner = serverLevel.getServer().getPlayerList().getPlayer(ownerId);

      if (owner != null) {
        var message = Component.empty()
            .append(horse.getDisplayName())
            .append(" got turned boneless");

        if (player != null) {
          message.append(" by ").append(player.getDisplayName());
        }

        owner.sendSystemMessage(message.append("."));
      }
    }

    level.setBlockAndUpdate(pos, BonelessHorse.LIQUID_HORSE.get().defaultBlockState());
    return List.of(new ItemStack(Items.BONE, level.getRandom().nextIntBetweenInclusive(5, 10)));
  }
}
