package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;
import net.minecraftforge.common.ToolType;

import java.util.Random;
import java.util.function.Supplier;

public class TeaLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> scorchedStage;

    public TeaLeaves(Properties properties, Supplier<Block> scorchedStage) {
        super(properties);
        this.scorchedStage = scorchedStage;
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

    public boolean ticksRandomly(BlockState state) {return true;}

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        //Scorching conditions
        if (scorchedStage != null && ((doesWinterCauseFrostDamage(worldIn, pos)) || (doesWarmerSeasonsCauseFrostDamage(worldIn, pos))
        || (isBiomeHeatScorching(worldIn, pos)) || (isBiomeHeatScorchingWithoutSheltering(worldIn, pos)))) {

            BlockState newState = scorchedStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }
    }

    @Override
    public ActionResultType onBlockActivated(BlockState state, World worldIn, BlockPos pos, PlayerEntity player, Hand handIn, BlockRayTraceResult hit) {
        if (!worldIn.isRemote) {
            Random random = new Random();
            double chance = 0.17;

            if (random.nextDouble() < chance) {
                ItemStack itemStack = new ItemStack(ModItems.TEA_LEAF.get());
                ItemEntity itemEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, itemStack);

                worldIn.addEntity(itemEntity);

                worldIn.playSound(null, pos, SoundEvents.BLOCK_GRASS_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
            }
        }

        return ActionResultType.SUCCESS;
    }

    public int getFlammability(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 90;
    }

    public int getFireSpreadSpeed(BlockState state, IBlockReader world, BlockPos pos, Direction face) {
        return 100;
    }
}
