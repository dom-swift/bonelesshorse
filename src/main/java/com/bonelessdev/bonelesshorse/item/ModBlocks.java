package com.bonelessdev.bonelesshorse.item;

import com.bonelessdev.bonelesshorse.BonelessHorse;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(BonelessHorse.MODID);

  public static final DeferredBlock<LiquidBlock> LIQUID_HORSE = BLOCKS.register("liquid_horse",
      () -> new LiquidBlock(ModFluids.HORSE_SOURCE.get(),
          BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_BROWN)));
}
