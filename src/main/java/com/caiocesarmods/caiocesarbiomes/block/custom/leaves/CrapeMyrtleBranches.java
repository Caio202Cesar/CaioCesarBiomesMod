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

public class CrapeMyrtleBranches extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> nextStage;
    private final Supplier<Block> frostDamage;

    public CrapeMyrtleBranches(Properties properties, Supplier<Block> nextStage, Supplier<Block> frostDamage) {
        super(properties);
        this.nextStage = nextStage;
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

        DroughtPattern pattern = DroughtPatternRegistry.get(biome);

        //Branches cannot be harvested as blocks (they drop stick and saplings only).
        //Branches only regrow where there are no frosts to kill them.
        if (nextStage != null) {
            if (temp > 0.9F) {
                if (pattern == null) {
                    return;
                }

                float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));

                if (rainChance > 0.29F && random.nextFloat() < rainChance) {

                    BlockState newState = nextStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }

            }

            if (temp < 0.89F){
                if ("SPRING".equals(currentSeason)) {
                    if (temp > 0.5 && random.nextInt(45) == 0) {

                    BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    }

                    if (temp > 0.7 && random.nextInt(15) == 0) {

                    BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    }

                } else if ("SUMMER".equals(currentSeason) || "FALL".equals(currentSeason)) {
                    if (random.nextInt(5) == 0) {

                    BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                    }
                }
            }
        }

        if (frostDamage != null && temp < 0.5F && random.nextInt(15) == 0) {
            if ("WINTER".equals(currentSeason) || "LATE_FALL".equals(currentPhase)) {
                BlockState newState = frostDamage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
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
