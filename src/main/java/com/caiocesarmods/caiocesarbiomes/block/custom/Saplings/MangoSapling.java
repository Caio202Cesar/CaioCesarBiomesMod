package com.caiocesarmods.caiocesarbiomes.block.custom.Saplings;

import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPattern;
import com.caiocesarmods.caioclimates.Climate.Drought.DroughtPatternRegistry;
import com.caiocesarmods.caioclimates.Seasons.Season;import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.features.TreeFeatures;

import com.caiocesarmods.caioclimates.block.ClimaticBigTree;
import com.caiocesarmods.caioclimates.block.Saplings.ClimaticSapling;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.trees.BigTree;
import net.minecraft.block.trees.Tree;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResultType;
import net.minecraft.util.Direction;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.util.text.StringTextComponent;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import javax.annotation.Nullable;
import java.util.Random;

public class MangoSapling extends ClimaticSapling {
    public MangoSapling() {
        super(new MangoTree(), Properties.from(Blocks.OAK_SAPLING).hardnessAndResistance(0.0f)
                .sound(SoundType.PLANT));
    }

    //Hardy to zone 10 (requires hot summers)
    private static boolean isSummerAllowed(World world, BlockPos pos) {
        SummerHeat heat = SummerHeat.fromTemperature(SummerHeatHelper.get(world, pos));
        return heat == SummerHeat.HOT || heat == SummerHeat.WARM;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(world.getDayTime());

        float biomeTemp = world.getBiome(pos).getTemperature(pos);
        float minTemp = 0.85f;
        float maxTemp = 1.6f;

        if (biomeTemp >= minTemp && biomeTemp <= maxTemp && isSummerAllowed(world, pos)) {
            // Only attempt natural growth in suitable biomes
            super.randomTick(state, world, pos, random);
        }

        if (biomeTemp < minTemp && "WINTER".equals(currentSeason) && random.nextInt(3) == 0) {
            world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
        }

        if (biomeTemp > maxTemp && random.nextInt(3) == 0) {
            world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
        }
    }

    @Override
    public boolean canGrow(IBlockReader worldIn, BlockPos pos, BlockState state, boolean isClient) {
        if (!(worldIn instanceof World)) {
            return false;
        }

        World world = (World) worldIn;
        Biome biome = world.getBiome(pos);

        float temp = biome.getTemperature(pos);

        // ---- YOUR TEMPERATURE RESTRICTION LOGIC ----
        boolean tooHot = temp > 1.6F;
        boolean tooCold = temp < 0.85F;

        if (tooHot || tooCold) {
            return false;
        }

        if (!isSummerAllowed(world, pos)) return false;

        return super.canGrow(worldIn, pos, state, isClient);
    }

    @Override
    public boolean canUseBonemeal(World worldIn, Random random, BlockPos pos, BlockState state) {
        // Always allow for the check, we'll block in grow()
        return true;
    }

    @Override
    public ActionResultType onBlockActivated(BlockState state, World worldIn, BlockPos pos, PlayerEntity player, Hand handIn, BlockRayTraceResult hit) {
        if (!worldIn.isRemote) {
            float temp = worldIn.getBiome(pos).getTemperature(pos);
            float minTemp = 0.85f, maxTemp = 1.6f;

            if (temp < minTemp) {
                player.sendMessage(
                        new StringTextComponent("This biome is too cold for this sapling."),
                        player.getUniqueID()
                );
                return ActionResultType.SUCCESS; // Prevent further processing if needed
            }

            if (temp > maxTemp) {
                player.sendMessage(
                        new StringTextComponent("This biome is too hot for this sapling."),
                        player.getUniqueID()
                );
                return ActionResultType.SUCCESS; // Prevent further processing if needed
            }

            if (!isSummerAllowed(worldIn, pos)) {
                player.sendMessage(
                        new StringTextComponent("Summers are too cold or too schorching for this sapling."),
                        player.getUniqueID()
                );
                return ActionResultType.SUCCESS;
            }

            // If temp is in range, optionally allow normal processing:
            // return super.onBlockActivated(...);
            return super.onBlockActivated(state, worldIn, pos, player, handIn, hit);
        }
        return ActionResultType.SUCCESS;
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 80;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 60;
    }

    private static boolean isBiomeArid(World world, BlockPos pos) {
        Biome biome = world.getBiome(pos);

        DroughtPattern pattern = DroughtPatternRegistry.get(biome);
        return pattern == DroughtPattern.ARID || pattern == DroughtPattern.SEMI_ARID_SUMMER_RAIN || pattern == DroughtPattern.SEMI_ARID_WINTER_RAIN;
    }

    private static class MangoTree extends ClimaticBigTree {
        @Nullable
        @Override
        protected ConfiguredFeature<BaseTreeFeatureConfig, ?> getHugeClimaticTreeFeature(Random random, World world, BlockPos blockPos) {
            Biome biome = world.getBiome(blockPos);
            float temp = biome.getTemperature(blockPos);

            if (temp > 0.9F || !isBiomeArid(world, blockPos)) {
                return TreeFeatures.LARGE_MANGO_TREE;
            }

            //Mango trees don't get this large in subtropical or arid/semi-arid biomes.
            return null;
        }

        @Nullable
        @Override
        protected ConfiguredFeature<BaseTreeFeatureConfig, ?> getClimaticTreeFeature(Random random, boolean b, World world, BlockPos blockPos) {
            if (random.nextInt(10) == 0) {
                return TreeFeatures.MANGO_TREE;
            } else {
                return TreeFeatures.MANGO_FANCY_TREE;
            }
        }
    }
}
