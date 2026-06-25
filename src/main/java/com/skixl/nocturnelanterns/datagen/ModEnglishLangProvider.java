package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {


    public ModEnglishLangProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider provider, TranslationBuilder translationBuilder) {
        translationBuilder.add(BlocksRegistry.NOCTURNE_LANTERN, "Nocturne Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_SOUL_LANTERN, "Nocturne Soul Lantern");

        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().unaffected(), "Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().exposed(), "Exposed Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().weathered(), "Weathered Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().oxidized(), "Oxidized Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().unaffected(), "Waxed Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().exposed(), "Waxed Exposed Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().weathered(), "Waxed Weathered Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().oxidized(), "Waxed Oxidized Nocturne Copper Lantern");
    }
}
