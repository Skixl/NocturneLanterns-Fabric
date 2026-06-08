package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public static final String WITH_DAYLIGHT_DETECTOR = "_with_daylight_detector";

    List<LanternRecipeEntry> recipes = List.of(
            new LanternRecipeEntry(Items.LANTERN, BlocksRegistry.NOCTURNE_LANTERN,
                    "nocturne_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Items.SOUL_LANTERN, BlocksRegistry.NOCTURNE_SOUL_LANTERN,
                    "nocturne_soul_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected(),
                    "nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed(),
                    "exposed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered(),
                    "weathered_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.oxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized(),
                    "oxidized_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed(),
                    "waxed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxedExposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed(),
                    "waxed_exposed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxedWeathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered(),
                    "waxed_weathered_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxedOxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized(),
                    "waxed_oxidized_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR)
    );

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
        return new RecipeProvider(provider, recipeOutput) {
            @Override
            public void buildRecipes() {
                recipes.forEach(this::addNocturneLanternRecipe);
            }

            void addNocturneLanternRecipe(LanternRecipeEntry entry) {
                shapeless(RecipeCategory.DECORATIONS, entry.output())
                        .requires(entry.input())
                        .requires(Items.DAYLIGHT_DETECTOR)
                        .unlockedBy(getHasName(entry.input()), has(entry.input()))
                        .save(recipeOutput, String.valueOf(Identifier.tryBuild(NocturneLanterns.MOD_ID, entry.idName())));
            }
        };
    }

    @Override
    public String getName() {
        return "NocturneLanternRecipeProvider";
    }
}
