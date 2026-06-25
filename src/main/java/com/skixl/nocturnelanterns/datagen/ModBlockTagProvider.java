package com.skixl.nocturnelanterns.datagen;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().unaffected()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().exposed()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().weathered()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().oxidized()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().unaffected()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().exposed()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().weathered()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().oxidized()));

        this.tag(BlockTags.LANTERNS)
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().unaffected()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().exposed()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().weathered()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().oxidized()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().unaffected()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().exposed()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().weathered()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().oxidized()));

        this.tag(BlockTags.PIGLIN_REPELLENTS)
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().unaffected()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().exposed()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().weathered()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().oxidized()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().unaffected()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().exposed()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().weathered()))
                .add(key(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().oxidized()));

    }

    public static ResourceKey<Block> key(Block block) {
        return BuiltInRegistries.BLOCK
                .getResourceKey(block)
                .orElseThrow();
    }
}
