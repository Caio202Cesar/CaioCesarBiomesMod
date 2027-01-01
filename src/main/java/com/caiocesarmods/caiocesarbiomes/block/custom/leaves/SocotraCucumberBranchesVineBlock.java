package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Deciduous;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.BlockState;
import net.minecraft.block.IGrowable;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.VineBlock;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Random;

public class SocotraCucumberBranchesVineBlock extends LeavesBlock implements IGrowable {
    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;

    public SocotraCucumberBranchesVineBlock(Properties properties, SummerHeat minSummerHeat, SummerHeat maxSummerHeat) {
        super(properties);
        this.minSummerHeat = minSummerHeat;
        this.maxSummerHeat = maxSummerHeat;
    }

    //Drying out pattern of acacia with subtropical fall/winter leaf drop
    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    private static boolean doesWinterCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        Season currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature();

        return "WINTER".equals(currentSeason) && temp < 0.8F;
    }

    private boolean doesSummerCauseScorching(ServerWorld world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        return maxSummerHeat != null && heat.ordinal() > maxSummerHeat.ordinal();
    }

    private boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));

        return minSummerHeat != null && heat.ordinal() < minSummerHeat.ordinal();

    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        Season currentSeason = Season.getSeason(world.getDayTime());
        SeasonalPhase currentPhase = SeasonalPhase.getPhase(world.getDayTime());

        Biome biome = world.getBiome(pos);
        float temp = biome.getTemperature(pos);

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

            DroughtPattern pattern = DroughtPatternRegistry.get(biome);

            //Tropical drought response
            if (temp > 0.9F && pattern != null) {

                float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));

                if (rainChance > 0.50F && random.nextFloat() < rainChance) {

                    BlockState nextState = Deciduous.SOCOTRA_CUCUMBER_LEAVES_VINE.get().getDefaultState();

                    world.setBlockState(pos, Deciduous.SOCOTRA_CUCUMBER_LEAVES_VINE.get().getDefaultState());

                    nextState = nextState.with(VineBlock.NORTH, state.get(VineBlock.NORTH)).with(VineBlock.EAST, state.get(VineBlock.EAST))
                            .with(VineBlock.SOUTH, state.get(VineBlock.SOUTH)).with(VineBlock.WEST, state.get(VineBlock.WEST));

                    world.setBlockState(pos, nextState, 3);
                }
            }

            //Subtropical response for cold
            if (temp < 0.89F && ((!"WINTER".equals(currentSeason) || !"LATE_FALL".equals(currentPhase))
                    && random.nextInt(35) == 0)) {

                BlockState nextState = Deciduous.SOCOTRA_CUCUMBER_LEAVES_VINE.get().getDefaultState();

                world.setBlockState(pos, Deciduous.SOCOTRA_CUCUMBER_LEAVES_VINE.get().getDefaultState());

                nextState = nextState.with(VineBlock.NORTH, state.get(VineBlock.NORTH)).with(VineBlock.EAST, state.get(VineBlock.EAST))
                        .with(VineBlock.SOUTH, state.get(VineBlock.SOUTH)).with(VineBlock.WEST, state.get(VineBlock.WEST));

                world.setBlockState(pos, nextState, 3);
            }

            //frost burn
            if ((("WINTER".equals(currentSeason) && doesWinterCauseFrostDamage(world, pos))
                    || ((isSummerColdBurning(world, pos)))) && random.nextInt(15) == 0) {

                world.destroyBlock(pos, false);
            }

            //heat burn/scorching
            else if ((nether && random.nextInt(2) == 0)) {

                world.destroyBlock(pos, false);
            }

            if ("SUMMER".equals(currentSeason) && doesSummerCauseScorching(world, pos) && (random.nextInt(15) == 0)) {

                world.destroyBlock(pos, false);
            }
        }


    @Override
    public boolean canGrow(IBlockReader worldIn, BlockPos pos, BlockState state, boolean isClient) {
        return false;
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, BlockState state) {
        return false;
    }

    @Override
    public void grow(ServerWorld worldIn, Random rand, BlockPos pos, BlockState state) {

    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 120;
    }

}
