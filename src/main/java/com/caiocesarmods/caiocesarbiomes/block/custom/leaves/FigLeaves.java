package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.ISeasonalLeaves;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonTransitionManager;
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

import static com.caiocesarmods.caioclimates.Seasons.SeasonTransitionManager.shouldAdvanceToFall;

public class FigLeaves extends LeavesBlock implements IForgeShearable, ISeasonalLeaves {
    private final Supplier<Block> fruitingStage;
    private final Supplier<Block> fallStage;
    private final Supplier<Block> winterStage;
    private final Supplier<Block> scorchedStage;

    public FigLeaves(Properties properties,
                     Supplier<Block> fruitingStage,
                     Supplier<Block> fallStage, Supplier<Block> winterStage,
                     Supplier<Block> scorchedStage) {

        super(properties);
        this.fruitingStage = fruitingStage;
        this.fallStage = fallStage;
        this.winterStage = winterStage;
        this.scorchedStage = scorchedStage;
    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    private static boolean doesWinterCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature();

        return currentSeason == Season.WINTER && temp < 0.5F;
    }

    public static boolean doesWarmerSeasonsCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        return heat == SummerHeat.ICY || heat == SummerHeat.TUNDRA_COLD || heat == SummerHeat.COOLER;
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
        Season currentSeason = Season.getSeason(worldIn.getDayTime());
        SeasonalPhase currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        boolean isRiver = biome.getCategory() == Biome.Category.RIVER;

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        int zone = HardinessZones.getZone(worldIn, pos);

        //Defoliation pattern for tropical climates with dry season = defoliation at dry season
        if (winterStage != null && temp > 0.9F && !isRiver) {

            DroughtPattern pattern = DroughtPatternRegistry.get(biome);

            if (pattern == null) {
                return;
            }

            float rainChance = pattern.getRainChance(currentPhase);
            float dryness = 1.0F - rainChance;

            if (dryness > 0.85F && random.nextFloat() < dryness) {

                BlockState newState = winterStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

        /// Fall transition
        if (temp < 0.89 && fallStage != null && shouldAdvanceToFall(currentPhase, zone, random, true)) {

            BlockState newState = fallStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                    .with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);

        }

        /// Fruiting
        if (currentSeason == Season.SUMMER && fruitingStage != null && random.nextInt(55) == 0) {

            if ((temp > 0.9F && biome.getPrecipitation() == Biome.RainType.NONE) //Fruiting pattern for tropical climates with dry season = fruiting at wet season
                    || temp < 0.89F) //Temperate climates
            {
                BlockState newState = fruitingStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

        /// Leaf kill
        if (scorchedStage != null && ((doesWinterCauseFrostDamage(worldIn, pos)) || (doesWarmerSeasonsCauseFrostDamage(worldIn, pos))
                || (isBiomeHeatScorching(worldIn, pos)))) {

            BlockState newState = scorchedStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }

    @Override
    public void synchronizeSeason(BlockState state, ServerWorld world, BlockPos pos, SeasonalPhase phase) {
        int zone = HardinessZones.getZone(world, pos);

        boolean summerOutdated = SeasonTransitionManager.isSummerStageOutdated(phase, zone);
        boolean fallOutdated = SeasonTransitionManager.isFallStageOutdated(phase, zone);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        if (summerOutdated && fallStage != null) {

            BlockState newState = fallStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
            world.setBlockState(pos, newState, 2);

            return;
        }

        if (fallOutdated && winterStage != null) {

            BlockState newState = winterStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
            world.setBlockState(pos, newState, 2);

            return;
        }
    }
}
