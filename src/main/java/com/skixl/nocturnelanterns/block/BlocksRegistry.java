package com.skixl.nocturnelanterns.block;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.nocturne_lantern.NocturneLanternBlock;
import com.skixl.nocturnelanterns.block.nocturne_lantern.OxidizableNocturneLanternBlock;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.sound.BlockSoundGroup;

import static com.skixl.nocturnelanterns.block.BlocksRegistryHelper.*;

public class BlocksRegistry {

    public static final Block NOCTURNE_LANTERN = registerBlock("nocturne_lantern",
            properties -> new NocturneLanternBlock(properties
                    .mapColor(Blocks.LANTERN.getDefaultMapColor())
                    .solid()
                    .strength(3.5F)
                    .sounds(BlockSoundGroup.LANTERN)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.DESTROY)));


    public static final Block NOCTURNE_SOUL_LANTERN = registerBlock("nocturne_soul_lantern",
            properties -> new NocturneLanternBlock(createLanternSettings(properties), 10));

    public static final CopperBlockSet NOCTURNE_COPPER_LANTERNS = CopperBlockSet.create(
            "nocturne_copper_lantern",
            BlocksRegistryHelper::register,
            settings -> new NocturneLanternBlock(
                    createLanternSettings(settings)
            ),
            (oxidationLevel, settings) -> new OxidizableNocturneLanternBlock(
                    oxidationLevel,
                    createLanternSettings(settings)
            ),
            oxidationLevel -> AbstractBlock.Settings.create()
                    .mapColor(MapColor.IRON_GRAY)
                    .solid()
                    .strength(3.5F)
                    .sounds(BlockSoundGroup.LANTERN)
                    .nonOpaque()
                    .pistonBehavior(PistonBehavior.DESTROY)

    );


    public static void registerBlocks() {
        NocturneLanterns.LOGGER.info("Registering Blocks for " + NocturneLanterns.MOD_ID);
    }

}
