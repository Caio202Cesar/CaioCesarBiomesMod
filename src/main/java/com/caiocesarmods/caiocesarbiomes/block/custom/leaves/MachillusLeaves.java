package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.Supplier;

public class MachillusLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> floweringStage;
    private final Supplier<Block> frostDamage;

    public MachillusLeaves(Properties properties, Supplier<Block> floweringStage, Supplier<Block> frostDamage) {
        super(properties);
        this.floweringStage = floweringStage;
        this.frostDamage = frostDamage;

    }

    private static boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        return heat == SummerHeat.ICY || heat == SummerHeat.TUNDRA_COLD;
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

        if (floweringStage != null) {
            if (("LATE_WINTER".equals(currentPhase) || "SPRING".equals(currentSeason) || "EARLY_SUMMER".equals(currentPhase))) {
                if (random.nextInt(35) == 0) {

                    BlockState newState = floweringStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }

                if (random.nextInt(78) == 0) {
                    return;
                }
            }
        }

        //Frost damage
        if (frostDamage != null && (("WINTER".equals(currentSeason) && temp < 0.7F) ||
                isSummerColdBurning(worldIn, pos)) && random.nextInt(15) == 0) {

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
