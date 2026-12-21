package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.FruitTrees;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caiocesarbiomes.block.TreeBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.Supplier;

public class CherryPlumFloweringLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> fruitingStage;
    private final Supplier<Block> nonFruitingStage;
    private final Supplier<Block> dormantStage;
    private final Supplier<Block> scorchedStage;

    public CherryPlumFloweringLeaves(Properties properties,
                                     Supplier<Block> fruitingStage,
                                     Supplier<Block> nonFruitingStage,
                                     Supplier<Block> dormantStage,
                                     Supplier<Block> scorchedStage) {
        super(properties);
        this.fruitingStage = fruitingStage;
        this.nonFruitingStage = nonFruitingStage;
        this.dormantStage = dormantStage;
        this.scorchedStage = scorchedStage;


    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    /**
     * Performs a random tick on a block.
     *
     * @param state
     * @param worldIn
     * @param pos
     * @param random
     */
    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if ("SUMMER".equals(currentSeason)) {
            //Pattern for subtropical biomes
            if (temp < 0.89F && temp > 0.8F && nonFruitingStage != null) {
                if (random.nextInt(15) == 0) {

                    BlockState newState = nonFruitingStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }

                else if (random.nextInt(105) == 0) {

                    worldIn.setBlockState(pos, FruitTrees.CHERRY_PLUM_FRUITING_LEAVES.get()
                            .getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
                }
            }

            //Pattern for temperate biomes
            if (temp <= 0.79F && random.nextInt(25) == 0) {

            }
        }





         && "SUMMER".equals(currentSeason)  {

            worldIn.setBlockState(pos, TreeBlocks.CHERRY_PLUM_FRUITING_LEAVES.get()
                    .getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
        }

        if ("FALL".equals(currentSeason) && random.nextInt(2) == 0) {

            worldIn.setBlockState(pos, TreeBlocks.CHERRY_PLUM_FRUITING_LEAVES.get()
                    .getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
        }

        if ("WINTER".equals(currentSeason) && random.nextInt(2) == 0) {

            worldIn.setBlockState(pos, TreeBlocks.CHERRY_PLUM_BRANCHES.get()
                    .getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
        }

    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
