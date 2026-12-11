package com.bonelessdev.bonelesshorse;

import com.bonelessdev.bonelesshorse.item.ModArmorMaterials;
import com.bonelessdev.bonelesshorse.item.ModItems;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(BonelessHorse.MODID)
public class BonelessHorse {
  public static final String MODID = "bonelesshorse";
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);

  public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister
      .create(NeoForgeRegistries.Keys.FLUID_TYPES, MODID);
  public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, MODID);

  public static final DeferredHolder<FluidType, FluidType> HORSE_FLUID_TYPE = FLUID_TYPES.register("liquid_horse",
      () -> new FluidType(FluidType.Properties.create()
          .canSwim(true).canDrown(true).canExtinguish(true).supportsBoating(true)
          .canConvertToSource(false)));

  public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> HORSE_SOURCE = FLUIDS.register("liquid_horse",
      () -> new BaseFlowingFluid.Source(horseFluidProperties()));
  public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> HORSE_FLOWING = FLUIDS
      .register("flowing_liquid_horse", () -> new BaseFlowingFluid.Flowing(horseFluidProperties()));

  public static final DeferredBlock<LiquidBlock> LIQUID_HORSE = BLOCKS.register("liquid_horse",
      () -> new LiquidBlock(HORSE_SOURCE.get(),
          BlockBehaviour.Properties.ofFullCopy(Blocks.WATER).mapColor(MapColor.COLOR_BROWN)));

  private static BaseFlowingFluid.Properties horseFluidProperties() {
    return new BaseFlowingFluid.Properties(HORSE_FLUID_TYPE, HORSE_SOURCE, HORSE_FLOWING)
        .bucket(ModItems.LIQUID_HORSE_BUCKET)
        .block(LIQUID_HORSE)
        .tickRate(20) // Update delay in ticks; smaller values spread faster.
        .levelDecreasePerBlock(3) // 1 reaches 7 blocks on flat ground; 2 reaches 3.
        .slopeFindDistance(0) // Search distance for a downward route, not spread radius.
        .explosionResistance(100.0F);
  }

  public BonelessHorse(IEventBus modEventBus) {
    BLOCKS.register(modEventBus);
    FLUID_TYPES.register(modEventBus);
    FLUIDS.register(modEventBus);
    ModArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
    ModItems.ITEMS.register(modEventBus);
  }
}
