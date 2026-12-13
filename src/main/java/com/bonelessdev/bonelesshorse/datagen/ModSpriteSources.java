package com.bonelessdev.bonelesshorse.datagen;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SpriteSourceProvider;

public class ModSpriteSources extends SpriteSourceProvider {
  public ModSpriteSources(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
      ExistingFileHelper existingFileHelper) {
    super(output, lookupProvider, BonelessHorse.MODID, existingFileHelper);
  }

  @Override
  protected void gather() {
    atlas(BLOCKS_ATLAS).addSource(new SingleFile(
        ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "entity/glue_ball"),
        Optional.empty()));
  }
}
