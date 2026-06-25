package com.skixl.nocturnelanterns.block;

import com.skixl.nocturnelanterns.NocturneLanterns;
import com.skixl.nocturnelanterns.block.nocturne_lantern.NocturneLanternBlock;
import com.skixl.nocturnelanterns.block.nocturne_lantern.WeatheringCopperNocturneLanternBlock;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopperCollection;
import net.minecraft.world.level.block.state.BlockBehaviour;

import static com.skixl.nocturnelanterns.block.BlocksRegistryHelper.createLanternSettings;
import static com.skixl.nocturnelanterns.block.BlocksRegistryHelper.registerBlock;

public class BlocksRegistry {

    public static final Block NOCTURNE_LANTERN = registerBlock("nocturne_lantern",
            properties -> new NocturneLanternBlock(createLanternSettings(properties)));
    public static final Block NOCTURNE_SOUL_LANTERN = registerBlock("nocturne_soul_lantern",
            properties -> new NocturneLanternBlock(createLanternSettings(properties), 10));

    public static final WeatheringCopperCollection<BlockItemId> NOCTURNE_COPPER_LANTERN_IDS =
            WeatheringCopperCollection.prefixWithState(
                    WeatheringCopperCollection.create("nocturne_copper_lantern")
            ).map(name -> BlockItemId.create(
                    Identifier.fromNamespaceAndPath(NocturneLanterns.MOD_ID, name),
                    Identifier.fromNamespaceAndPath(NocturneLanterns.MOD_ID, name)
            ));

    public static final WeatheringCopperCollection<Block> NOCTURNE_COPPER_LANTERNS =
            WeatheringCopperCollection.registerBlocks(
                    NOCTURNE_COPPER_LANTERN_IDS,
                    BlocksRegistryHelper::registerBlock,
                    (state, properties) -> new NocturneLanternBlock(
                            createLanternSettings(properties)
                    ),
                    WeatheringCopperNocturneLanternBlock::new,
                    state -> createLanternSettings(BlockBehaviour.Properties.of())
            );

    public static void registerBlocks() {
        NocturneLanterns.LOGGER.info("Registering Blocks for " + NocturneLanterns.MOD_ID);
    }

}
