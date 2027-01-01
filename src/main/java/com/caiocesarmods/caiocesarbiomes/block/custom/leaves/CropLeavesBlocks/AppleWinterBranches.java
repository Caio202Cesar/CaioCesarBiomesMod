package com.caiocesarmods.caiocesarbiomes.block.custom.leaves.CropLeavesBlocks;

import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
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

public class AppleWinterBranches extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> bloomStage;
    private final Supplier<Block> frostDamage;

    public AppleWinterBranches(Properties properties, Supplier<Block> bloomStage, Supplier<Block> frostDamage) {
        super(properties);
        this.bloomStage = bloomStage;
        this.frostDamage = frostDamage;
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
        SeasonalPhase currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (bloomStage != null) {
            //subtropical biomes = early bloom
            if (temp < 0.89F && temp > 0.8F) {
                if (("LATE_WINTER".equals(currentPhase) && random.nextInt(45) == 0)
                        || ("SPRING".equals(currentSeason) && random.nextInt(15) == 0)
                        || ("SUMMER".equals(currentSeason) && random.nextInt(2) == 0)
                        || ("FALL".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = bloomStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                }
            }

            //temperate biomes (zones 8-4)
            else if (temp < 0.79F && temp > 0.4F) {
                if ((("SPRING".equals(currentSeason) && random.nextInt(15) == 0)
                        || ("SUMMER".equals(currentSeason) && random.nextInt(2) == 0))) {

                    BlockState newState = bloomStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //boreal biomes (zone 3) = late bloom
            else if (temp < 0.39F) {
                if ((("LATE_SPRING".equals(currentPhase) && random.nextInt(15) == 0)
                        || ("SUMMER".equals(currentSeason) && random.nextInt(2) == 0))) {

                    BlockState newState = bloomStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        //Most cold hardy varieties are hardy to zone 3
        if (frostDamage != null) {
            if (temp < 0.3F) {
                if (("EARLY_SPRING".equals(currentPhase) && random.nextInt(15) == 0)
                        || ("MID_SPRING".equals(currentPhase) && random.nextInt(25) == 0)
                        || ("FALL".equals(currentSeason) && random.nextInt(15) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(5) == 0)) {

                    BlockState newState = frostDamage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                }
            }
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
