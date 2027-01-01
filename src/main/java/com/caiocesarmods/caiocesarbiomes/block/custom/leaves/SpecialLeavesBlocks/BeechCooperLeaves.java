package com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks;

import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.IGrowable;
import net.minecraft.block.LeavesBlock;
import net.minecraft.state.IntegerProperty;
import net.minecraft.state.StateContainer;
import net.minecraft.state.properties.BlockStateProperties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;

import java.util.Random;
import java.util.function.Supplier;

public class BeechCooperLeaves extends LeavesBlock implements IGrowable {
    public static final IntegerProperty AGE = BlockStateProperties.AGE_0_1;
    private final Supplier<Block> fallStage;
    private final Supplier<Block> frostDamage;

    public BeechCooperLeaves(LeavesBlock.Properties builder, Supplier<Block> fallStage, Supplier<Block> frostDamage) {
        super(builder);
        this.setDefaultState(this.getDefaultState().with(AGE, 0));
        this.fallStage = fallStage;
        this.frostDamage = frostDamage;

    }

    public IntegerProperty getAgeProperty() {
        return AGE;
    }

    public int getMaxAge() {
        return 1;
    }

    protected int getAge(BlockState state) {
        return state.get(this.getAgeProperty());
    }

    public BlockState withAge(BlockState state, int age) {
        return state.with(AGE, age);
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

        Season currentSeason = Season.getSeason(worldIn.getDayTime());
        SeasonalPhase currentPhase = SeasonalPhase.getPhase(worldIn.getDayTime());

        if ("SUMMER".equals(currentSeason)) {
            worldIn.setBlockState(pos, withAge(state, getMaxAge()), 2);
        }

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        //Fall transition
        if (fallStage != null) {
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
        }

        //Frost damage
        if (temp < 0.39F && frostDamage != null && "WINTER".equals(currentSeason) && random.nextInt(15) == 0) {

            BlockState newState = frostDamage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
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
}

