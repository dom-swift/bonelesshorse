package com.bonelessdev.bonelesshorse.item;

import com.bonelessdev.bonelesshorse.BonelessHorse;

import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModFluidTypes {
  public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister
      .create(NeoForgeRegistries.Keys.FLUID_TYPES, BonelessHorse.MODID);

  public static final DeferredHolder<FluidType, FluidType> HORSE_FLUID_TYPE = FLUID_TYPES.register("liquid_horse",
      () -> new FluidType(FluidType.Properties.create()
          .canSwim(true).canDrown(true).canExtinguish(true).supportsBoating(true)
          .canConvertToSource(false)));
}
