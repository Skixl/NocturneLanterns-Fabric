package com.skixl.nocturnelanterns.item;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

public class ModItemGroups {

    public static void registerItemGroups() {
        NocturneLanterns.LOGGER.info("Registering Item Groups for " + NocturneLanterns.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(entries -> {
            entries.insertAfter(Items.COPPER_LANTERN.waxed().oxidized(), BlocksRegistry.NOCTURNE_LANTERN);
            entries.insertAfter(BlocksRegistry.NOCTURNE_LANTERN, BlocksRegistry.NOCTURNE_SOUL_LANTERN);

            entries.insertAfter(BlocksRegistry.NOCTURNE_SOUL_LANTERN, BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().unaffected());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().exposed());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().weathered());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().oxidized());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathering().oxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().unaffected());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().exposed());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().weathered());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed().oxidized());
        });
    }
}
