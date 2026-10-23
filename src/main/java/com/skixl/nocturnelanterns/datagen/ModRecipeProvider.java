package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {

    public static final String WITH_DAYLIGHT_DETECTOR = "_with_daylight_detector";

    List<LanternRecipeEntry> recipes = List.of(
            new LanternRecipeEntry(Items.LANTERN, BlocksRegistry.NOCTURNE_LANTERN,
                    "nocturne_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Items.SOUL_LANTERN, BlocksRegistry.NOCTURNE_SOUL_LANTERN,
                    "nocturne_soul_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.weathering().unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().unaffected(),
                    "nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.weathering().exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().exposed(),
                    "exposed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.weathering().weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().weathered(),
                    "weathered_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.weathering().oxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().oxidized(),
                    "oxidized_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxed().unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().unaffected(),
                    "waxed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxed().exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().exposed(),
                    "waxed_exposed_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxed().weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().weathered(),
                    "waxed_weathered_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR),

            new LanternRecipeEntry(Blocks.COPPER_LANTERN.waxed().oxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().oxidized(),
                    "waxed_oxidized_nocturne_copper_lantern" + WITH_DAYLIGHT_DETECTOR)
    );

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected @NotNull RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipeContext, BootstrapContext<Advancement> advancementContext) {
        return new RecipeProvider(recipeContext, advancementContext) {
            @Override
            public void buildRecipes() {
                recipes.forEach(this::addNocturneLanternRecipe);
            }

            void addNocturneLanternRecipe(LanternRecipeEntry entry) {
                shapeless(RecipeCategory.DECORATIONS, entry.output())
                        .requires(entry.input())
                        .requires(Items.DAYLIGHT_DETECTOR)
                        .unlockedBy(getHasName(entry.input()), has(entry.input())).save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(NocturneLanterns.MOD_ID, entry.idName())));
            }
        };
    }

    @Override
    public @NotNull String getName() {
        return "NocturneLanternRecipeProvider";
    }
}
