package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.OrchardTrees;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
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

    private static boolean doesWinterCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature();

        return "WINTER".equals(currentSeason) && temp < 0.74F;
    }

    public static boolean doesWarmerSeasonsCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        return heat == SummerHeat.ICY || heat == SummerHeat.TUNDRA_COLD || heat == SummerHeat.COOLER;
    }

    public static boolean isBiomeHeatScorching(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        Biome biome = worldIn.getBiome(pos);

        boolean isNether = biome.getCategory() == Biome.Category.NETHER;
        boolean isSummerScorching = heat == SummerHeat.SCORCHING || heat == SummerHeat.UNBEARABLE;

        return isNether || isSummerScorching;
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

        //Scorching conditions
        if (scorchedStage != null && ((doesWinterCauseFrostDamage(worldIn, pos))
                || (doesWarmerSeasonsCauseFrostDamage(worldIn, pos))
                || (isBiomeHeatScorching(worldIn, pos)))) {

            BlockState newState = scorchedStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }
    }

    private void setFruiting(ServerWorld world, BlockPos pos, int distance, boolean persistent) {

        BlockState newState = fruitingStage.get().getDefaultState()
                .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

        world.setBlockState(pos, newState, 2);
    }

    private void setNormal(ServerWorld world, BlockPos pos, int distance, boolean persistent) {

        BlockState newState = normalStage.get().getDefaultState()
                .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

        world.setBlockState(pos, newState, 2);
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
