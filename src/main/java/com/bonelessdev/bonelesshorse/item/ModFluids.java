package com.bonelessdev.bonelesshorse.item;

import com.bonelessdev.bonelesshorse.BonelessHorse;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFluids {
  public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, BonelessHorse.MODID);

  private static BaseFlowingFluid.Properties horseFluidProperties() {
    return new BaseFlowingFluid.Properties(ModFluidTypes.HORSE_FLUID_TYPE, HORSE_SOURCE, HORSE_FLOWING)
        .bucket(ModItems.LIQUID_HORSE_BUCKET)
        .block(ModBlocks.LIQUID_HORSE)
        .tickRate(20) // Update delay in ticks; smaller values spread faster.
        .levelDecreasePerBlock(3) // 1 reaches 7 blocks on flat ground; 2 reaches 3.
        .slopeFindDistance(0) // Search distance for a downward route, not spread radius.
        .explosionResistance(100.0F);
  }

  public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> HORSE_SOURCE = FLUIDS.register("liquid_horse",
      () -> new BaseFlowingFluid.Source(horseFluidProperties()));
  public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> HORSE_FLOWING = FLUIDS
      .register("flowing_liquid_horse", () -> new BaseFlowingFluid.Flowing(horseFluidProperties()));
}
