package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.OrchardTrees;
import com.caiocesarmods.caioclimates.Seasons.Season;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.Supplier;

public class AvocadoFloweringLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> fruitingStage;
    private final Supplier<Block> normalStage;
    private final Supplier<Block> scorchedStage;

    public AvocadoFloweringLeaves(Properties properties,
                                  Supplier<Block> fruitingStage,
                                  Supplier<Block> normalStage,
                                  Supplier<Block> scorchedStage) {
        super(properties);
        this.fruitingStage = fruitingStage;
        this.normalStage = normalStage;
        this.scorchedStage = scorchedStage;

    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    //Only 1% to 2% fruits.
    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (!"SPRING".equals(currentSeason)) {

            if (random.nextInt(70) == 0) {
                setFruiting(worldIn, pos, distance, persistent);
                return;
            }

            if (random.nextInt(25) == 0) {
                setNormal(worldIn, pos, distance, persistent);
            }
        }
    }

    private void setFruiting(ServerWorld world, BlockPos pos, int distance, boolean persistent) {

        world.setBlockState(pos, OrchardTrees.AVOCADO_FRUITING_LEAVES.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
    }

    private void setNormal(ServerWorld world, BlockPos pos, int distance, boolean persistent) {

        world.setBlockState(pos, OrchardTrees.AVOCADO_LEAVES.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
