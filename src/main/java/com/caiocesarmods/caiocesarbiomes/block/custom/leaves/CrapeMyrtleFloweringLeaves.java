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

public class CrapeMyrtleFloweringLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> nextStage;
    private final Supplier<Block> frostDamage;

    public CrapeMyrtleFloweringLeaves(Properties properties, Supplier<Block> nextStage,
                                      Supplier<Block> frostDamage) {
        super(properties);
        this.nextStage = nextStage;
        this.frostDamage = frostDamage;

    }

    public boolean isFloweringSeason (ServerWorld worldIn, BlockPos pos, Random random) {
        Season currentSeason = Season.getSeason(worldIn.getDayTime());
        SeasonalPhase currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        DroughtPattern pattern = DroughtPatternRegistry.get(biome);
        float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));

        //Zone 11 to above (tropical) = wet climate
        if (temp > 0.9F) {
            return rainChance > 0.29F && random.nextFloat() < rainChance;
        }

        //Zone 10
        else if (temp > 0.85F) {
            return "SUMMER".equals(currentSeason) || "EARLY_FALL".equals(currentPhase) || "MID_FALL".equals(currentPhase);
        }

        //Zone 9
        else if (temp > 0.8F) {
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
        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        //Flowering fades
        if (!isFloweringSeason(worldIn, pos, random) && nextStage != null && random.nextInt(5) == 0) {

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }

        //Frost damage
        if (temp < 0.5 && "WINTER".equals(currentSeason) && frostDamage != null && random.nextInt(35) == 0) {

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
