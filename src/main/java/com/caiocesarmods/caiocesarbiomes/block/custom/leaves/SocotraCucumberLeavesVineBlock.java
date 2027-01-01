package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Deciduous;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.*;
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
import java.util.function.Supplier;

public class SocotraCucumberLeavesVineBlock extends LeavesBlock implements IGrowable {
    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;

    public SocotraCucumberLeavesVineBlock(Properties properties, SummerHeat minSummerHeat, SummerHeat maxSummerHeat) {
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
        //Growth
        BlockPos down = pos.down();
        if (world.isAirBlock(down) && random.nextFloat() < 0.025F) { // 25% chance to grow
            world.setBlockState(down, this.getDefaultState(), 2);
        }

        //Seasonal dry out
        Season currentSeason = Season.getSeason(world.getDayTime());
        SeasonalPhase currentPhase = SeasonalPhase.getPhase(world.getDayTime());

        Biome biome = world.getBiome(pos);
        float temp = biome.getTemperature(pos);

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

            DroughtPattern pattern = DroughtPatternRegistry.get(biome);

            //Tropical drought response
            if (temp > 0.9F && pattern != null) {

                float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));
                float dryness = 1.0F - rainChance;

                if (dryness > 0.90F && random.nextFloat() < dryness) {

                    BlockState dryState = Deciduous.SOCOTRA_CUCUMBER_BRANCHES_VINE.get().getDefaultState();

                    world.setBlockState(pos, Deciduous.SOCOTRA_CUCUMBER_BRANCHES_VINE.get().getDefaultState());

                    dryState = dryState.with(VineBlock.NORTH, state.get(VineBlock.NORTH)).with(VineBlock.EAST, state.get(VineBlock.EAST))
                            .with(VineBlock.SOUTH, state.get(VineBlock.SOUTH)).with(VineBlock.WEST, state.get(VineBlock.WEST));

                    world.setBlockState(pos, dryState, 3);
                }
            }

            //Subtropical response for cold
            if (temp < 0.89F && (("WINTER".equals(currentSeason) && random.nextInt(15) == 0) ||
                    ("LATE_FALL".equals(currentPhase) && random.nextInt(35) == 0))) {

                BlockState dryState = Deciduous.SOCOTRA_CUCUMBER_BRANCHES_VINE.get().getDefaultState();

                world.setBlockState(pos, Deciduous.SOCOTRA_CUCUMBER_BRANCHES_VINE.get().getDefaultState());

                dryState = dryState.with(VineBlock.NORTH, state.get(VineBlock.NORTH)).with(VineBlock.EAST, state.get(VineBlock.EAST))
                        .with(VineBlock.SOUTH, state.get(VineBlock.SOUTH)).with(VineBlock.WEST, state.get(VineBlock.WEST));

                world.setBlockState(pos, dryState, 3);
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
        return true;
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, BlockState state) {
        return true;
    }

    @Override
    public void grow(ServerWorld worldIn, Random rand, BlockPos pos, BlockState state) {
        BlockPos down = pos.down();
        if (worldIn.isAirBlock(down)) {
            worldIn.setBlockState(down, Deciduous.SOCOTRA_CUCUMBER_LEAVES_VINE.get().getDefaultState(), 2);
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 60;
    }

    @OnlyIn(Dist.CLIENT)
    public static void registerRenderLayer() {
        RenderTypeLookup.setRenderLayer(Deciduous.SOCOTRA_CUCUMBER_LEAVES_VINE.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.SOCOTRA_CUCUMBER_BRANCHES_VINE.get(), RenderType.getCutout());
    }
}
