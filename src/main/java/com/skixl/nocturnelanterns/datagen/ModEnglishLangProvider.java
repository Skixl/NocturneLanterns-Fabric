package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModEnglishLangProvider extends FabricLanguageProvider {
    public ModEnglishLangProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(RegistryWrapper.WrapperLookup wrapperLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(BlocksRegistry.NOCTURNE_LANTERN, "Nocturne Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_SOUL_LANTERN, "Nocturne Soul Lantern");

        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected(), "Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed(), "Exposed Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered(), "Weathered Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized(), "Oxidized Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed(), "Waxed Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed(), "Waxed Exposed Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered(), "Waxed Weathered Nocturne Copper Lantern");
        translationBuilder.add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized(), "Waxed Oxidized Nocturne Copper Lantern");

    }
}
