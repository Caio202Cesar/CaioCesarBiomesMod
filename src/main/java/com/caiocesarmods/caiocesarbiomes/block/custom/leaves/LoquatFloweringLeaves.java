package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.OrchardTrees;
import com.caiocesarmods.caioclimates.Seasons.ISeasonalLeaves;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;

public class LoquatFloweringLeaves extends LeavesBlock implements IForgeShearable, ISeasonalLeaves {
    public LoquatFloweringLeaves(Properties properties) {
        super(properties);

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
        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        boolean fruitingSeasons = currentSeason == Season.WINTER || currentSeason == Season.SPRING;

        // Only operate in winter
        if (fruitingSeasons && random.nextInt(25) == 0) {
            float temp = worldIn.getBiome(pos).getTemperature(pos);

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            // --- ZONE 10 → Full fruiting ---
            if (temp > 0.85F && temp < 0.89F) {
                setFruiting(worldIn, pos, distance, persistent);
                return;
            }

            // --- ZONE 9 → rare loss during winter ---
            if (temp > 0.8F && temp < 0.84F && currentSeason == Season.WINTER) {
                if (random.nextInt(900) == 0) {
                    setNormal(worldIn, pos, distance, persistent);
                }
                if (random.nextInt(25) == 0) {
                    setFruiting(worldIn, pos, distance, persistent);
                }
            }

            // --- ZONE 8 → rare fruit---
            if (temp < 0.79F && temp > 0.75F) {
                if (random.nextInt(10) == 0) {
                    setNormal(worldIn, pos, distance, persistent);
                }
                if (random.nextInt(900) == 0) {
                    setFruiting(worldIn, pos, distance, persistent);
                }
            }
        }
    }

    //NOTE: In real life, loquat trees can fruit in hardiness zone 8, but not in every winter.
    //In zone 9, however, even if bloom loss is possible, it is rare. Otherwise, it will fruit without major intervention.
    //Cannot grow fruit if under glass.
    //Source: https://www.alibaba.com/product-insights/loquat-plant-care-zone-limits-over-winter-wraps-zone-8-10-only.html#:~:text=Technically%20yes%E2%80%94but%20strongly%20discouraged,minimal%20fruiting%20and%20high%20stress.

    private void setFruiting(ServerWorld world, BlockPos pos, int distance, boolean persistent) {
        world.setBlockState(
                pos,
                OrchardTrees.LOQUAT_FRUITING_LEAVES.get()
                        .getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent),
                3
        );
    }

    private void setNormal(ServerWorld world, BlockPos pos, int distance, boolean persistent) {
        world.setBlockState(
                pos,
                OrchardTrees.LOQUAT_LEAVES.get()
                        .getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent),
                3
        );
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }

    @Override
    public void synchronizeSeason(BlockState blockState, ServerWorld serverWorld, BlockPos blockPos, SeasonalPhase seasonalPhase) {

        Season currentSeason = Season.getSeason(serverWorld.getDayTime());

        if (currentSeason == Season.SUMMER) {

            int distance = blockState.get(LeavesBlock.DISTANCE);
            boolean persistent = blockState.get(LeavesBlock.PERSISTENT);

            setNormal(serverWorld, blockPos, distance, persistent);

        }
    }
}
