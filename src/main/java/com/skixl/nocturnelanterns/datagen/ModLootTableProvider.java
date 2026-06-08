package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootSubProvider {

    public ModLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(BlocksRegistry.NOCTURNE_LANTERN);
        dropSelf(BlocksRegistry.NOCTURNE_SOUL_LANTERN);
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected());
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed());
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered());
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized());
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed());
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed());
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered());
        dropSelf(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized());
    }
}
