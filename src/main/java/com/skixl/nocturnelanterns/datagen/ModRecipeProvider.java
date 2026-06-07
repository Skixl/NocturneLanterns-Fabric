package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        ShapelessRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, BlocksRegistry.NOCTURNE_LANTERN)
                .input(Items.LANTERN)
                .input(Items.DAYLIGHT_DETECTOR)
                .criterion(hasItem(Items.LANTERN), conditionsFromItem(Items.LANTERN))
                .offerTo(exporter, "nocturne_lantern_with_daylight_detector");

        ShapelessRecipeJsonBuilder.create(RecipeCategory.DECORATIONS, BlocksRegistry.NOCTURNE_SOUL_LANTERN)
                .input(Items.SOUL_LANTERN)
                .input(Items.DAYLIGHT_DETECTOR)
                .criterion(hasItem(Items.SOUL_LANTERN), conditionsFromItem(Items.SOUL_LANTERN))
                .offerTo(exporter, "nocturne_soul_lantern_with_daylight_detector");
    }
}
