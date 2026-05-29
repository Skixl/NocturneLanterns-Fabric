package com.skixl.nocturnelanterns.block;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.nocturne_lantern.NocturneLanternBlock;
import net.minecraft.block.*;

import static com.skixl.nocturnelanterns.block.BlocksRegistryHelper.*;

public class BlocksRegistry {

    public static final Block NOCTURNE_LANTERN = registerBlock("nocturne_lantern",
            new NocturneLanternBlock(createLanternSettings(AbstractBlock.Settings.create())));

    public static final Block NOCTURNE_SOUL_LANTERN = registerBlock("nocturne_soul_lantern",
            new NocturneLanternBlock(createLanternSettings(AbstractBlock.Settings.create()), 10));

    public static void registerBlocks() {
        NocturneLanterns.LOGGER.info("Registering Blocks for " + NocturneLanterns.MOD_ID);
    }

}
