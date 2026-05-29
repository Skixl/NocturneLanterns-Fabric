package com.skixl.nocturnelanterns.item;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.BlocksRegistry;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;

public class ModItemGroups {



    public static void registerItemGroups() {
        NocturneLanterns.LOGGER.info("Registering Item Groups for " + NocturneLanterns.MOD_ID);


        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {

            entries.addAfter(Items.COPPER_LANTERNS.waxedOxidized(), BlocksRegistry.NOCTURNE_LANTERN);
            entries.addAfter(BlocksRegistry.NOCTURNE_LANTERN, BlocksRegistry.NOCTURNE_SOUL_LANTERN);

            entries.addAfter(BlocksRegistry.NOCTURNE_SOUL_LANTERN, BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected());
            entries.addAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.unaffected(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed());
            entries.addAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.exposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered());
            entries.addAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.weathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized());
            entries.addAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.oxidized(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed());
            entries.addAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed());
            entries.addAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedExposed(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered());
            entries.addAfter(BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedWeathered(), BlocksRegistry.NOCTURNE_COPPER_LANTERNS.waxedOxidized());

        });
    }
}
