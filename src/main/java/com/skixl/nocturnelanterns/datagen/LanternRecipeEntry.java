package com.skixl.nocturnelanterns.datagen;

import net.minecraft.block.Block;
import net.minecraft.item.ItemConvertible;

public record LanternRecipeEntry(
        ItemConvertible input,
        Block output,
        String idName
) {}
