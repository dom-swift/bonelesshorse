package com.bonelessdev.bonelesshorse.datagen;

import com.bonelessdev.bonelesshorse.BonelessHorse;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = BonelessHorse.MODID)
public class ModDataGenerators {
  @SubscribeEvent
  public static void gatherData(GatherDataEvent event) {
    var generator = event.getGenerator();
    var output = generator.getPackOutput();

    generator.addProvider(
        event.includeClient(),
        new ModItemModels(output, event.getExistingFileHelper()));

    generator.addProvider(
        event.includeClient(),
        new ModSpriteSources(output, event.getLookupProvider(), event.getExistingFileHelper()));

    generator.addProvider(
        event.includeServer(),
        new ModRecipes(output, event.getLookupProvider()));
  }
}
