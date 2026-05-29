package com.skixl.nocturnelanterns.block;

import com.skixl.nocturnelanterns.NocturneLanterns;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

public class BlocksRegistryHelper {

    static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(NocturneLanterns.MOD_ID, name), block);
    }

    static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(NocturneLanterns.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    static AbstractBlock.Settings createLanternSettings(AbstractBlock.Settings properties) {
        return properties
                .mapColor(Blocks.LANTERN.getDefaultMapColor())
                .solid()
                .strength(3.5F)
                .sounds(BlockSoundGroup.LANTERN)
                .nonOpaque()
                .pistonBehavior(PistonBehavior.DESTROY);
    }
}
