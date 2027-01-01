package com.caiocesarmods.caiocesarbiomes.block.custom.fruiting;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Deciduous;
import com.caiocesarmods.caioclimates.Seasons.Season;
import net.minecraft.block.*;
import net.minecraft.block.material.PushReaction;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.IWorldReader;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ToolType;

import java.util.Random;

public class BaobabFlowerBlock extends Block {
    public BaobabFlowerBlock() {
        super(Properties.from(Blocks.BEEHIVE).zeroHardnessAndResistance().tickRandomly()
                .sound(SoundType.PLANT).notSolid().doesNotBlockMovement().harvestTool(ToolType.HOE));
    }

    public boolean ticksRandomly(BlockState state) {
        return true;
    }

    @SuppressWarnings("deprecation")
    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        super.randomTick(state, world, pos, random);

        Season currentSeason = Season.getSeason(world.getDayTime());

        Biome biome = world.getBiome(pos);
        float temp = biome.getTemperature(pos);

        if (random.nextInt(55) == 0) {
            world.setBlockState(pos, Deciduous.BAOBAB_FRUIT.get().getDefaultState());
        }

        //Frost kill buds even in hardiness zone 10
        if (temp < 0.89F && currentSeason == Season.WINTER && random.nextInt(5) == 0) {
            world.destroyBlock(pos, false);
        }
    }

    @SuppressWarnings("deprecation")
    @Override
    public boolean isValidPosition(BlockState state, IWorldReader world, BlockPos pos) {
        BlockState above = world.getBlockState(pos.up());

        return above.getBlock() == Deciduous.BAOBAB_STALK.get();
    }

    @OnlyIn(Dist.CLIENT)
    public static void registerRenderLayer() {
        RenderTypeLookup.setRenderLayer(Deciduous.BAOBAB_FLOWER.get(), RenderType.getCutout());

    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 50;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 10;
    }

    @SuppressWarnings("deprecation")
    @Override
    public PushReaction getPushReaction(BlockState state) {
        return PushReaction.DESTROY;
    }
}

