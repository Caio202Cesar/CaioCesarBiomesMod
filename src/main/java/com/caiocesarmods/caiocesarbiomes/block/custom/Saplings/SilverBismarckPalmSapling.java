package com.caiocesarmods.caiocesarbiomes.block.custom.Saplings;

import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.features.TreeFeatures;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.block.ClimaticTree;
import com.caiocesarmods.caioclimates.block.Saplings.ClimaticSapling;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SoundType;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.feature.ConfiguredFeature;

import javax.annotation.Nullable;
import java.util.Random;

public class SilverBismarckPalmSapling extends ClimaticSapling {
    public SilverBismarckPalmSapling() {
        super(new SilverBismarckPalmSapling.BismarckPalmTree(), Properties.from(Blocks.OAK_SAPLING).hardnessAndResistance(0.0f)
                .sound(SoundType.PLANT));
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {

        return 80;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {

        return 60;
    }

    private static boolean doSummerAllowsTallTreeGrowth(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        return heat == SummerHeat.HOT || heat == SummerHeat.VERY_HOT || heat == SummerHeat.SCORCHING;
    }

    private static class BismarckPalmTree extends ClimaticTree {
        @Nullable
        @Override
        protected ConfiguredFeature<BaseTreeFeatureConfig, ?> getClimaticTreeFeature(Random random, boolean b, World world, BlockPos blockPos) {
            Biome biome = world.getBiome(blockPos);
            float temp = biome.getTemperature(blockPos);

            if (temp > 0.85 && doSummerAllowsTallTreeGrowth(world, blockPos)
                    && random.nextInt(10) == 0) {

                return TreeFeatures.TALL_SILVER_BISMARCK_PALM;
            }

            else {
                return TreeFeatures.SILVER_BISMARCK_PALM;
            }
        }
    }
}
