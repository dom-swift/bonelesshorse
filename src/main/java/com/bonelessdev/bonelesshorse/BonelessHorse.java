package com.bonelessdev.bonelesshorse;

import com.bonelessdev.bonelesshorse.entity.ModEntityTypes;
import com.bonelessdev.bonelesshorse.item.ModArmorMaterials;
import com.bonelessdev.bonelesshorse.item.ModBlocks;
import com.bonelessdev.bonelesshorse.item.ModFluidTypes;
import com.bonelessdev.bonelesshorse.item.ModFluids;
import com.bonelessdev.bonelesshorse.item.ModItems;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(BonelessHorse.MODID)
public class BonelessHorse {
  public static final String MODID = "bonelesshorse";

  public BonelessHorse(IEventBus modEventBus) {
    ModFluidTypes.FLUID_TYPES.register(modEventBus);
    ModFluids.FLUIDS.register(modEventBus);
    ModArmorMaterials.ARMOR_MATERIALS.register(modEventBus);
    ModEntityTypes.ENTITY_TYPES.register(modEventBus);
    ModItems.ITEMS.register(modEventBus);
    ModBlocks.BLOCKS.register(modEventBus);
  }
}
