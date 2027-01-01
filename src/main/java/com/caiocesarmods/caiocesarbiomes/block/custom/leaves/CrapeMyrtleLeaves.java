package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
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

        DroughtPattern pattern = DroughtPatternRegistry.get(biome);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        //Pattern for tropical zones (flowering year around, only going dormant when it is dry enough)
        if (temp > 0.9F) {

            if (pattern == null) {
                return;
            }

            float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));
            float dryness = 1.0F - rainChance;

            //Drought Response
            if (dormantStage != null && dryness > 0.85F && random.nextFloat() < dryness) {

                BlockState newState = dormantStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            else if (floweringStage != null && random.nextInt(15) == 0) {

                BlockState newState = floweringStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

        //Pattern for zone 10 biomes (warmer subtropical)
        if (temp > 0.85F && temp < 0.89F) {
            if ("SUMMER".equals(currentSeason) || "EARLY_FALL".equals(currentPhase) || "MID_FALL".equals(currentPhase)) {
                if (floweringStage != null && random.nextInt(5) == 0) {

                    BlockState newState = floweringStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            } else if ("LATE_FALL".equals(currentPhase) && random.nextInt(125) == 0
                    || "WINTER".equals(currentSeason) && random.nextInt(25) == 0) {

                if (fallStage != null) {
                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        //Pattern for zone 9 biomes (cooler subtropical)
        if (temp > 0.8F && temp < 0.84F) {
            if ("SUMMER".equals(currentSeason) || "EARLY_FALL".equals(currentPhase)) {
                if (floweringStage != null && random.nextInt(5) == 0) {

                    BlockState newState = floweringStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            else if (fallStage != null) {
                if ("MID_FALL".equals(currentPhase) && random.nextInt(145) == 0 ||
                        "LATE_FALL".equals(currentPhase) && random.nextInt(95) == 0 ||
                        "WINTER".equals(currentSeason) && random.nextInt(15) == 0) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        //Pattern for temperate biomes
        if (temp < 0.79F) {
            if ("SUMMER".equals(currentSeason) && floweringStage != null && random.nextInt(5) == 0) {

                BlockState newState = floweringStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }

            else if (fallStage != null) {
                if ("FALL".equals(currentSeason)) {
                    if (temp > 0.75F && random.nextInt(45) == 0) {

                        BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);
                    }

                    else if (temp > 0.7F && random.nextInt(25) == 0) {

                        BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);
                    }

                    else if (temp < 0.69F && random.nextInt(15) == 0) {

                        BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);
                    }
                }

                if ("WINTER".equals(currentSeason) && random.nextInt(2) == 0) {
                    if (temp > 0.75F && random.nextInt(15) == 0) {

                        BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);
                    }

                    else if (temp > 0.7F && random.nextInt(5) == 0) {

                        BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);
                    }

                    else if (temp < 0.69F && random.nextInt(2) == 0) {

                        BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);
                    }
                }
            }
        }

        //Frost damage
        if (temp < 0.5 && "WINTER".equals(currentSeason) && frostDamage != null && random.nextInt(35) == 0) {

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
