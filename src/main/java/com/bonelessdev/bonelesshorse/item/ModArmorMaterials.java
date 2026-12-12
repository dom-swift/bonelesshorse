package com.bonelessdev.bonelesshorse.item;

import java.util.EnumMap;
import java.util.List;

import com.bonelessdev.bonelesshorse.BonelessHorse;

import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModArmorMaterials {

  public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister
      .create(Registries.ARMOR_MATERIAL, BonelessHorse.MODID);

  public static final Holder<ArmorMaterial> HORSE_ARMOR_MATERIAL = ARMOR_MATERIALS.register("horse",
      () -> new ArmorMaterial(Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 2);
      }), 20, SoundEvents.ARMOR_EQUIP_LEATHER, () -> Ingredient.of(Tags.Items.LEATHERS),
          List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "horse"))),
          0, 0));

  public static final Holder<ArmorMaterial> GLUE_ARMOR_MATERIAL = ARMOR_MATERIALS.register("glue",
      () -> new ArmorMaterial(Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
        map.put(ArmorItem.Type.BOOTS, 2);
      }), 15, SoundEvents.ARMOR_EQUIP_LEATHER, () -> Ingredient.of(ModItems.GLUE),
          List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "glue"))),
          0, 100));
}
