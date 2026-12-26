package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDeciduousLeaves;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;
import java.util.function.BiPredicate;
import java.util.function.Supplier;

public class JapaneseMapleLeaves extends TemperateDeciduousLeaves {
    public JapaneseMapleLeaves(Properties properties,
                               Supplier<Block> fallStage,
                               Supplier<Item> fruitItem,
                               Supplier<Block> leafBurning,
                               BiPredicate<ServerWorld, BlockPos> winterDamageZone,
                               SummerHeat minSummerHeat, SummerHeat maxSummerHeat,
                               boolean doesDropFruit) {

        super(properties, fallStage, fruitItem, leafBurning, winterDamageZone, minSummerHeat, maxSummerHeat, doesDropFruit);
    }

    private static boolean doesWinterCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature();

        return "WINTER".equals(currentSeason) && temp < 0.7F;
    }

    public static boolean doesWarmerSeasonsCauseFrostDamage(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        return heat == SummerHeat.ICY || heat == SummerHeat.TUNDRA_COLD;
    }

    public static boolean isBiomeHeatScorching(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        Biome biome = worldIn.getBiome(pos);

        boolean isNether = biome.getCategory() == Biome.Category.NETHER;
        boolean isSummerScorching = heat == SummerHeat.SCORCHING || heat == SummerHeat.UNBEARABLE;

        return isNether || isSummerScorching;
    }

    private static boolean isProtectedByLeaves(ServerWorld world, BlockPos pos) {

        BlockPos.Mutable mutable = new BlockPos.Mutable();

        for (int y = pos.getY() + 1; y < world.getHeight(); y++) {
            mutable.setPos(pos.getX(), y, pos.getZ());
            BlockState state = world.getBlockState(mutable);

            if (state.getBlock() instanceof LeavesBlock) {
                return true; // Found canopy → protected
            }

            if (world.canSeeSky(mutable)) {
                return false; // Open sky → not protected
            }
        }

        return false;
    }

    public static boolean isBiomeHeatScorchingWithoutSheltering(ServerWorld worldIn, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(worldIn, pos));
        boolean protectedByLeaves = isProtectedByLeaves(worldIn, pos);

        return heat == SummerHeat.VERY_HOT && !protectedByLeaves;

    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());
        String currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        boolean nether = biome.getCategory() == Biome.Category.NETHER;

        if (fallStage != null) {
            //Zone 10
            if (temp > 0.85F && temp < 0.89F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(65) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(25) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone 9
            if (temp > 0.8F && temp < 0.84F) {
                if (("LATE_FALL".equals(currentPhase) && random.nextInt(45) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(15) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Zone 8
            if (temp > 0.75F && temp < 0.79F) {
                if (("MID_FALL".equals(currentPhase) && random.nextInt(55) == 0)
                        || ("LATE_FALL".equals(currentPhase) && random.nextInt(35) == 0)
                        || ("WINTER".equals(currentSeason) && random.nextInt(5) == 0)) {

                    BlockState newState = fallStage.get().getDefaultState()
                            .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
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

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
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

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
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

                    if (doesDropFruit && fruitItem != null) {
                        Item item = fruitItem.get();

                        ItemEntity itemEntity = new ItemEntity(
                                worldIn,
                                pos.getX() + 0.5,
                                pos.getY() + 1,
                                pos.getZ() + 0.5,
                                item.getDefaultInstance()
                        );

                        worldIn.addEntity(itemEntity);
                    }
                }
            }

            //Scorching conditions
            if (scorchedStage != null && ((doesWinterCauseFrostDamage(worldIn, pos)) || (doesWarmerSeasonsCauseFrostDamage(worldIn, pos))
                    || (isBiomeHeatScorching(worldIn, pos)) || (isBiomeHeatScorchingWithoutSheltering(worldIn, pos)))) {

                BlockState newState = scorchedStage.get().getDefaultState()
                        .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {return 90;}

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {return 100;}
}

