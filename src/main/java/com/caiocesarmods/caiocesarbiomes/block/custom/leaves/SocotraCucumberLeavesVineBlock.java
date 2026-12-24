package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Deciduous;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.IGrowable;
import net.minecraft.block.LeavesBlock;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

import java.util.Random;
import java.util.function.Supplier;

public class SocotraCucumberLeavesVineBlock extends LeavesBlock implements IGrowable {
    private final Supplier<Block> dryStage;
    private final Supplier<Block> scorchedStage;
    private final SummerHeat minSummerHeat;
    private final SummerHeat maxSummerHeat;

    public SocotraCucumberLeavesVineBlock(Properties properties, Supplier<Block> dryStage,
                                          Supplier<Block> scorchedStage,
                                          SummerHeat minSummerHeat, SummerHeat maxSummerHeat) {
        super(properties);
        this.dryStage = dryStage;
        this.scorchedStage = scorchedStage;
        this.minSummerHeat = minSummerHeat;
        this.maxSummerHeat = maxSummerHeat;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        //Growth
        BlockPos down = pos.down();
        if (world.isAirBlock(down) && random.nextFloat() < 0.025F) { // 25% chance to grow
            world.setBlockState(down, this.getDefaultState(), 2);
        }

        //Seasonal dry out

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
    }
}
