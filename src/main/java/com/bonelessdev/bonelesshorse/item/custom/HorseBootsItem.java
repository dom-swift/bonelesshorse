package com.bonelessdev.bonelesshorse.item.custom;

import com.bonelessdev.bonelesshorse.BonelessHorse;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class HorseBootsItem extends ArmorItem {
  public HorseBootsItem(Holder<ArmorMaterial> material, Properties properties) {
    super(material, ArmorItem.Type.BOOTS, properties);
  }

  @Override
  public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
    return super.getDefaultAttributeModifiers(stack)
        .withModifierAdded(Attributes.MOVEMENT_SPEED,
            new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "boots_speed"),
                0.3,
                AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
            EquipmentSlotGroup.FEET)
        .withModifierAdded(Attributes.STEP_HEIGHT,
            new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "boots_step_height"),
                1.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
            EquipmentSlotGroup.FEET)
        .withModifierAdded(Attributes.SAFE_FALL_DISTANCE,
            new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "boots_safe_fall_distance"),
                1.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
            EquipmentSlotGroup.FEET)
        .withModifierAdded(Attributes.JUMP_STRENGTH,
            new AttributeModifier(
                ResourceLocation.fromNamespaceAndPath(BonelessHorse.MODID, "boots_jump_stength"),
                -1.0,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL),
            EquipmentSlotGroup.FEET);

  }
}
