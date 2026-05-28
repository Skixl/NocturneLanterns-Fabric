package com.skixl.nocturnelanterns;

import com.skixl.nocturnelanterns.block.BlocksRegistry;
import com.skixl.nocturnelanterns.item.ModItemGroups;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.registry.OxidizableBlocksRegistry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NocturneLanterns implements ModInitializer {
	public static final String MOD_ID = "nocturnelanterns";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		BlocksRegistry.registerBlocks();
		ModItemGroups.registerItemGroups();

		OxidizableBlocksRegistry.registerCopperBlockSet(BlocksRegistry.NOCTURNE_COPPER_LANTERNS);

		LOGGER.info("Hello Fabric world!");
	}
}