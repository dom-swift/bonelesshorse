package com.bonelessdev.bonelesshorse.datagen;

import java.util.concurrent.CompletableFuture;

import com.bonelessdev.bonelesshorse.item.ModItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class ModRecipes extends RecipeProvider {
    public ModRecipes(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Items.HORSE_SPAWN_EGG)
                .pattern("bbb")
                .pattern("blb")
                .pattern("bbb")
                .define('b', Items.BONE)
                .define('l', ModItems.LIQUID_HORSE_BUCKET)
                .unlockedBy("has_liquid_horse", has(ModItems.LIQUID_HORSE_BUCKET))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.HORSE_BOOTS.get())
                .pattern("blb")
                .pattern("b b")
                .define('b', Items.BONE)
                .define('l', ModItems.LIQUID_HORSE_BUCKET)
                .unlockedBy("has_liquid_horse", has(ModItems.LIQUID_HORSE_BUCKET))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GLUE_BOOTS.get())
                .pattern("g g")
                .pattern("g g")
                .define('g', ModItems.GLUE)
                .unlockedBy("has_glue", has(ModItems.GLUE))
                .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.GLUE_GUN.get())
                .pattern("dgg")
                .pattern("l  ")
                .define('d', Items.DISPENSER)
                .define('g', ModItems.GLUE)
                .define('l', Items.LEVER)
                .unlockedBy("has_glue", has(ModItems.GLUE))
                .save(output);


        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(Items.HORSE_SPAWN_EGG), RecipeCategory.MISC,
                        new ItemStack(ModItems.GLUE.get(), 5),
                        0.3f,
                        15 * 20)
                .unlockedBy("has_liquid_horse", has(ModItems.LIQUID_HORSE_BUCKET))
                .save(output);
    }
}
