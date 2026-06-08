package com.skixl.nocturnelanterns.block.nocturne_lantern;


import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class NocturneLanternBlock extends LanternBlock {

    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty WAXED = BooleanProperty.create("waxed");

    public NocturneLanternBlock(Properties properties, int maxLuminance) {
        super(properties.lightLevel(state -> state.getValue(LIT) ? maxLuminance : 0));
        registerDefaultState(this.getStateDefinition().any()
                .setValue(LIT, false).setValue(HANGING, false).setValue(WATERLOGGED, false));
    }

    public NocturneLanternBlock(Properties properties) {
        this(properties, 15);
        registerDefaultState(this.getStateDefinition().any()
                .setValue(LIT, false).setValue(HANGING, false).setValue(WATERLOGGED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIT, WAXED);
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        boolean isNight = level.isDarkOutside();
        boolean lit = state.getValue(LIT);

        if (isNight != lit) {
            level.setBlock(pos, state.setValue(LIT, isNight), Block.UPDATE_ALL);
        }

        level.scheduleTick(pos, this, 20);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);

        if (!level.isClientSide()) {
            level.scheduleTick(pos, this, 20);
        }
    }
}
