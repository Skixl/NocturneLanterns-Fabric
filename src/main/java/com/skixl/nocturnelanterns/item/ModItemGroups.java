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

            entries.addAfter(Items.SOUL_LANTERN, BlocksRegistry.NOCTURNE_LANTERN);
            entries.addAfter(BlocksRegistry.NOCTURNE_LANTERN, BlocksRegistry.NOCTURNE_SOUL_LANTERN);

        });
    }
}
