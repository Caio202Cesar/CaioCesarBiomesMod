package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDeciduousLeaves;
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
import java.util.function.BiPredicate;
import java.util.function.Supplier;

//TemperateDeciduousLeaves mechanism + mechanism to get bald in tropical climates during dry season.
public class BaldCypressLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> fallStage;
    private final Supplier<Block> dryTropicalStage;
    private final Supplier<Block> frostDamage;
    private final BiPredicate<ServerWorld, BlockPos> winterDamageZone;

    public BaldCypressLeaves(Properties properties,
                             Supplier<Block> fallStage,
                             Supplier<Block> dryTropicalStage,
                             Supplier<Block> frostDamage,
                             BiPredicate<ServerWorld, BlockPos> winterDamageZone) {

        super(properties);
        this.fallStage = fallStage;
        this.dryTropicalStage = dryTropicalStage;
        this.frostDamage = frostDamage;
        this.winterDamageZone = winterDamageZone;
    }

    private boolean doesWinterCauseFrostDamage(ServerWorld world, BlockPos pos) {
        return winterDamageZone.test(world, pos);
    }

    private static boolean isSummerColdBurning(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        return heat == SummerHeat.ICY;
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

        boolean isRiver = biome.getCategory() == Biome.Category.RIVER;

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        DroughtPattern pattern = DroughtPatternRegistry.get(biome);

        if (pattern == null) {
            return;
        }

        float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));
        float dryness = 1.0F - rainChance;

        //Tropical drought response
        if (dryTropicalStage != null && temp > 0.9F && !isRiver && dryness > 0.85F && random.nextFloat() < dryness) {

            BlockState newState = dryTropicalStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }

        if (fallStage != null) {
            //Zone 10
            if (temp > 0.85F && temp < 0.89F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(65) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(25) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone 9
            if (temp > 0.8F && temp < 0.84F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(45) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(15) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone 8
            if (temp > 0.75F && temp < 0.84F) {
                if (("MID_FALL".equals(currentPhase) && random.nextInt(55) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(5) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone 7-6
            if (temp > 0.65F && temp < 0.74F) {
                if (("EARLY_FALL".equals(currentPhase) && random.nextInt(55) == 0)
                        || ("MID_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(15) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(5) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone 6-5
            if (temp > 0.5F && temp < 0.64F) {
                if (("EARLY_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("MID_FALL".equals(currentPhase) && random.nextInt(25) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(5) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone 4
            if (temp > 0.4F && temp < 0.49F) {
                if (("EARLY_FALL".equals(currentPhase) && random.nextInt(15) == 0)
                        || ("MID_FALL".equals(currentPhase) && random.nextInt(5) == 0)
                        || (("LATE_FALL".equals(currentPhase) || "WINTER".equals(currentSeason))
                        && random.nextInt(2) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Zone boreal
            if (temp > 0.39F) {
                if (("FALL".equals(currentSeason) && random.nextInt(5) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }
        }

        if (frostDamage != null && ("WINTER".equals(currentSeason) &&
                doesWinterCauseFrostDamage(worldIn, pos) || isSummerColdBurning(worldIn, pos))
                && random.nextInt(15) == 0) {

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
