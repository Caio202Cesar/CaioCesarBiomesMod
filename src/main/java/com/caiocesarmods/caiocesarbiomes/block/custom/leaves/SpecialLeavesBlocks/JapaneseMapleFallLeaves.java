package com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks;

import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.IGrowable;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.item.Item;
import net.minecraft.state.IntegerProperty;
import net.minecraft.state.StateContainer;
import net.minecraft.state.properties.BlockStateProperties;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;
import java.util.function.Supplier;

public class JapaneseMapleFallLeaves extends LeavesBlock implements IGrowable {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_0_2;
    private final Supplier<Block> dormantStage;
    private final Supplier<Block> branchKill;
    private final Supplier<Block> branchBurn;

    public JapaneseMapleFallLeaves(Properties builder,
                                   Supplier<Block> dormantStage, Supplier<Block> branchKill, Supplier<Block> branchBurn) {
        super(builder);
        this.setDefaultState(this.getDefaultState().with(AGE, 0));
        this.dormantStage = dormantStage;
        this.branchKill = branchKill;
        this.branchBurn = branchBurn;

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

        return heat == SummerHeat.SCORCHING || heat == SummerHeat.UNBEARABLE;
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

        return (heat == SummerHeat.HOT || heat == SummerHeat.VERY_HOT) && !protectedByLeaves;

    }

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return 2;
    }

    protected int getAge(BlockState state) {
        return state.get(this.getAgeProperty());
    }

    public BlockState withAge(BlockState state, int age) {
        return state.with(AGE, age);
    }

    public boolean isMaxAge(BlockState state) {
        return state.get(this.getAgeProperty()) >= this.getMaxAge();
    }

    @Override
    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        super.randomTick(state, worldIn, pos, random); // keeps leaf decay working

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        boolean isNether = biome.getCategory() == Biome.Category.NETHER;

        //Winter
        if (isMaxAge(state)) {
            if (dormantStage != null) {
                //Zone 9 to 10
                if (temp > 0.8F && temp < 0.89F) {
                    if (("WINTER".equals(currentSeason) && random.nextInt(15) == 0)
                            || (!"FALL".equals(currentSeason) && !"WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                        BlockState newState = dormantStage.get().getDefaultState()
                                .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                    }
                }

                //Zone 7 to 8
                if (temp > 0.7F && temp < 0.79F) {
                    if (("WINTER".equals(currentSeason) && random.nextInt(10) == 0)
                            || (!"FALL".equals(currentSeason) && !"WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                        BlockState newState = dormantStage.get().getDefaultState()
                                .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                    }
                }

                //Zone 6
                if (temp > 0.6F && temp < 0.69F) {
                    if (("LATE_FALL".equals(currentSeason) && random.nextInt(75) == 0) ||
                            ("WINTER".equals(currentSeason) && random.nextInt(10) == 0)
                            || (!"FALL".equals(currentSeason) && !"WINTER".equals(currentSeason) && random.nextInt(2) == 0)) {

                        BlockState newState = dormantStage.get().getDefaultState()
                                .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                    }
                }

                //Zone 5 - 4
                if (temp > 0.4F && temp < 0.59F) {
                    if (("MID_FALL".equals(currentSeason) && random.nextInt(75) == 0) ||
                            ("LATE_FALL".equals(currentSeason) && random.nextInt(35) == 0) ||
                            (!"FALL".equals(currentSeason) && random.nextInt(2) == 0)) {

                        BlockState newState = dormantStage.get().getDefaultState()
                                .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

                        worldIn.setBlockState(pos, newState, 2);

                    }
                }

                //Scorching conditions
                if (branchKill != null) {
                    //frost burn
                    if ((("WINTER".equals(currentSeason) && doesWinterCauseFrostDamage(worldIn, pos))
                            || ((doesWarmerSeasonsCauseFrostDamage(worldIn, pos)))) && random.nextInt(15) == 0) {

                        BlockState newState = branchKill.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                        worldIn.setBlockState(pos, newState, 2);
                    }

                    //heat burn/scorching
                    if ("SUMMER".equals(currentSeason) && ((isBiomeHeatScorching(worldIn, pos))
                            || (isBiomeHeatScorchingWithoutSheltering(worldIn, pos))) && random.nextInt(15) == 0) {

                        BlockState newState = branchKill.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                        worldIn.setBlockState(pos, newState, 2);
                    }
                }

                if (branchBurn != null && isNether && random.nextInt(2) == 0) {
                    BlockState newState = branchBurn.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);
                    worldIn.setBlockState(pos, newState, 2);

                }
            } else {

                worldIn.setBlockState(pos, withAge(state, getMaxAge()), 2);
            }
        }
    }

    //If (age = 0 && climateUnsuitable) {return to lastStage}
    @Override
    public boolean canGrow(IBlockReader worldIn, BlockPos pos, BlockState state, boolean isClient) {
        //If climate is suitable (zone 11 to bellow = flowering // if it is zone 12 = randomTick to nextState when in age 0)
        return worldIn instanceof ServerWorld;
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, BlockState state) {
        return true;
    }

    public void grow(World worldIn, BlockPos pos, BlockState state) {
        int i = this.getAge(state) + this.getBonemealAgeIncrease(worldIn);
        int j = this.getMaxAge();
        if (i > j) {
            i = j;
        }

        worldIn.setBlockState(pos, this.withAge(state, i), 2);
    }

    protected int getBonemealAgeIncrease(World worldIn) {
        return MathHelper.nextInt(worldIn.rand, 2, 5);
    }

    @Override
    protected void fillStateContainer(StateContainer.Builder<Block, BlockState> builder) {
        super.fillStateContainer(builder);
        builder.add(AGE);
    }

    @Override
    public void grow(ServerWorld worldIn, Random rand, BlockPos pos, BlockState state) {
        this.grow(worldIn, pos, state);
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {return 90;}

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {return 100;}
}

