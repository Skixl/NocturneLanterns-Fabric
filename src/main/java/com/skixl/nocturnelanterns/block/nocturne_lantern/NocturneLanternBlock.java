package com.skixl.nocturnelanterns.block.nocturne_lantern;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LanternBlock;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class NocturneLanternBlock extends LanternBlock {

    public static final BooleanProperty LIT = Properties.LIT;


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
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        boolean isNight = world.isNight();
        boolean lit = state.get(LIT);

        if (isNight != lit) {
            world.setBlockState(pos, state.with(LIT, isNight), Block.NOTIFY_ALL);
        }

        world.scheduleBlockTick(pos, this, 20);
    }

    @Override
    public void onPlaced(World world, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack itemStack) {
        if (!world.isClient()) {
            world.scheduleBlockTick(pos, this, 20);
        }
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(LIT);
    }
}
