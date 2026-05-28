package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(BlocksRegistry.NOCTURNE_LANTERN);
        addDrop(BlocksRegistry.NOCTURNE_SOUL_LANTERN);
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected());
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed());
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered());
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized());
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed());
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed());
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered());
        addDrop(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized());
    }
}
