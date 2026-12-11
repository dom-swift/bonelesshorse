package com.bonelessdev.bonelesshorse.item;

import java.util.function.Supplier;

import com.bonelessdev.bonelesshorse.BonelessHorse;
import com.bonelessdev.bonelesshorse.item.custom.HorseBootsItem;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BonelessHorse.MODID);

  public static final DeferredItem<BucketItem> LIQUID_HORSE_BUCKET = ITEMS.register("liquid_horse_bucket",
      () -> new BucketItem(
          BonelessHorse.HORSE_SOURCE.get(),
          new Item.Properties()
              .craftRemainder(Items.BUCKET)
              .stacksTo(1)));

  public static final Supplier<ArmorItem> HORSE_BOOTS = ITEMS.register("horse_boots",
      () -> new HorseBootsItem(ModArmorMaterials.HORSE_ARMOR_MATERIAL,
          new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(16))));

}
