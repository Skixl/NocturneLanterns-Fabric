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
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class BlocksRegistryHelper {

    static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> function) {
        Block toRegister = function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(NocturneLanterns.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(Registries.BLOCK, Identifier.of(NocturneLanterns.MOD_ID, name), toRegister);
    }

    @SuppressWarnings("unused")
    public static Block register(
            String name,
            Function<AbstractBlock.Settings, Block> factory,
            AbstractBlock.Settings settings
    ) {
        return registerBlock(name, factory);
    }

    static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(NocturneLanterns.MOD_ID, name),
                new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(NocturneLanterns.MOD_ID, name)))));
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
