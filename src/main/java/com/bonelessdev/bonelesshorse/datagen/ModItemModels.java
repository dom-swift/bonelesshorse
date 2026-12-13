package com.bonelessdev.bonelesshorse.datagen;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.entity.projectile.Glue;
import com.bonelessdev.bonelesshorse.item.ModItems;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModels extends ItemModelProvider {
  public ModItemModels(PackOutput output, ExistingFileHelper existingFiles) {
    super(output, BonelessHorse.MODID, existingFiles);
  }

  @Override
  protected void registerModels() {
    basicItem(ModItems.GLUE.get());
    basicItem(ModItems.LIQUID_HORSE_BUCKET.get());
    basicItem(ModItems.HORSE_BOOTS.get());
    basicItem(ModItems.GLUE_BOOTS.get());
  }
}
