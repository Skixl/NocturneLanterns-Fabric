package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BlocksRegistry.NOCTURNE_LANTERN)
                .add(BlocksRegistry.NOCTURNE_SOUL_LANTERN)
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized());

        valueLookupBuilder(BlockTags.LANTERNS)
                .add(BlocksRegistry.NOCTURNE_LANTERN)
                .add(BlocksRegistry.NOCTURNE_SOUL_LANTERN)
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized());

        valueLookupBuilder(BlockTags.PIGLIN_REPELLENTS)
                .add(BlocksRegistry.NOCTURNE_LANTERN)
                .add(BlocksRegistry.NOCTURNE_SOUL_LANTERN)
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered())
                .add(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized());
    }
}
