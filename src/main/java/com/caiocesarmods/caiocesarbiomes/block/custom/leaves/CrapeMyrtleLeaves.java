package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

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

public class CrapeMyrtleLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> floweringStage;
    private final Supplier<Block> fallStage;
    private final Supplier<Block> dormantStage;
    private final Supplier<Block> frostDamage;

    public CrapeMyrtleLeaves(Properties properties, Supplier<Block> floweringStage, Supplier<Block> fallStage,
                             Supplier<Block> dormantStage, Supplier<Block> frostDamage) {
        super(properties);
        this.floweringStage = floweringStage;
        this.fallStage = fallStage;
        this.dormantStage = dormantStage;
        this.frostDamage = frostDamage;

    }

    public boolean isFloweringSeason (ServerWorld worldIn, BlockPos pos) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());
        String currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        //Zone 11 to above
        if (temp > 0.9F) {
            return "SUMMER".equals(currentSeason) || "FALL".equals(currentSeason);
        }
        //Zone 10
        else if (temp > 0.85F && temp < 0.89F) {
           return "SUMMER".equals(currentSeason) || "EARLY_FALL".equals(currentPhase) || "MID_FALL".equals(currentPhase);
        }
        //Zone 9
        else if (temp > 0.8F && temp < 0.84F) {
            return "SUMMER".equals(currentSeason) || "EARLY_FALL".equals(currentPhase);
        }
        //zone 8 to bellow
        return "SUMMER".equals(currentSeason);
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
        String currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        //Pattern for tropical zones (irregular flowering)
        if (temp > 0.9F) {
            if ("SUMMER".equals(currentSeason) || "FALL".equals(currentSeason)) {
                if (floweringStage != null && random.nextInt(15) == 0) {

                    int distance = state.get(LeavesBlock.DISTANCE);
                    boolean persistent = state.get(LeavesBlock.PERSISTENT);

                    BlockState newState = floweringStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            } else if ("WINTER".equals(currentSeason) && dormantStage != null && random.nextInt(15) == 0) {
                int distance = state.get(LeavesBlock.DISTANCE);
                boolean persistent = state.get(LeavesBlock.PERSISTENT);

                BlockState newState = dormantStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

        //Pattern for zone 10 biomes (warmer subtropical)
        if (temp > 0.85F && temp < 0.89F) {
            if ("SUMMER".equals(currentSeason) || "EARLY_FALL".equals(currentPhase) || "MID_FALL".equals(currentPhase)) {
                if (floweringStage != null && random.nextInt(5) == 0) {

                    int distance = state.get(LeavesBlock.DISTANCE);
                    boolean persistent = state.get(LeavesBlock.PERSISTENT);

                    BlockState newState = floweringStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            } else if ("LATE_FALL".equals(currentPhase) && random.nextInt(75) == 0 || "WINTER".equals(currentSeason) && random.nextInt(35) == 0) {
                if (fallStage != null) {

                    int distance = state.get(LeavesBlock.DISTANCE);
                    boolean persistent = state.get(LeavesBlock.PERSISTENT);

                    BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        //Pattern for zone 9 biomes (cooler subtropical)
        if (temp > 0.8F && temp < 0.84F) {
            if ("SUMMER".equals(currentSeason) || "EARLY_FALL".equals(currentPhase)) {
                if (floweringStage != null && random.nextInt(5) == 0) {

                    int distance = state.get(LeavesBlock.DISTANCE);
                    boolean persistent = state.get(LeavesBlock.PERSISTENT);

                    BlockState newState = floweringStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            } else if ("MID_FALL".equals(currentPhase) && random.nextInt(75) == 0 ||
                    "LATE_FALL".equals(currentPhase) && random.nextInt(45) == 0 ||
                    "WINTER".equals(currentSeason) && random.nextInt(15) == 0) {
                if (fallStage != null) {

                    int distance = state.get(LeavesBlock.DISTANCE);
                    boolean persistent = state.get(LeavesBlock.PERSISTENT);

                    BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        //Pattern for temperate biomes (zone 8 to bellow)
        if (temp < 0.8F) {
            if ("SUMMER".equals(currentSeason) && floweringStage != null && random.nextInt(5) == 0) {

                int distance = state.get(LeavesBlock.DISTANCE);
                boolean persistent = state.get(LeavesBlock.PERSISTENT);

                BlockState newState = floweringStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            else if ("FALL".equals(currentSeason) && random.nextInt(45) == 0 || "WINTER".equals(currentSeason) && random.nextInt(15) == 0) {
                if (fallStage != null) {

                    int distance = state.get(LeavesBlock.DISTANCE);
                    boolean persistent = state.get(LeavesBlock.PERSISTENT);

                    BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        //Frost damage
        if (temp < 0.7 && "WINTER".equals(currentSeason) && frostDamage != null && random.nextInt(35) == 0) {

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            BlockState newState = frostDamage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
