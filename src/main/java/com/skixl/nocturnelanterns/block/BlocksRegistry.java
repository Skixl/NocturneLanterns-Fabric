package com.skixl.nocturnelanterns.block;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.nocturne_lantern.NocturneLanternBlock;
import com.skixl.nocturnelanterns.block.nocturne_lantern.WeatheringCopperNocturneLanternBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopperBlocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import static com.skixl.nocturnelanterns.block.BlocksRegistryHelper.createLanternSettings;
import static com.skixl.nocturnelanterns.block.BlocksRegistryHelper.registerBlock;

public class BlocksRegistry {

    public static final Block NOCTURNE_LANTERN = registerBlock("nocturne_lantern",
            properties -> new NocturneLanternBlock(createLanternSettings(properties)));
    public static final Block NOCTURNE_SOUL_LANTERN = registerBlock("nocturne_soul_lantern",
            properties -> new NocturneLanternBlock(createLanternSettings(properties), 10));

    public static final WeatheringCopperBlocks NOCTURNE_COPPER_LANTERNS = WeatheringCopperBlocks.create(
            "nocturne_copper_lantern",
            BlocksRegistryHelper::registerBlock,
            properties -> new NocturneLanternBlock(createLanternSettings(properties)),
            WeatheringCopperNocturneLanternBlock::new,
            weatherState -> createLanternSettings(BlockBehaviour.Properties.of())
    );

    public static void registerBlocks() {
        NocturneLanterns.LOGGER.info("Registering Blocks for " + NocturneLanterns.MOD_ID);
    }

}
