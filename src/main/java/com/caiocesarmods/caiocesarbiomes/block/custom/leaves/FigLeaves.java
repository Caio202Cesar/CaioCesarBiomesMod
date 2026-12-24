package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.OrchardTrees;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDeciduousLeaves;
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

public class FigLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> fruitingStage;
    private final Supplier<Block> fallStage;
    private final Supplier<Block> scorchedStage;

    public FigLeaves(Properties properties,
                     Supplier<Block> fruitingStage, Supplier<Block> fallStage, Supplier<Block> scorchedStage) {

        super(properties);
        this.fruitingStage = fruitingStage;
        this.fallStage = fallStage;
        this.scorchedStage = scorchedStage;
    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    private static boolean doesWinterCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature();

        return "WINTER".equals(currentSeason) && temp < 0.5F;
    }

    public static boolean doesWarmerSeasonsCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        return heat == SummerHeat.ICY || heat == SummerHeat.TUNDRA_COLD;
    }

    public static boolean isBiomeHeatScorching(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        Biome biome = worldIn.getBiome(pos);

        boolean isNether = biome.getCategory() == Biome.Category.NETHER;
        boolean isSummerScorching = heat == SummerHeat.UNBEARABLE;

        return isNether || isSummerScorching;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        //Defoliation pattern for tropical climates with dry season = defoliation at dry season
        if (temp >= 0.9F && "SUMMER".equals(currentSeason)
                && biome.getPrecipitation() == Biome.RainType.NONE
                && random.nextInt(55) == 0) {

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            worldIn.setBlockState(
                    pos,
                    OrchardTrees.FIG_BRANCHES.get()
                            .getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance)
                            .with(LeavesBlock.PERSISTENT, persistent),
                    3
            );
        }

        if (temp >= 0.9F && "FALL".equals(currentSeason)
                && biome.getPrecipitation() == Biome.RainType.NONE
                && random.nextInt(5) == 0) {

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            worldIn.setBlockState(
                    pos,
                    OrchardTrees.FIG_BRANCHES.get()
                            .getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance)
                            .with(LeavesBlock.PERSISTENT, persistent),
                    3
            );
        }

        //Fruiting pattern for tropical climates with dry season = fruiting at wet season
        if (temp >= 0.9F && "WINTER".equals(currentSeason)
                && biome.getPrecipitation() == Biome.RainType.NONE
                && random.nextInt(55) == 0) {

            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            worldIn.setBlockState(
                    pos,
                    OrchardTrees.FIG_FRUITING_LEAVES.get()
                            .getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance)
                            .with(LeavesBlock.PERSISTENT, persistent),
                    3
            );
        }

        //Fruiting pattern for temperate climates
        if (temp <= 0.89F && "SUMMER".equals(currentSeason) && random.nextInt(55) == 0) {
            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            worldIn.setBlockState(pos, OrchardTrees.FIG_FRUITING_LEAVES.get()
                    .getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
        }

        //Fall pattern for subtropical biomes
        if (temp <= 0.89F && temp >= 0.8F && "FALL".equals(currentSeason) && random.nextInt(45) == 0) {
            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            worldIn.setBlockState(pos, OrchardTrees.FIG_FALL_LEAVES.get()
                    .getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
        }

        //Fall pattern for temperate biomes
        if (temp <= 0.79F && "FALL".equals(currentSeason) && random.nextInt(30) == 0) {
            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            worldIn.setBlockState(pos, OrchardTrees.FIG_FALL_LEAVES.get()
                    .getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent), 3);
        }

        if (temp <= 0.89F && "WINTER".equals(currentSeason) && random.nextInt(5) == 0) {
            int distance = state.get(LeavesBlock.DISTANCE);
            boolean persistent = state.get(LeavesBlock.PERSISTENT);

            worldIn.setBlockState(pos, OrchardTrees.FIG_FALL_LEAVES.get()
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
