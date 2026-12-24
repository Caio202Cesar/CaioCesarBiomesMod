package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caioclimates.Seasons.SeasonalPhase;
import com.caiocesarmods.caioclimates.block.ModBlocks;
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

public class SocotraCumcumberLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> dryStage;
    private final Supplier<Block> scorchedStage;

    public SocotraCumcumberLeaves(Properties properties, Supplier<Block> dryStage,
                                  Supplier<Block> scorchedStage) {
        super(properties);
        this.dryStage = dryStage;
        this.scorchedStage = scorchedStage;
    }

    //Drying out pattern of acacia with subtropical fall/winter leaf drop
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

        if (dryStage != null) {

            DroughtPattern pattern = DroughtPatternRegistry.get(biome);

            //Tropical drought response
            if (temp > 0.9F && pattern != null) {

                float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));
                float dryness = 1.0F - rainChance;

                if (dryness > 0.90F && random.nextFloat() < dryness) {

                    BlockState newState = dryStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                            .with(LeavesBlock.PERSISTENT, persistent);

                    worldIn.setBlockState(pos, newState, 2);
                }
            }

            //Subtropical response for cold
        }

            DroughtPattern pattern = DroughtPatternRegistry.get(biome);

            if (pattern == null) {
                return;
            }

            float rainChance = pattern.getRainChance(SeasonalPhase.valueOf(currentPhase));
            float dryness = 1.0F - rainChance;

            if (dryness > 0.85F && random.nextFloat() < dryness) {

                BlockState newState = dryTropicalStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance)
                        .with(LeavesBlock.PERSISTENT, persistent);

                worldIn.setBlockState(pos, newState, 2);
            }
        }

    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
