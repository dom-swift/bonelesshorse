package com.bonelessdev.bonelesshorse.item;

import java.util.function.Supplier;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.item.custom.GlueGunItem;
import com.bonelessdev.bonelesshorse.item.custom.GlueItem;
import com.bonelessdev.bonelesshorse.item.custom.HorseBootsItem;
import com.bonelessdev.bonelesshorse.item.custom.GlueBootsItem;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BonelessHorse.MODID);

  public static final DeferredItem<GlueItem> GLUE = ITEMS.register("glue", () -> new GlueItem(new Item.Properties()));

  public static final DeferredItem<GlueGunItem> GLUE_GUN = ITEMS.register("glue_gun", () -> new GlueGunItem(new Item.Properties().durability(250)));

  public static final DeferredItem<BucketItem> LIQUID_HORSE_BUCKET = ITEMS.register("liquid_horse_bucket",
      () -> new BucketItem(
          ModFluids.HORSE_SOURCE.get(),
          new Item.Properties()
              .craftRemainder(Items.BUCKET)
              .stacksTo(1)));

  public static final Supplier<ArmorItem> HORSE_BOOTS = ITEMS.register("horse_boots",
      () -> new HorseBootsItem(ModArmorMaterials.HORSE_ARMOR_MATERIAL,
          new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(16))));

  public static final Supplier<ArmorItem> GLUE_BOOTS = ITEMS.register("glue_boots",
      () -> new GlueBootsItem(ModArmorMaterials.GLUE_ARMOR_MATERIAL,
          new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(25))));

}
