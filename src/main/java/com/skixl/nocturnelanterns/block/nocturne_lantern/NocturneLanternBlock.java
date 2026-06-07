package com.skixl.nocturnelanterns.block.nocturne_lantern;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LanternBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class NocturneLanternBlock extends LanternBlock {

    public static final BooleanProperty LIT = Properties.LIT;
    public static final BooleanProperty WAXED = BooleanProperty.of("waxed");


    public NocturneLanternBlock(AbstractBlock.Settings settings, int maxLuminance) {
        super(settings.luminance(state -> state.get(LIT) ? maxLuminance : 0));
        this.setDefaultState(this.getStateManager().getDefaultState()
                .with(LIT, false).with(HANGING, false).with(WATERLOGGED, false));
    }

    public NocturneLanternBlock(AbstractBlock.Settings settings) {
        this(settings, 15);
        this.setDefaultState(this.getStateManager().getDefaultState()
                .with(LIT, false).with(HANGING, false).with(WATERLOGGED, false));
    }


    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(LIT, WAXED);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        boolean isNight = world.isNight();
        boolean lit = state.get(LIT);

        if (isNight != lit) {
            world.setBlockState(pos, state.with(LIT, isNight), Block.NOTIFY_ALL);
        }

        world.scheduleBlockTick(pos, this, 20);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        super.onBlockAdded(state, world, pos, oldState, notify);
        if (!world.isClient()) {
            world.scheduleBlockTick(pos, this, 20);
        }
    }
}
