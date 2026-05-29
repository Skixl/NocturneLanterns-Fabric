package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Blocks;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;
import org.jspecify.annotations.NullMarked;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@NullMarked
public class ModRecipeProvider extends FabricRecipeProvider {

    public static final String WITH_DAYLIGHT_DETECTOR = "_with_daylight_detector";

    List<LanternRecipeEntry> recipes = List.of(
            new LanternRecipeEntry(Items.LANTERN, BlocksRegistry.NOCTURNE_LANTERN,
                    "nocturne_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Items.SOUL_LANTERN, BlocksRegistry.NOCTURNE_SOUL_LANTERN,
                    "nocturne_soul_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected(),
                    "nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed(),
                    "exposed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered(),
                    "weathered_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.oxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized(),
                    "oxidized_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.waxed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed(),
                    "waxed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.waxedExposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed(),
                    "waxed_exposed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.waxedWeathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered(),
                    "waxed_weathered_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERNS.waxedOxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized(),
                    "waxed_oxidized_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR)
    );

    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup registries, RecipeExporter exporter) {
        return new RecipeGenerator(registries, exporter) {
            @Override
            public void generate() {
                recipes.forEach(this::addNocturneLanternRecipe);

            }

            void addNocturneLanternRecipe(LanternRecipeEntry entry) {
                this.createShapeless(RecipeCategory.DECORATIONS, entry.output())
                        .input(entry.input())
                        .input(Items.DAYLIGHT_DETECTOR)
                        .criterion(hasItem(entry.input()), this.conditionsFromItem(entry.input()))
                        .offerTo(this.exporter, String.valueOf(Identifier.of(NocturneLanterns.MOD_ID, entry.idName())));
            }
        };
    }

    @Override
    public String getName() {
        return "NocturneLanternRecipeProvider";
    }
}
