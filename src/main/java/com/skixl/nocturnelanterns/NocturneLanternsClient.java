package com.skixl.nocturnelanterns;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;

public class NocturneLanternsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.putBlock(BlocksRegistry.NOCTURNE_LANTERN, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(BlocksRegistry.NOCTURNE_SOUL_LANTERN, BlockRenderLayer.CUTOUT);
        BlocksRegistry.NOCTURNE_COPPER_LANTERNS.forEach(block -> BlockRenderLayerMap.putBlock(block, BlockRenderLayer.CUTOUT));
    }
}
