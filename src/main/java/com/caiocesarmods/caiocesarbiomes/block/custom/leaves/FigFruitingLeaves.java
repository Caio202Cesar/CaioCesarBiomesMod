package com.caiocesarmods.caiocesarbiomes.block.custom.leaves;

import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.OrchardTrees;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeatHelper;
import com.caiocesarmods.caioclimates.Seasons.Season;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenCustomHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.entity.item.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockRayTraceResult;
import net.minecraft.world.IBlockReader;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.IForgeShearable;

import java.util.Random;
import java.util.function.Supplier;

public class FigFruitingLeaves extends LeavesBlock implements IForgeShearable {
    private final Supplier<Block> nextStage;
    private final Supplier<Block> scorchedStage;
    private final Supplier<Item> fruitItem;

    public FigFruitingLeaves(Properties properties, Supplier<Block> nextStage, Supplier<Block> scorchedStage,
                             Supplier<Item> fruitItem) {
        super(properties);
        this.nextStage = nextStage;
        this.scorchedStage = scorchedStage;
        this.fruitItem = fruitItem;

    }

    public boolean ticksRandomly(BlockState state) {
        return true;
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
        Biome biome = worldIn.getBiome(pos);

        boolean isNether = biome.getCategory() == Biome.Category.NETHER;
        boolean isSummerScorching = heat == SummerHeat.UNBEARABLE;

        return isNether || isSummerScorching;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld worldIn, BlockPos pos, Random random) {
        String currentSeason = Season.getSeason(worldIn.getDayTime());

        Biome biome = worldIn.getBiome(pos);
        float temp = biome.getTemperature(pos);

        int distance = state.get(LeavesBlock.DISTANCE);
        boolean persistent = state.get(LeavesBlock.PERSISTENT);

        //Pattern for temperate climates
        if (nextStage != null) {
            if (!"SUMMER".equals(currentSeason) && random.nextInt(10) == 0) {

                Item item = fruitItem.get();

                ItemEntity itemEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5,
                        item.getDefaultInstance());
                worldIn.addEntity(itemEntity);

            BlockState newState = nextStage.get().getDefaultState().with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);

            }
        }

        if (scorchedStage != null && ((doesWinterCauseFrostDamage(worldIn, pos)) || (doesWarmerSeasonsCauseFrostDamage(worldIn, pos))
                || (isBiomeHeatScorching(worldIn, pos)))) {

            BlockState newState = scorchedStage.get().getDefaultState()
                    .with(LeavesBlock.DISTANCE, distance).with(LeavesBlock.PERSISTENT, persistent);

            worldIn.setBlockState(pos, newState, 2);
        }

    }

    @Override
    public ActionResultType onBlockActivated(BlockState state, World worldIn, BlockPos pos, PlayerEntity player, Hand handIn, BlockRayTraceResult hit) {
        if (!worldIn.isRemote) {

            ItemStack fruit = new ItemStack(fruitItem.get());
            ItemStack latex = new ItemStack(ModItems.FICUS_LATEX.get());

            ItemEntity fruitEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, fruit);
            ItemEntity latexEntity = new ItemEntity(worldIn, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, latex);

            worldIn.addEntity(fruitEntity);
            worldIn.addEntity(latexEntity);

            worldIn.setBlockState(pos, OrchardTrees.FIG_LEAVES.get().getDefaultState());

            worldIn.playSound(null, pos, SoundEvents.BLOCK_GRASS_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);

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
