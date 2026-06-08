package com.skixl.nocturnelanterns.datagen;


import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

public record LanternRecipeEntry(
        ItemLike input,
        Block output,
        String idName
) {}
