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
            entries.insertAfter(Items.COPPER_LANTERN.waxedOxidized(), BlocksRegistry.NOCTURNE_LANTERN);
            entries.insertAfter(BlocksRegistry.NOCTURNE_LANTERN, BlocksRegistry.NOCTURNE_SOUL_LANTERN);

            entries.insertAfter(BlocksRegistry.NOCTURNE_SOUL_LANTERN, BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered());
            entries.insertAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized());
        });
    }
}
