package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {

        // Pickaxe mineable
        valueLookupBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(BlocksRegistry.NOCTURNE_LANTERN)
                .add(BlocksRegistry.NOCTURNE_SOUL_LANTERN)
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.getAll());

        // Lanterns
        valueLookupBuilder(BlockTags.LANTERNS)
                .add(BlocksRegistry.NOCTURNE_LANTERN)
                .add(BlocksRegistry.NOCTURNE_SOUL_LANTERN)
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.getAll());

        valueLookupBuilder(BlockTags.PIGLIN_REPELLENTS)
                .add(BlocksRegistry.NOCTURNE_LANTERN)
                .add(BlocksRegistry.NOCTURNE_SOUL_LANTERN)
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.getAll());

    }
}
