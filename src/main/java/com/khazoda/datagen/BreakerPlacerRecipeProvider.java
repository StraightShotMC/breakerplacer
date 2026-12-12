package com.khazoda.datagen;

import com.khazoda.breakerplacer.registry.RegBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

public class BreakerPlacerRecipeProvider extends FabricRecipeProvider {
  public BreakerPlacerRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
    super(output, registriesFuture);


  }

  @Override
  protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
    return new RecipeProvider(recipes, advancements) {
      @Override
      public void buildRecipes() {
        shaped(RecipeCategory.REDSTONE, RegBlocks.BREAKER_BLOCK, 1)
                .pattern("CCC")
                .pattern("CBC")
                .pattern("CRC")
                .define('C', Items.COBBLESTONE)
                .define('B', Items.BLAZE_ROD)
                .define('R', Items.REDSTONE)
                .unlockedBy("has_blaze_rod", this.has(Items.BLAZE_ROD))
                .save(output);

        shaped(RecipeCategory.REDSTONE, RegBlocks.PLACER_BLOCK, 1)
                .pattern("CCC")
                .pattern("CBC")
                .pattern("CRC")
                .define('C', Items.COBBLESTONE)
                .define('B', Items.BREEZE_ROD)
                .define('R', Items.REDSTONE)
                .unlockedBy("has_breeze_rod", this.has(Items.BREEZE_ROD))
                .save(output);
      }
    };
  }

  @Override
  public String getName() {
    return "";
  }
}
