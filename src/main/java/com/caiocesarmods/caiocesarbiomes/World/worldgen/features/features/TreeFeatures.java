package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.features;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.DioeciousTree.ModFeature;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.TrunkPlacers.*;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.FoliagePlacers.*;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.TreeDecorators.*;
import com.caiocesarmods.caiocesarbiomes.block.ModWood;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.*;
import com.google.common.collect.ImmutableList;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.registry.Registry;
import net.minecraft.util.registry.WorldGenRegistries;
import net.minecraft.world.gen.Heightmap;
import net.minecraft.world.gen.blockstateprovider.SimpleBlockStateProvider;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.foliageplacer.*;
import net.minecraft.world.gen.treedecorator.AlterGroundTreeDecorator;
import net.minecraft.world.gen.trunkplacer.*;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.OptionalInt;

public class TreeFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, CaioCesarBiomesMod.MOD_ID);

    //Weeping Willow
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_WEEPING_WILLOW = register("big_weeping_willow",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.WILLOW_LOG),
                    new SimpleBlockStateProvider(States.WEEPING_WILLOW_LEAVES),
                    new WeepingFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(7, 3, 1),
                    new TwoLayerFeature(1, 0, 2)).setIgnoreVines().build())));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WEEPING_WILLOW_FANCY = register("weeping_willow_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.WILLOW_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.WEEPING_WILLOW_LEAVES),
                    new WeepingFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Baobab
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BAOBAB_TREE = register("baobab_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.BAOBAB_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.BAOBAB_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new BaobabTrunkPlacer(16, 4, 2, 3),
                    new TwoLayerFeature(1, 0, 2)))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));


    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ACACIA_TREE_WITH_GLORIOSA = register("acacia_with_gloriosa",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ACACIA_LOG),
                    new SimpleBlockStateProvider(States.ACACIA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT100)).setIgnoreVines().build()));

    //Desert Rose Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SOCOTRA_DESERT_ROSE_TREE = register("socotra_desert_rose_tree",
                    Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(
                            new SimpleBlockStateProvider(States.DESERT_ROSE_LOG),
                            new SimpleBlockStateProvider(TreeFeatures.States.DESERT_ROSE_LEAVES),
                            new DesertRoseFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                            new DesertRoseTrunkPlacer(5, 2, 1),
                            new TwoLayerFeature(0, 0, 0))).setMaxWaterDepth(Integer.MAX_VALUE)
                            .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines().build()));

    //Holm Oak Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HOLM_OAK_TREE = register("holm_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HOLM_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.HOLM_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HOLM_OAK_FANCY_TREE = register("holm_oak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.HOLM_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.HOLM_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Cork Oak Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CORK_OAK_TREE = register("cork_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CORK_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.CORK_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CORK_OAK_FANCY_TREE = register("cork_oak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.CORK_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.CORK_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Mediterranean Bushes
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> KERMES_OAK_SHRUB = register("kermes_oak_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HOLM_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.KERMES_OAK_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> KERMES_OAK_TREE = register("kermes_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HOLM_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.KERMES_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COMMON_MYRTLE_SHRUB = register("common_myrtle_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MYRTACEAE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.COMMON_MYRTLE_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));
    /*
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SCRUB_OAK_SHRUB = register("scrub_oak_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.WHITE_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SCRUB_OAK_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));*/

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MOCK_PRIVET_SHRUB = register("mock_privet_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PRIVET_LOG),
                    new SimpleBlockStateProvider(States.MOCK_PRIVET_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_OAK_SHRUB = register("red_oak_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_OAK_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));
    //Toyon

    //Oleander Shrubs
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_OLEANDER_SHRUB = register("red_oleander_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.RED_OLEANDER_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WHITE_OLEANDER_SHRUB = register("white_oleander_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.WHITE_OLEANDER_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINK_OLEANDER_SHRUB = register("pink_oleander_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.PINK_OLEANDER_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DARK_PINK_OLEANDER_SHRUB = register("dark_pink_oleander_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.DARK_PINK_OLEANDER_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Ocotea Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_FOREST_FANCY_TREE = register("forest_ocotea_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045,
                            Features.Placements.BEES_0002_PLACEMENT
                            , ModFeatures.Placements.SPANISH_MOSS_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_FOREST_TREE = register("forest_ocotea_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_FOREST_FANCY_TREE_WITH_IVY = register("forest_ocotea_fancy_tree_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_FOREST_TREE_WITH_IVY = register("forest_ocotea_tree_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_JUNGLE_TREE = register("jungle_ocotea_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(8, 16, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT075, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_JUNGLE_FANCY_TREE = register("jungle_ocotea_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(8, 16, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT075, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_JUNGLE_TREE_WITH_IVY = register("ivy_jungle_ocotea_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(8, 16, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OCOTEA_JUNGLE_FANCY_TREE_WITH_IVY = register("ivy_jungle_ocotea_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(8, 16, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HIGHLAND_OCOTEA_TREE = register("highland_ocotea_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(6, 2, 1),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setMaxWaterDepth(Integer.MAX_VALUE).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045,
                            ModFeatures.Placements.GOLDEN_KIWI_VINE_PLACEMENT, Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HIGHLAND_OCOTEA_TREE_WITH_IVY = register("highland_ocotea_tree_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OCOTEA_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(6, 2, 1),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setMaxWaterDepth(Integer.MAX_VALUE).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));

    // Phoebe Zhennan (Laurel Jungle Tree)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PHOEBE_ZHENNAN_TREE = register("phoebe_zhennan_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.PHOEBE_ZHENNAN_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(4), FeatureSpread.create(3), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(5, 7, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_PHOEBE_ZHENNAN_TREE = register("mega_phoebe_zhennan_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PHOEBE_ZHENNAN_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(8, 16, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT075, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_PHOEBE_ZHENNAN_TREE2 = register("mega_phoebe_zhennan_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                            new SimpleBlockStateProvider(TreeFeatures.States.PHOEBE_ZHENNAN_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(18, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT075,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_PHOEBE_ZHENNAN_TREE_WITH_IVY = register("ivy_mega_phoebe_zhennan_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PHOEBE_ZHENNAN_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(8, 16, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_PHOEBE_ZHENNAN_TREE2_WITH_IVY = register("ivy_mega_phoebe_zhennan_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PHOEBE_ZHENNAN_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(18, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));

    //Red and swampbay
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> REDBAY_FANCY_TREE = register("redbay_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.REDBAY_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045,
                            Features.Placements.BEES_0002_PLACEMENT, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> REDBAY_TREE = register("redbay_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.REDBAY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SWAMPBAY_TREE = register("swampbay_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SWAMPBAY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));

    //Mesquite Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MESQUITE_FANCY_TREE = register("mesquite_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MESQUITE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.MESQUITE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MESQUITE_TREE = register("mesquite_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MESQUITE_LOG),
                    new SimpleBlockStateProvider(States.MESQUITE_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0)),
                    new FancyTrunkPlacer(6, 10, 0),
                    new TwoLayerFeature(1, 1, 2, OptionalInt.of(4)))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines().build())));

    //Coast Cottonwood Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COAST_COTTONWOOD_TREE = register("coast_cottonwood_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COAST_COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(States.COAST_COTTONWOOD_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COAST_COTTONWOOD_FANCY_TREE = register("coast_cottonwood_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COAST_COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(States.COAST_COTTONWOOD_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_COAST_COTTONWOOD_TREE = register("coast_cottonwood_big_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COAST_COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(States.COAST_COTTONWOOD_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new CoastalLeaningTrunkPlacer(0, 3,  2,  4,  5),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Fig Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> FORKY_FIG_TREE = register("forky_fig_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.FIG_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WHITE_FIG_TREE = register("white_fig_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.WHITE_FIG_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> FIG_BUSH = register("fig_bush",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.FIG_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WHITE_FIG_BUSH = register("white_fig_bush",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.WHITE_FIG_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Olive Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OLIVE_TREE = register("olive_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OLIVE_LOG),
                    new SimpleBlockStateProvider(States.OLIVE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_OLIVE_TREE = register("olive_big_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.OLIVE_LOG),
                    new SimpleBlockStateProvider(States.OLIVE_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(6, 2, 1),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Tropical Almond Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TROPICAL_ALMOND_BIG_TREE = register("tropical_almond_big_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.TROPICAL_ALMOND_LOG),
                    new SimpleBlockStateProvider(States.TROPICAL_ALMOND_LEAVES),
                    new JungleFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(10, 18, 4),
                    new TwoLayerFeature(1, 0, 1)))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TROPICAL_ALMOND_TREE = register("tropical_almond_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.TROPICAL_ALMOND_LOG),
                    new SimpleBlockStateProvider(States.TROPICAL_ALMOND_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 3),
                    new StraightTrunkPlacer(8, 6, 0),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TROPICAL_ALMOND_FANCY_TREE = register("tropical_almond_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.TROPICAL_ALMOND_LOG),
                    new SimpleBlockStateProvider(States.TROPICAL_ALMOND_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Southern Magnolia Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SOUTHERN_MAGNOLIA_TREE = register("southern_magnolia_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SOUTHERN_MAGNOLIA_LOG),
                    new SimpleBlockStateProvider(States.SOUTHERN_MAGNOLIA_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(5, 3, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).build()));

    //Pomegranate Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> POMEGRANATE_TREE = register("pomegranate_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.POMEGRANATE_LOG),
                    new SimpleBlockStateProvider(States.POMEGRANATE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    ///Crape Myrtle Trees (hardy from zone 6(>0.65)-7 to 10, root hardy to zone 5-6(<0.64F))
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_CRAPE_MYRTLE_TREE = register("red_crape_myrtle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.RED_CRAPE_MYRTLE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PURPLE_CRAPE_MYRTLE_TREE = register("purple_crape_myrtle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.PURPLE_CRAPE_MYRTLE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WHITE_CRAPE_MYRTLE_TREE = register("white_crape_myrtle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.WHITE_CRAPE_MYRTLE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINK_CRAPE_MYRTLE_TREE = register("pink_crape_myrtle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.PINK_CRAPE_MYRTLE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).build()));
    //Small variation from colder climates
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_CRAPE_MYRTLE_BUSH = register("red_crape_myrtle_bush",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.RED_CRAPE_MYRTLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(2, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PURPLE_CRAPE_MYRTLE_BUSH = register("purple_crape_myrtle_bush",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.PURPLE_CRAPE_MYRTLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(2, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WHITE_CRAPE_MYRTLE_BUSH = register("white_crape_myrtle_bush",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.WHITE_CRAPE_MYRTLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(2, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINK_CRAPE_MYRTLE_BUSH = register("pink_crape_myrtle_bush",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CRAPE_MYRTLE_LOG),
                    new SimpleBlockStateProvider(States.PINK_CRAPE_MYRTLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(2, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));

    //Southern Wax Myrtle Shrub
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SOUTHERN_WAX_MYRTLE_SHRUB = register("southern_wax_myrtle_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.BAYBERRY_LOG),
                    new SimpleBlockStateProvider(States.SOUTHERN_WAX_MYRTLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 1, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Stone Pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> STONE_PINE_TREE = register("stone_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STONE_PINE_LOG),
                    new SimpleBlockStateProvider(States.STONE_PINE_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(8, 6, 0),
                    new TwoLayerFeature(2, 0, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL))))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> STONE_PINE_TREE2 = register("stone_pine_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STONE_PINE_LOG),
                    new SimpleBlockStateProvider(States.STONE_PINE_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new StraightTrunkPlacer(8, 6, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines()
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    //Aleppo Pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ALEPPO_PINE = register("aleppo_pine",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.STONE_PINE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.ALEPPO_PINE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(7, 6, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    //Maritime Pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MARITIME_PINE = register("maritime_pine",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.STONE_PINE_LOG),
                    new SimpleBlockStateProvider(States.MARITIME_PINE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(10, 11, 3), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    //Brutia Pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BRUTIA_PINE_FANCY_TREE = register("brutia_pine_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STONE_PINE_LOG),
                    new SimpleBlockStateProvider(States.BRUTIA_PINE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BRUTIA_PINE_FORKY_TREE = register("brutia_pine_forky_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STONE_PINE_LOG),
                    new SimpleBlockStateProvider(States.BRUTIA_PINE_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).setIgnoreVines().build()));

    //Schima Tree (laurel and oak forests)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SCHIMA_TREE_TALL = register("schima_tree_tall",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.TEA_LOG),
                    new SimpleBlockStateProvider(States.SCHIMA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(10, 11, 3), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SCHIMA_TREE = register("schima_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.TEA_LOG),
                    new SimpleBlockStateProvider(States.SCHIMA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Indian Coral Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> INDIAN_CORAL_TREE = register("indian_coral_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ERYTHRINA_LOG),
                    new SimpleBlockStateProvider(States.INDIAN_CORAL_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT, ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> INDIAN_CORAL_FANCY_TREE = register("indian_coral_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ERYTHRINA_LOG),
                    new SimpleBlockStateProvider(States.INDIAN_CORAL_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT, ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DRY_INDIAN_CORAL_TREE = register("dry_indian_coral_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ERYTHRINA_LOG),
                    new SimpleBlockStateProvider(States.INDIAN_CORAL_BRANCHES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT, ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DRY_INDIAN_CORAL_FANCY_TREE = register("dry_indian_coral_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ERYTHRINA_LOG),
                    new SimpleBlockStateProvider(States.INDIAN_CORAL_BRANCHES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT, ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Avocado Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> AVOCADO_TREE = register("avocado_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.AVOCADO_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            ModFeatures.Placements.RESURRECTION_FERN_PLACEMENT))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> IVY_AVOCADO_TREE = register("avocado_tree_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.AVOCADO_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_002_PLACEMENT)).build()));
    //Machillus
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MACHILLUS_TREE = register("machillus_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.MACHILLUS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT045, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            ModFeatures.Placements.RESURRECTION_FERN_PLACEMENT))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_MACHILLUS_TREE = register("big_machillus_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.MACHILLUS_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new UmbrellaTrunkPlacer(6, 4, 2, 5, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_MACHILLUS_TREE = register("ancient_machillus_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.MACHILLUS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> IVY_MACHILLUS_TREE = register("machillus_tree_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.MACHILLUS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Crabapple Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINK_CRABAPPLE_TREE = register("pink_crabapple_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.PINK_CRABAPPLE_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WHITE_CRABAPPLE_TREE = register("white_crabapple_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.WHITE_CRABAPPLE_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_CRABAPPLE_TREE = register("red_crabapple_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.RED_CRABAPPLE_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Loquat Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LOQUAT_TREE = register("loquat_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.LOQUAT_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Elderberry Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ELDERBERRY_TREE = register("elderberry_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ELDERBERRY_LOG),
                    new SimpleBlockStateProvider(States.ELDERBERRY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(3, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Strawberry Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> STRAWBERRY_TREE1 = register("strawberry_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STRAWBERRY_TREE_LOG),
                    new SimpleBlockStateProvider(States.STRAWBERRY_TREE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> STRAWBERRY_TREE2 = register("strawberry_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STRAWBERRY_TREE_LOG),
                    new SimpleBlockStateProvider(States.STRAWBERRY_TREE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Italian Cypress Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ITALIAN_CYPRESS_TREE = register("italian_cypress_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ITALIAN_CYPRESS_LOG),
                    new SimpleBlockStateProvider(States.ITALIAN_CYPRESS_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(1, 0), FeatureSpread.create(1, 1),
                            FeatureSpread.create(1, 0)),
                    new StraightTrunkPlacer(16, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));

    //Red Kapok Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_KAPOK_TREE = register("red_kapok_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.JUNGLE_LOG),
                    new SimpleBlockStateProvider(States.RED_KAPOK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));


    //Forest Acacia Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> FOREST_ACACIA_TREE = register("forest_acacia_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.ACACIA_LOG),
                    new SimpleBlockStateProvider(States.ACACIA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Japanese Maple Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> JAPANESE_MAPLE_TREE = register("japanese_maple_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JAPANESE_MAPLE_LOG),
                    new SimpleBlockStateProvider(States.JAPANESE_MAPLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Mulberry Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MULBERRY_TREE = register("mulberry_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MULBERRY_LOG),
                    new SimpleBlockStateProvider(States.MULBERRY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    //With "hardy kiwi" these will spawn in colder biomes instead the above.
    /*public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MULBERRY_TREE_WITH_KIWI = register("mulberry_tree_with_kiwi",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MULBERRY_LOG),
                    new SimpleBlockStateProvider(States.MULBERRY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.KIWI_HARDY_VINE_PLACEMENT))
                    .setIgnoreVines().build()));*/

    //Kiwi vined subtropical forest trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OAK_TREE_WITH_KIWI = register("oak_tree_with_kiwi",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.KIWI_VINE_PLACEMENT100)).build()));

    //Starfruit Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> STARFRUIT_TREE = register("starfruit_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STARFRUIT_LOG),
                    new SimpleBlockStateProvider(States.STARFRUIT_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT))
                    .setIgnoreVines().build()));

    //Camellia Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CAMELLIA_TREE = register("camellia_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.TEA_LOG),
                    new SimpleBlockStateProvider(States.CAMELLIA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Tea Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TEA_TREE = register("tea_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.TEA_LOG),
                    new SimpleBlockStateProvider(States.TEA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(2, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Citrus Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MANDARIN_TREE = register("mandarin_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CITRUS_LOG),
                    new SimpleBlockStateProvider(States.MANDARIN_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ORANGE_TREE = register("orange_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CITRUS_LOG),
                    new SimpleBlockStateProvider(States.ORANGE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LEMON_TREE = register("lemon_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CITRUS_LOG),
                    new SimpleBlockStateProvider(States.LEMON_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TAHITI_LIME_TREE = register("tahiti_lime_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CITRUS_LOG),
                    new SimpleBlockStateProvider(States.TAHITI_LIME_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CITRON_TREE = register("citron_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CITRUS_LOG),
                    new SimpleBlockStateProvider(States.CITRON_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BUDDHA_HAND_TREE = register("buddha_hand_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CITRUS_LOG),
                    new SimpleBlockStateProvider(States.BUDDAH_HAND_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> GRAPEFRUIT_TREE = register("grapefruit_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CITRUS_LOG),
                    new SimpleBlockStateProvider(States.GRAPEFRUIT_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Southern Live Oak
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SOUTHERN_LIVE_OAK_TREE = register("southern_live_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LIVE_OAK_LOG),
                    new SimpleBlockStateProvider(States.LIVE_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setMaxWaterDepth(1).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.SPANISH_MOSS_PLACEMENT100,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025,
                            ModFeatures.Placements.RESURRECTION_FERN_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_LIVE_OAK_TREE = register("big_live_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LIVE_OAK_LOG),
                    new SimpleBlockStateProvider(States.LIVE_OAK_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new GiantLiveOakTrunkPlacer(6, 6, 2, 7, 7, 3),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.SPANISH_MOSS_PLACEMENT100,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025,
                            ModFeatures.Placements.RESURRECTION_FERN_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines().build())));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SOUTHERN_LIVE_OAK_TREE_WITHOUT_MOSS = register("southern_live_oak_tree_without_moss",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LIVE_OAK_LOG),
                    new SimpleBlockStateProvider(States.LIVE_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setMaxWaterDepth(1).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Royal Poinciana Tree (Tropical Deciduous Forest)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ROYAL_POINCIANA_TREE = register("royal_poinciana",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ROYAL_POINCIANA_LOG),
                    new SimpleBlockStateProvider(States.ROYAL_POINCIANA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ROYAL_POINCIANA_BIG_TREE = register("royal_poinciana_big_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.ROYAL_POINCIANA_LOG),
                    new SimpleBlockStateProvider(States.ROYAL_POINCIANA_LEAVES),
                    new RoyalPoincianaFoliagePlacer(FeatureSpread.create(6), FeatureSpread.create(0), 2, 5),
                    new UmbrellaTrunkPlacer(3, 4, 2, 5, 5),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Tamarind Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TAMARIND_TREE = register("tamarind_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.TAMARIND_LOG),
                    new SimpleBlockStateProvider(States.TAMARIND_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT,
                            ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Eucalyptus Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> EUCALYPTUS_TALL_TREE = register("eucalyptus_tall_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PAPERBARK_LOG),
                    new SimpleBlockStateProvider(States.EUCALYPTUS_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(5, 2, 6),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines()
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> EUCALYPTUS_FANCY_TREE = register("eucalyptus_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PAPERBARK_LOG),
                    new SimpleBlockStateProvider(States.EUCALYPTUS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).build()));

    //Woollybutt
    /*
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WOOLLYBUTT_TREE = register("woollybutt_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PAPERBARK_log),
                    new SimpleBlockStateProvider(TreeFeatures.States.WOOLLYBUTT_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT, ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WOOLLYBUTT_FANCY_TREE = register("woollybutt_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PAPERBARK_log),
                    new SimpleBlockStateProvider(TreeFeatures.States.WOOLLYBUTT_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));*/

    //Casuarina Tree - also part of tropical eucalyptus forest
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINE_LIKE_CASUARINA_TREE = register("pine_like_casuarina_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CASUARINA_LOG),
                    new SimpleBlockStateProvider(States.CASUARINA_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(3, 0), FeatureSpread.create(3, 2),
                            FeatureSpread.create(3, 0)),
                    new StraightTrunkPlacer(16, 2, 1),
                    new TwoLayerFeature(2, 0, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CASUARINA_FANCY_TREE = register("casuarina_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.CASUARINA_LOG),
                    new SimpleBlockStateProvider(States.CASUARINA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    //Pohutukawa
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> POHUTUKAWA_TREE = register("pohutukawa_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BOTTLEBRUSH_LOG),
                    new SimpleBlockStateProvider(States.POHUTUKAWA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.POHUTUKAWA_BEARD_PLACEMENT, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_POHUTUKAWA = register("ancient_pohutukawa",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BOTTLEBRUSH_LOG),
                    new SimpleBlockStateProvider(States.POHUTUKAWA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT, ModFeatures.Placements.POHUTUKAWA_BEARD_PLACEMENT,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025)).setIgnoreVines().build()));

    //Cherry Plum Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CHERRY_PLUM_TREE = register("cherry_plum_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PLUM_LOG),
                    new SimpleBlockStateProvider(States.CHERRY_PLUM_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(5, 2, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CHERRY_PLUM_FANCY_TREE = register("cherry_plum_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PLUM_LOG),
                    new SimpleBlockStateProvider(States.CHERRY_PLUM_SPRING),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(5, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).build()));


    //Southern Beech
    // Shrub composes the "Mossy Tundra" vegetation, as it shall be renamed to Green Tundra biome and have forest stones.
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> NOTHOFAGUS_ANTARCTICA_SHRUB = register("nothofagus_antarctica_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.NOTHOFAGUS_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.NOTHOFAGUS_ANTARCTICA_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> NOTHOFAGUS_ANTARCTICA_TREE = register("nothofagus_antarctica_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.NOTHOFAGUS_LOG),
                    new SimpleBlockStateProvider(States.NOTHOFAGUS_ANTARCTICA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 4),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Black Poplar Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LOMBARDY_POPLAR_TREE = register("lombardy_poplar_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(States.BLACK_POPLAR_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(1, 0), FeatureSpread.create(2, 2), FeatureSpread.create(2, 0)),
                    new StraightTrunkPlacer(12, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BLACK_POPLAR_FANCY_TREE = register("black_poplar_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.BLACK_POPLAR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_BLACK_POPLAR_TREE = register("ancient_black_poplar_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(States.BLACK_POPLAR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines().build()));

    //Araucaria Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COOK_PINE_TREE = register("cook_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ARAUCARIA_LOG),
                    new SimpleBlockStateProvider(States.COOK_PINE_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2, 0), FeatureSpread.create(2, 2),
                            FeatureSpread.create(2, 0)),
                    new StraightTrunkPlacer(19, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));


    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> NORFOLK_ISLAND_PINE_TREE = register("norfolk_island_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ARAUCARIA_LOG),
                    new SimpleBlockStateProvider(States.NORFOLK_PINE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(16, 2, 1),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)),
                            ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT)).setIgnoreVines().build()));


    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MONKEY_PUZZLE_TREE = register("monkey_puzzle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ARAUCARIA_LOG),
                    new SimpleBlockStateProvider(States.MONKEY_PUZZLE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(3, 4)),
                    new GiantTrunkPlacer(13, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> YOUNG_MONKEY_PUZZLE_TREE = register("young_monkey_puzzle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ARAUCARIA_LOG),
                    new SimpleBlockStateProvider(States.MONKEY_PUZZLE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(6, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BUNYA_PINE_TREE = register("bunya_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ARAUCARIA_LOG),
                    new SimpleBlockStateProvider(States.BUNYA_PINE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(4, 5)),
                    new GiantTrunkPlacer(5, 11, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BUNYA_PINE_TREE2 = register("bunya_pine_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ARAUCARIA_LOG),
                    new SimpleBlockStateProvider(States.BUNYA_PINE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(18, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HOOP_PINE_TREE = register("hoop_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ARAUCARIA_LOG),
                    new SimpleBlockStateProvider(States.HOOP_PINE_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(4, 0), FeatureSpread.create(4, 4), FeatureSpread.create(4, 0)),
                    new GiantTrunkPlacer(13, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));


    //Jungle Fig Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WEEPING_FIG_TREE = register("weeping_fig_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.WEEPING_FIG_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WEEPING_FIG_FANCY_TREE = register("weeping_fig_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.WEEPING_FIG_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_WEEPING_FIG_TREE = register("weeping_fig_big_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.FIG_LOG),
                    new SimpleBlockStateProvider(States.WEEPING_FIG_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(4, 7, 2),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> INDIAN_LAUREL_TREE = register("indian_laurel_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.INDIAN_LAUREL_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> INDIAN_LAUREL_FANCY_TREE = register("indian_laurel_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.INDIAN_LAUREL_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_INDIAN_LAUREL_TREE = register("indian_laurel_big_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.FIG_LOG),
                    new SimpleBlockStateProvider(States.INDIAN_LAUREL_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(4, 7, 2),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT,
                            ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RUBBER_TREE = register("rubber_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.FIG_LOG),
                    new SimpleBlockStateProvider(States.RUBBER_TREE_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(4, 7, 2),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT, ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Holly Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HOLLY_TREE1 = register("holly_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ILEX_LOG),
                    new SimpleBlockStateProvider(States.HOLLY_LEAVES),
                    new ConicalFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 1.15F),
                    new StraightTrunkPlacer(6, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HOLLY_TREE2 = register("holly_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ILEX_LOG),
                    new SimpleBlockStateProvider(States.HOLLY_LEAVES),
                    new ConicalFoliagePlacer(FeatureSpread.create(4), FeatureSpread.create(0), 1.25F),
                    new StraightTrunkPlacer(11, 5, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Red Oak Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_OAK_TREE = register("red_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_OAK_FANCY_TREE = register("red_oak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_OAK_TREE_WITH_IVY = register("ivy_red_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_OAK_FANCY_TREE_WITH_IVY = register("ivy_red_oak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setIgnoreVines().setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_002_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Only in zone 8 - temperate swamp
    /*public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PIN_RED_OAK_TREE = register("pin_red_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_OAK_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2, 1),
                            FeatureSpread.create(0, 2), FeatureSpread.create(1, 1)),
                    new StraightTrunkPlacer(5, 2, 1),
                    new TwoLayerFeature(2, 0, 2)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT))
                    .setIgnoreVines().build()));*/

    //Yew Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> YOUNG_YEW_TREE = register("young_yew_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.YEW_LOG),
                    new SimpleBlockStateProvider(States.YEW_LEAVES),
                    new YewFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(8, 3, 2),
                    new TwoLayerFeature(2, 0, 2)).setIgnoreVines()
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build())));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_YEW_TREE = register("ancient_yew_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.YEW_LOG),
                    new SimpleBlockStateProvider(States.YEW_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new UmbrellaTrunkPlacer(4, 4, 2, 5, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_YEW_TREE_WITH_IVY = register("ancient_yew_tree_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.YEW_LOG),
                    new SimpleBlockStateProvider(States.YEW_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new UmbrellaTrunkPlacer(4, 4, 2, 5, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE,
                            new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    //Dragon Blood Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DRAGON_BLOOD_TREE = register("dragon_blood_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.DRAGON_BLOOD_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.DRAGON_BLOOD_LEAVES),
                    new JungleFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 2),
                    new GiantTrunkPlacer(9, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Western Hemlock Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WESTERN_HEMLOCK_TREE = register("western_hemlock_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HEMLOCK_LOG),
                    new SimpleBlockStateProvider(States.WESTERN_HEMLOCK_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(17, 2, 10),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> GIANT_WESTERN_HEMLOCK_TREE = register("mega_western_hemlock",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HEMLOCK_LOG),
                    new SimpleBlockStateProvider(States.WESTERN_HEMLOCK_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(15, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    ///Beech Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BEECH_BIG_TREE = register("big_beech_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BEECH_LOG),
                    new SimpleBlockStateProvider(States.BEECH_LEAVES),
                    new YewFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(8, 3, 2),
                    new TwoLayerFeature(2, 0, 2))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build())));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WEEPING_BEECH_TREE = register("weeping_beech_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.WILLOW_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.WEEPING_WILLOW_LEAVES),
                    new WeepingFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    //Cooper variant
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COOPER_BEECH_BIG_TREE = register("big_cooper_beech_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BEECH_LOG),
                    new SimpleBlockStateProvider(States.COOPER_BEECH_LEAVES),
                    new YewFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(8, 3, 2),
                    new TwoLayerFeature(2, 0, 2))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build())));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WEEPING_COOPER_BEECH_TREE = register("weeping_cooper_beech_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.BEECH_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.COOPER_BEECH_LEAVES),
                    new WeepingFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
   /* Unused model
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OLD_BEECH_MODEL = register("old_beech_model",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BEECH_LOG),
                    new SimpleBlockStateProvider(States.COOPER_BEECH_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 4),
                    new MegaJungleTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));*/

    //mediterranean dry scrub
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SYCAMORE_FIG_TREE = register("sycamore_fig_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.FIG_LOG),
                    new SimpleBlockStateProvider(States.SYCAMORE_FIG_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(4, 4, 2),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SYCAMORE_FIG_FANCY_TREE = register("sycamore_fig_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.SYCAMORE_FIG_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build())); //Rare on generating
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_SYCAMORE_FIG = register("ancient_sycamore_fig",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIG_LOG),
                    new SimpleBlockStateProvider(States.SYCAMORE_FIG_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> UMBRELLA_ANCIENT_SYCAMORE_FIG = register("umbrella_ancient_sycamore_fig",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.FIG_LOG),
                    new SimpleBlockStateProvider(States.SYCAMORE_FIG_LEAVES),
                    new RoyalPoincianaFoliagePlacer(FeatureSpread.create(6), FeatureSpread.create(0), 4, 5),
                    new UmbrellaTrunkPlacer(3, 4, 2, 5, 6),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));


    //Plane tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLANE_TREE = register("plane_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PLANE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PLANE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLANE_FANCY_TREE = register("plane_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PLANE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PLANE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLANE_FANCY_TREE_WITH_IVY = register("ivy_plane_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PLANE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PLANE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_005_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLANE_TREE_WITH_IVY = register("plane_tree_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PLANE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PLANE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Japanese Pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> JAPANESE_PINE_TREE = register("japanese_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JAPANESE_PINE_LOG),
                    new SimpleBlockStateProvider(States.JAPANESE_PINE_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new JapaneseBlackPineTrunkPlacer(5, 3, 2),
                    new TwoLayerFeature(1,0,2)).setIgnoreVines().build())));

    //Chinese red pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MASSON_PINE_TREE = register("masson_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CHINESE_RED_PINE_LOG),
                    new SimpleBlockStateProvider(States.MASSON_PINE_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));

    //Socotra Cucumber Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SOCOTRA_CUCUMBER_TREE = register("socotra_cucumber_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SOCOTRA_CUCUMBER_LOG),
                    new SimpleBlockStateProvider(States.SOCOTRA_CUCUMBER_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 4),
                    new MegaJungleTrunkPlacer(3, 13, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(CucumberTreeVinesDecorator.INSTANCE)).build()));

    //Sabal Palm
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SABAL_PALM_TREE = register("sabal_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SABAL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SABAL_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(8, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SABAL_PALM_FANCY_TREE = register("sabal_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SABAL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SABAL_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(8, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));

    //Date Palm
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DATE_PALM_TREE = register("date_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.DATE_LOG),
                    new SimpleBlockStateProvider(States.DATE_LEAVES),
                    new CoconutFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new StraightTrunkPlacer(10, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CANARY_DATE_PALM_TREE = register("canary_date_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.DATE_LOG),
                    new SimpleBlockStateProvider(States.CANARY_DATE_LEAVES),
                    new CanaryDateFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(13, 4, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));

    //Coconut Palm
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COCONUT_PALM_TREE = register("coconut_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COCONUT_LOG),
                    new SimpleBlockStateProvider(States.COCONUT_LEAVES),
                    new CoconutFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new StraightTrunkPlacer(10, 20, 4),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SMALL_COCONUT_PALM_TREE = register("small_coconut_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COCONUT_LOG),
                    new SimpleBlockStateProvider(States.COCONUT_LEAVES),
                    new CoconutFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new StraightTrunkPlacer(10, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).build()));

    //Sweet Chestnut
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SWEET_CHESTNUT_TREE = register("sweet_chestnut_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.SWEET_CHESTNUT_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SWEET_CHESTNUT_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines()
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    //The big chestnut variant spawns only in Temperate Rainforest, Roofed Forests, Subtropical Jungle and Laurel Montane Grove.
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_SWEET_CHESTNUT_TREE = register("sweet_chestnut_big_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.SWEET_CHESTNUT_LOG),
                    new SimpleBlockStateProvider(States.SWEET_CHESTNUT_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(6, 2, 1),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Carob Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CAROB_TREE = register("carob_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CAROB_LOG),
                    new SimpleBlockStateProvider(States.CAROB_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Pistachio Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PISTACHIO_TREE = register("pistachio_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PISTACHIO_LOG),
                    new SimpleBlockStateProvider(States.PISTACHIO_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TEREBINTH_TREE = register("terebinth_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PISTACHIO_LOG),
                    new SimpleBlockStateProvider(States.TEREBINTH_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));//Desert biome

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MASTIC_SHRUB = register("mastic_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PISTACHIO_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.MASTIC_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));

    //Oak with Ivy
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OAK_TREE_WITH_IVY = register("oak_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> FANCY_OAK_TREE_WITH_IVY = register("fancy_oak_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DARK_OAK_WITH_IVY = register("dark_oak_with_ivy",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.DARK_OAK_LOG),
                    new SimpleBlockStateProvider(States.DARK_OAK_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(6, 2, 1),
                    new ThreeLayerFeature(1, 1, 0, 1, 2,
                            OptionalInt.empty()))).setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE))
                    .setMaxWaterDepth(Integer.MAX_VALUE).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setIgnoreVines().build()));

    //Pecan
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PECAN_TREE = register("pecan_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PECAN_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PECAN_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PECAN_FANCY_TREE = register("pecan_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PECAN_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PECAN_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Mango
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MANGO_FANCY_TREE = register("mango_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.MANGO_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.MANGO_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MANGO_TREE = register("mango_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MANGO_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.MANGO_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LARGE_MANGO_TREE = register("large_mango_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MANGO_LOG),
                    new SimpleBlockStateProvider(States.MANGO_LEAVES),
                    new MegaBlobFoliagePlacer(FeatureSpread.create(4), FeatureSpread.create(0), 6),
                    new UmbrellaTrunkPlacer(4, 4, 2, 5, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Walnut
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WALNUT_FANCY_TREE = register("walnut_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.WALNUT_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.WALNUT_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WALNUT_TREE = register("walnut_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.WALNUT_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.WALNUT_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Juniper
    /*
    //Badlands' Utah juniper
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> UTAH_JUNIPER_TREE = register("juniper_tree", Feature.TREE.withConfiguration((
            new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JUNIPER_LOG),
                    new SimpleBlockStateProvider(States.UTAH_JUNIPER_LEAVES),
                    new YewFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(8, 3, 2),
                    new TwoLayerFeature(2, 0, 2))
            .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));*/
    //Taiga and birch forest's common juniper
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COMMON_JUNIPER_TREE = register("common_juniper_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JUNIPER_LOG),
                    new SimpleBlockStateProvider(States.COMMON_JUNIPER_LEAVES),
                    new YewFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(2, 0, 2)).setIgnoreVines()
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build())));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COMMON_JUNIPER_SHRUB = register("common_juniper_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JUNIPER_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.COMMON_JUNIPER_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));

    //Pinyon
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINYON_TREE  = register("pinyon_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PINYON_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PINYON_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(7, 9, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    //Red Maple Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_MAPLE_TREE = register("tall_red_maple_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JAPANESE_MAPLE_LOG),
                    new SimpleBlockStateProvider(States.RED_MAPLE_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(8, 3, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_MAPLE_FANCY_TREE = register("red_maple_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.JAPANESE_MAPLE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_MAPLE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_MAPLE_FANCY_TREE_WITH_IVY = register("ivy_red_maple_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.JAPANESE_MAPLE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RED_MAPLE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                    Features.Placements.BEES_005_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TALL_RED_MAPLE_TREE_WITH_IVY = register("ivy_tall_red_maple_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JAPANESE_MAPLE_LOG),
                    new SimpleBlockStateProvider(States.RED_MAPLE_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(8, 3, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(IvyTrunkDecorator.INSTANCE, IvyLeavesDecorator.INSTANCE,
                            Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Douglas Fir
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> GIANT_DOUGLAS_FIR_TREE = register("giant_douglas_fir",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.DOUGLAS_FIR_LOG),
                    new SimpleBlockStateProvider(States.DOUGLAS_FIR_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(13, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DOUGLAS_FIR_TREE = register("douglas_fir",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.DOUGLAS_FIR_LOG),
                    new SimpleBlockStateProvider(States.DOUGLAS_FIR_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2, 1), FeatureSpread.create(0, 2),
                            FeatureSpread.create(1, 1)),
                    new StraightTrunkPlacer(5, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));

    //Blue Spruce
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BLUE_SPRUCE = register("blue_spruce",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SPRUCE_LOG),
                    new SimpleBlockStateProvider(States.BLUE_SPRUCE_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2, 1), FeatureSpread.create(0, 2),
                            FeatureSpread.create(1, 1)),
                    new StraightTrunkPlacer(5, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));

    //Ponderosa Pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PONDEROSA_PINE_TREE = register("ponderosa_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PONDEROSA_PINE_LOG),
                    new SimpleBlockStateProvider(States.PONDEROSA_PINE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(17, 2, 10),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PONDEROSA_PINE_TREE_TALL = register("ponderosa_pine_tall_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PONDEROSA_PINE_LOG),
                    new SimpleBlockStateProvider(States.PONDEROSA_PINE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(14, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    //Canary Pine
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CANARY_PINE_TREE = register("canary_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CANARY_PINE_LOG),
                    new SimpleBlockStateProvider(States.CANARY_PINE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(10, 2, 10),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CANARY_PINE_TREE_TALL = register("canary_pine_tall_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CANARY_PINE_LOG),
                    new SimpleBlockStateProvider(States.CANARY_PINE_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(14, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    //Rowan Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ROWAN_TREE = register("rowan_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.ROWAN_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));


    //Almond Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ALMOND_TREE = register("almond_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PLUM_LOG),
                    new SimpleBlockStateProvider(States.ALMOND_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(2), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Hazelnut Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HAZELNUT_TREE = register("hazelnut_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HAZELNUT_LOG),
                    new SimpleBlockStateProvider(States.HAZELNUT_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Sausage Tree (savanna)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SAUSAGE_TREE1 = register("sausage_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SAUSAGE_TREE_LOG),
                    new SimpleBlockStateProvider(States.SAUSAGE_TREE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SAUSAGE_TREE2 = register("sausage_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SAUSAGE_TREE_LOG),
                    new SimpleBlockStateProvider(States.SAUSAGE_TREE_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setIgnoreVines().build()));

    //Guava
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> GUAVA_TREE = register("guava_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MYRTACEAE_LOG),
                    new SimpleBlockStateProvider(States.GUAVA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                    ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PURPLE_GUAVA_TREE = register("purple_guava_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MYRTACEAE_LOG),
                    new SimpleBlockStateProvider(States.PURPLE_GUAVA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT,
                    ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setIgnoreVines().build()));

    //Sugar Apple
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SUGAR_APPLE_TREE = register("sugar_apple_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ANNONA_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SUGAR_APPLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(2, 4, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Hawthorn
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> HAWTHORN_TREE = register("hawthorn_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.HAWTHORN_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(0, 0, 0,
                            OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));


    //Breadfruit (jungle)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BREADFRUIT_TREE = register("breadfruit_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JUNGLE_LOG),
                    new SimpleBlockStateProvider(States.BREADFRUIT_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(12, 6, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT,
                            ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT)).setIgnoreVines().build()));

    //Durian (jungle)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> DURIAN_TREE = register("durian_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.JUNGLE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.DURIAN_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(10, 11, 3), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines()
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Marula (savanna)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MARULA_TREE = register("marula_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.MARULA_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.MARULA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(4, 17, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Bismarck Palm (savanna)
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TALL_SILVER_BISMARCK_PALM = register("silver_bismarck_palm_tall",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SILVER_BISMARCK_PALM_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SILVER_BISMARCK_PALM_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(10, 2, 4),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SILVER_BISMARCK_PALM = register("silver_bismarck_palm",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SILVER_BISMARCK_PALM_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SILVER_BISMARCK_PALM_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(5, 2, 4),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).build()));

    //Oil Palm
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> OIL_PALM_TREE = register("oil_palm_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.OIL_PALM_LOG),
                    new SimpleBlockStateProvider(States.OIL_PALM_LEAVES),
                    new CoconutFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new StraightTrunkPlacer(10, 4, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).build()));

    //Jackalberry Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> JACKALBERRY_FANCY_TREE = register("jackalberry_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.AFRICAN_EBONY_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.JACKALBERRY_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> JACKALBERRY_TREE = register("jackalberry_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.AFRICAN_EBONY_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.JACKALBERRY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Mountain Biome
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MUGO_PINE_SHRUB = register("mugo_pine_shrub",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MUGO_PINE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.MUGO_PINE_LEAVES),
                    new BushFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(1), 2),
                    new StraightTrunkPlacer(1, 0, 0),
                    new TwoLayerFeature(0, 0, 0))).setIgnoreVines()
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MUGO_PINE_TREE = register("mugo_pine_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MUGO_PINE_LOG),
                    new SimpleBlockStateProvider(States.MUGO_PINE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MOUNTAIN_HEMLOCK_TREE = register("mountain_hemlock_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HEMLOCK_LOG),
                    new SimpleBlockStateProvider(States.MOUNTAIN_HEMLOCK_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(17, 2, 10),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MOUNTAIN_HEMLOCK_TREE_TALL = register("mountain_hemlock_tall_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HEMLOCK_LOG),
                    new SimpleBlockStateProvider(States.MOUNTAIN_HEMLOCK_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(14, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SUBALPINE_FIR = register("subalpine_fir",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIR_LOG),
                    new SimpleBlockStateProvider(States.SUBALPINE_FIR_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(17, 2)),
                    new StraightTrunkPlacer(17, 2, 10),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WHITE_FIR = register("white_fir_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.FIR_LOG),
                    new SimpleBlockStateProvider(States.WHITE_FIR_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(17, 2)),
                    new StraightTrunkPlacer(17, 2, 10),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).setIgnoreVines().build()));

    //Southern yellow pines
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SLASH_PINE = register("slash_pine",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.YELLOW_PINE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SLASH_PINE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TALL_LOBLOLLY_PINE = register("tall_loblolly_pine",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.YELLOW_PINE_LOG),
                    new SimpleBlockStateProvider(States.LOBLOLLY_PINE_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(14, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LOBLOLLY_PINE = register("loblolly_pine",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.YELLOW_PINE_LOG),
                    new SimpleBlockStateProvider(States.LOBLOLLY_PINE_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(8, 3, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));


    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PEPPERCORN_JUNGLE_TREE = register("peppercorn_jungle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JUNGLE_LOG),
                    new SimpleBlockStateProvider(States.JUNGLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 8, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT100))
                    .setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> GLORIOSA_JUNGLE_TREE = register("gloriosa_jungle_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.JUNGLE_LOG),
                    new SimpleBlockStateProvider(States.JUNGLE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 8, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT100))
                    .setIgnoreVines().build()));

    //Persimmon
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PERSIMMON_FANCY_TREE = register("persimmon_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PERSIMMON_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PERSIMMON_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PERSIMMON_TREE = register("persimmon_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PERSIMMON_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PERSIMMON_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Bald Cypress
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BALD_CYPRESS = register("bald_cypress",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BALD_CYPRESS_LOG),
                    new SimpleBlockStateProvider(States.BALD_CYPRESS_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2, 1), FeatureSpread.create(0, 2),
                            FeatureSpread.create(1, 1)),
                    new StraightTrunkPlacer(7, 2, 1),
                    new TwoLayerFeature(2, 0, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)),
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT))
                    .setMaxWaterDepth(2).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_BALD_CYPRESS = register("mega_bald_cypress",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BALD_CYPRESS_LOG),
                    new SimpleBlockStateProvider(States.BALD_CYPRESS_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(16, 5, 4),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)),
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT075, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT))
                    .setMaxWaterDepth(2).setIgnoreVines().build()));

    //Fremont Poplar
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> FREMONT_POPLAR_TREE = register("fremont_poplar_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.FREMONT_POPLAR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_FREMONT_POPLAR_TREE = register("ancient_fremont_poplar_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COTTONWOOD_LOG),
                    new SimpleBlockStateProvider(States.FREMONT_POPLAR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines().build()));

    //Aspen
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ASPEN_TREE = register("aspen_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ASPEN_LOG),
                    new SimpleBlockStateProvider(States.ASPEN_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(10, 3, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TAIGA_ASPEN_TREE = register("taiga_aspen_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ASPEN_LOG),
                    new SimpleBlockStateProvider(States.ASPEN_TAIGA_SPRING_BRANCHES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(10, 3, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));

    //Larch
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LARCH_TREE = register("larch_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LARCH_LOG),
                    new SimpleBlockStateProvider(States.LARCH_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2, 1), FeatureSpread.create(0, 2),
                            FeatureSpread.create(1, 1)),
                    new StraightTrunkPlacer(5, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TALL_LARCH_TREE = register("tall_larch",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LARCH_LOG),
                    new SimpleBlockStateProvider(States.LARCH_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(13, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TAIGA_LARCH_TREE = register("taiga_larch_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LARCH_LOG),
                    new SimpleBlockStateProvider(States.LARCH_TAIGA_SPRING_BRANCHES),
                    new SpruceFoliagePlacer(FeatureSpread.create(2, 1), FeatureSpread.create(0, 2),
                            FeatureSpread.create(1, 1)),
                    new StraightTrunkPlacer(5, 2, 1),
                    new TwoLayerFeature(2, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TAIGA_TALL_LARCH_TREE = register("taiga_tall_larch",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LARCH_LOG),
                    new SimpleBlockStateProvider(States.LARCH_TAIGA_SPRING_BRANCHES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new StraightTrunkPlacer(13, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    //Banana Plant
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BANANA_TREE = register("banana_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BANANA_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.BANANA_LEAVES),
                    new BananaFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new StraightTrunkPlacer(7, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).build()));

    //Peach Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PEACH_TREE = register("peach_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PLUM_LOG),
                    new SimpleBlockStateProvider(States.PEACH_SPRING),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(3, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));

    //Acerola
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ACEROLA_TREE = register("acerola_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ACEROLA_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.ACEROLA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Orchid tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ORCHID_TREE1 = register("orchid_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ORCHID_TREE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.ORCHID_TREE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ORCHID_TREE2 = register("orchid_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.ORCHID_TREE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.ORCHID_TREE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Yellow Oleander
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> YELLOW_OLEANDER_TREE = register("yellow_oleander_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.YELLOW_OLEANDER_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ORANGE_OLEANDER_TREE = register("orange_oleander_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.ORANGE_OLEANDER_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));

    //Pink Ivory
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINK_IVORY_TREE = register("pink_ivory_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PINK_IVORY_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PINK_IVORY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT, ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PINK_IVORY_FANCY_TREE = register("pink_ivory_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.PINK_IVORY_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.PINK_IVORY_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT, ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines().build()));

    //Plumeria Trees
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLUMERIA_RED_TREE = register("plumeria_red_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.RED_PLUMERIA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(3, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLUMERIA_WHITE_TREE = register("plumeria_white_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.WHITE_PLUMERIA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(3, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLUMERIA_PINK_TREE = register("plumeria_pink_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.PINK_PLUMERIA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(3, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLUMERIA_YELLOW_TREE = register("plumeria_yellow_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.YELLOW_PLUMERIA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(3, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PLUMERIA_ORANGE_TREE = register("plumeria_orange_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MILKWOOD_LOG),
                    new SimpleBlockStateProvider(States.ORANGE_PLUMERIA_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(3, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TEAK_TALL_TREE = register("teak_tall_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.TEAK_LOG),
                    new SimpleBlockStateProvider(States.TEAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(5, 2, 6),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines()
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT, ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT,
                            ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TEAK_FANCY_TREE = register("teak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.TEAK_LOG),
                    new SimpleBlockStateProvider(States.TEAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.PEPPERCORN_VINE_PLACEMENT, ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_TEAK_TREE = register("mega_teak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.TEAK_LOG),
                    new SimpleBlockStateProvider(States.TEAK_LEAVES),
                    new JungleFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 2),
                    new MegaJungleTrunkPlacer(10, 2, 19),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).build()));


    //Pewen coniferous grove
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> PATAGONIAN_CYPRESS1 = register("patagonian_cypress1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PATAGONIAN_CYPRESS_LOG),
                    new SimpleBlockStateProvider(States.PATAGONIAN_CYPRESS_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(18, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)))).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COLIHUE_BAMBOO = register("colihue_bamboo",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.COLIHUE_BAMBOO_LOG),
                    new SimpleBlockStateProvider(States.COLIHUE_BAMBOO_LEAVES),
                    new DarkOakFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new DarkOakTrunkPlacer(3, 1, 1),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setMaxWaterDepth(Integer.MAX_VALUE).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL))))
                    .setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COIHUE_TREE = register("coihue_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.NOTHOFAGUS_LOG),
                    new SimpleBlockStateProvider(States.COIHUE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(4, 17, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COIHUE_TREE_WITH_BELLFLOWER = register("coihue_tree_with_bellflower",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.NOTHOFAGUS_LOG),
                    new SimpleBlockStateProvider(States.COIHUE_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(4, 17, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(ModFeatures.Placements.RED_BELLFLOWER_PLACEMENT,
                    ModFeatures.Placements.MAGENTA_BELLFLOWER_PLACEMENT, ModFeatures.Placements.PINK_BELLFLOWER_PLACEMENT,
                    ModFeatures.Placements.WHITE_BELLFLOWER_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));


    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RED_AUTUMN_LENGA_TREE = register("red_autumn_lenga_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.NOTHOFAGUS_LOG),
                    new SimpleBlockStateProvider(States.RED_AUTUMN_LENGA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> YELLOW_AUTUMN_LENGA_TREE = register("yellow_autumn_lenga_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.NOTHOFAGUS_LOG),
                    new SimpleBlockStateProvider(States.YELLOW_AUTUMN_LENGA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ORANGE_AUTUMN_LENGA_TREE = register("orange_autumn_lenga_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.NOTHOFAGUS_LOG),
                    new SimpleBlockStateProvider(States.ORANGE_AUTUMN_LENGA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Laurel forest
    //Fancy and big camphor trees spawn in the forest and jungle. Ancient camphor spawns only in the highland.
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CAMPHOR_TREE = register("camphor_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CAMPHOR_LOG),
                    new SimpleBlockStateProvider(States.CAMPHOR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BIG_CAMPHOR_TREE = register("big_camphor_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.CAMPHOR_LOG),
                    new SimpleBlockStateProvider(States.CAMPHOR_LEAVES),
                    new VirginianaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new UmbrellaTrunkPlacer(6, 4, 2, 5, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_CAMPHOR_TREE = register("ancient_camphor_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CAMPHOR_LOG),
                    new SimpleBlockStateProvider(States.CAMPHOR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025))
                    .setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CINNAMON_TREE = register("cinnamon_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CINNAMON_LOG),
                    new SimpleBlockStateProvider(States.CINNAMON_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(5, 2, 6),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CINNAMON_FANCY_TREE = register("cinnamon_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CINNAMON_LOG),
                    new SimpleBlockStateProvider(States.CINNAMON_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LYCHEE_TREE = register("lychee_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LYCHEE_LOG),
                    new SimpleBlockStateProvider(States.LYCHEE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT, ModFeatures.Placements.GOLDEN_KIWI_VINE_PLACEMENT))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LYCHEE_TREE2 = register("lychee_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LYCHEE_LOG),
                    new SimpleBlockStateProvider(States.LYCHEE_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT, ModFeatures.Placements.GOLDEN_KIWI_VINE_PLACEMENT))
                    .setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WAX_LEAF_PRIVET_TREE = register("wax_leaf_privet_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.PRIVET_LOG),
                    new SimpleBlockStateProvider(States.WAX_LEAF_PRIVET_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Subtropical oak forest
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CASTANOPSIS_TREE = register("castanopsis_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CASTANOPSIS_LOG),
                    new SimpleBlockStateProvider(States.CASTANOPSIS_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT, ModFeatures.Placements.KIWI_VINE_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CASTANOPSIS_FANCY_TREE = register("castanopsis_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CASTANOPSIS_LOG),
                    new SimpleBlockStateProvider(States.CASTANOPSIS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_CASTANOPSIS_TREE = register("mega_castanopsis_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CASTANOPSIS_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.CASTANOPSIS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new MegaJungleTrunkPlacer(8, 16, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT075, ModFeatures.Placements.SPANISH_MOSS_PLACEMENT,
                            Features.Placements.BEES_0002_PLACEMENT)).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> STONE_OAK_TREE = register("stone_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.STONE_OAK_LOG),
                    new SimpleBlockStateProvider(States.STONE_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT, ModFeatures.Placements.KIWI_VINE_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LAUREL_OAK_TREE = register("laurel_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_OAK_LOG),
                    new SimpleBlockStateProvider(States.LAUREL_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(6, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT, ModFeatures.Placements.KIWI_VINE_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setMaxWaterDepth(1).setIgnoreVines().build()));

    //Jungle only
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RAINBOW_EUCALYPTUS_TREE = register("rainbow_eucalyptus",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.RAINBOW_EUCALYPTUS_LOG),
                    new SimpleBlockStateProvider(States.RAINBOW_EUCALYPTUS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(4, 17, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setDecorators(ImmutableList.of(ModFeatures.Placements.GLORIOSA_VINE_PLACEMENT,
                            Features.Placements.BEES_002_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MEGA_RAINBOW_EUCALYPTUS_TREE = register("mega_rainbow_eucalyptus",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.RAINBOW_EUCALYPTUS_LOG),
                            new SimpleBlockStateProvider(TreeFeatures.States.RAINBOW_EUCALYPTUS_LEAVES),
                            new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                            new MegaJungleTrunkPlacer(8, 16, 8),
                            new TwoLayerFeature(2, 0, 1)))
                            .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).build()));

    //Australian Pine Tropical Rainforest
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> AGATHIS_TREE1 = register("agathis_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.AGATHIS_LOG),
                    new SimpleBlockStateProvider(States.AGATHIS_LEAVES),
                    new MegaPineFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0), FeatureSpread.create(13, 4)),
                    new GiantTrunkPlacer(18, 2, 14),
                    new TwoLayerFeature(1, 1, 2)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)),
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> AGATHIS_TREE2 = register("agathis_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.AGATHIS_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.AGATHIS_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new BigFancyTrunkPlacer(12, 6, 8),
                    new TwoLayerFeature(2, 0, 1)))
                    .setDecorators(ImmutableList.of(new AlterGroundTreeDecorator(new SimpleBlockStateProvider(States.PODZOL)),
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT)).build()));

    //California coastal woodland
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MONTEREY_CYPRESS_TREE = register("monterey_cypress_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.HOLM_OAK_LOG),
                    new SimpleBlockStateProvider(States.HOLM_OAK_LEAVES),
                    new AcaciaFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0)),
                    new ForkyTrunkPlacer(5, 2, 2),
                    new TwoLayerFeature(1, 0, 2))).setIgnoreVines().build()));

    //Eucalyptus Forest
    //Blackwood Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BLACKWOOD_ACACIA_TREE = register("blackwood_acacia_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BLACKWOOD_ACACIA_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.BLACKWOOD_ACACIA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BLACKWOOD_ACACIA_FANCY_TREE = register("blackwood_acacia_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.BLACKWOOD_ACACIA_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.BLACKWOOD_ACACIA_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT)).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CALLISTEMON_TREE1 = register("callistemon_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BOTTLEBRUSH_LOG),
                    new SimpleBlockStateProvider(States.CALLISTEMON_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CALLISTEMON_TREE2 = register("callistemon_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BOTTLEBRUSH_LOG),
                    new SimpleBlockStateProvider(States.CALLISTEMON_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new ForkyTrunkPlacer(6, 3, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setIgnoreVines().build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LILLY_PILLY_TREE = register("lilly_pilly_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MYRTACEAE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.LILLY_PILLY_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> TALL_LILLY_PILLY_TREE = register("tall_lilly_pilly_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MYRTACEAE_LOG),
                    new SimpleBlockStateProvider(States.LILLY_PILLY_LEAVES),
                    new YewFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(8, 3, 2),
                    new TwoLayerFeature(2, 0, 2)).setIgnoreVines().build())));

    /*
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MAGENTA_CHERRY_TREE = register("magenta_cherry_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MYRTACEAE_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.MAGENTA_CHERR_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setIgnoreVines().build()));
     public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> MAGENTA_CHERRY_FANCY_TREE = register("magenta_cherry_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.MYRTACEAE_LOG),
                    new SimpleBlockStateProvider(States.MAGENTA_CHERR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(4, 17, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
                    */


    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RUSTY_GUM_TREE = register("rusty_gum_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.RUSTY_GUM_LOG),
                    new SimpleBlockStateProvider(States.RUSTY_GUM_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(4, 17, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Laurel Forest
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CHAMPAK_TREE = register("champak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.CHAMPAK_LOG),
                    new SimpleBlockStateProvider(States.CHAMPAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setIgnoreVines().build()));

    //Ring cupped oak
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RING_CUPPED_OAK_TREE = register("ring_cupped_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.RING_CUPPED_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RING_CUPPED_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025,
                            ModFeatures.Placements.KIWI_VINE_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> RING_CUPPED_OAK_FANCY_TREE = register("ring_cupped_oak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.RING_CUPPED_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.RING_CUPPED_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT,
                            ModFeatures.Placements.SPANISH_MOSS_PLACEMENT075, ModFeatures.Placements.CREEPING_FIG_VINE_TRUNK_PLACEMENT025,
                            ModFeatures.Placements.KIWI_VINE_PLACEMENT)).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> SAND_LAUREL_OAK_TREE = register("sand_laurel_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.SAND_LAUREL_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.SAND_LAUREL_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0),
                    new TwoLayerFeature(0, 0, 0, OptionalInt.of(4))))
                    .setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    ///Csb biome
    //Cork Oak Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COAST_LIVE_OAK_TREE = register("coast_live_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.COAST_LIVE_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.COAST_LIVE_OAK_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> COAST_LIVE_OAK_FANCY_TREE = register("coast_live_oak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.COAST_LIVE_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.COAST_LIVE_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));

    //Apple Tree
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> APPLE_TREE1 = register("apple_tree1",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.APPLE_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> APPLE_TREE2 = register("apple_tree2",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.SORBUS_LOG),
                    new SimpleBlockStateProvider(States.APPLE_SPRING),
                    new BlobFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT)).setIgnoreVines().build()));

    //Wax Palm
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> WAX_PALM_TREE = register("wax_palm",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.WAX_PALM_LOG),
                    new SimpleBlockStateProvider(States.WAX_PALM_LEAVES),
                    new CoconutFoliagePlacer(FeatureSpread.create(1), FeatureSpread.create(0)),
                    new StraightTrunkPlacer(20, 20, 8),
                    new TwoLayerFeature(1, 0, 1))).build()));

    //California Laurel
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CALIFORNIA_LAUREL_TREE = register("california_laurel_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.CALIFORNIA_LAUREL_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1))).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> CALIFORNIA_LAUREL_FANCY_TREE = register("california_laurel_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LAUREL_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.CALIFORNIA_LAUREL_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(3, 11, 0), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_CALIFORNIA_LAUREL_TREE = register("ancient_california_laurel_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LAUREL_LOG),
                    new SimpleBlockStateProvider(States.CALIFORNIA_LAUREL_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                    new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty())))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).setDecorators(ImmutableList.of(Features.Placements.BEES_005_PLACEMENT))
                    .setIgnoreVines().build()));

    //Bambooleaf Oak
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BAMBOOLEAF_OAK_TREE = register("bambooleaf_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BLACKWOOD_ACACIA_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.BLACKWOOD_ACACIA_LEAVES),
                    new BlobFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(0), 3),
                    new StraightTrunkPlacer(4, 2, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT)).setIgnoreVines().build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BAMBOOLEAF_OAK_FANCY_TREE = register("bambooleaf_oak_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.BAMBOOLEAF_OAK_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.BAMBOOLEAF_OAK_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(10, 11, 3), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> BAMBOOLEAF_OAK_BIG_TREE = register("big_bambooleaf_oak_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.BEECH_LOG),
                    new SimpleBlockStateProvider(States.BAMBOOLEAF_OAK_LEAVES),
                    new YewFoliagePlacer(FeatureSpread.create(0), FeatureSpread.create(0)),
                    new GiantTrunkPlacer(8, 3, 2),
                    new TwoLayerFeature(2, 0, 2))
                    .setHeightmap(Heightmap.Type.MOTION_BLOCKING).build())));


    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LIQUIDAMBAR_TREE = register("liquidambar_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(States.LIQUIDAMBAR_LOG),
                    new SimpleBlockStateProvider(States.LIQUIDAMBAR_LEAVES),
                    new SpruceFoliagePlacer(FeatureSpread.create(3), FeatureSpread.create(4), FeatureSpread.create(6)),
                    new StraightTrunkPlacer(7, 4, 0),
                    new TwoLayerFeature(1, 0, 1)))
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_0002_PLACEMENT)).build()));
    public static final ConfiguredFeature<BaseTreeFeatureConfig, ?> LIQUIDAMBAR_FANCY_TREE = register("liquidambar_fancy_tree",
            Feature.TREE.withConfiguration((new BaseTreeFeatureConfig.Builder(new SimpleBlockStateProvider(TreeFeatures.States.LIQUIDAMBAR_LOG),
                    new SimpleBlockStateProvider(TreeFeatures.States.LIQUIDAMBAR_LEAVES),
                    new FancyFoliagePlacer(FeatureSpread.create(2), FeatureSpread.create(4), 4),
                    new FancyTrunkPlacer(10, 11, 3), new TwoLayerFeature(0, 0, 0,
                    OptionalInt.of(4)))).setIgnoreVines().setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                    .setDecorators(ImmutableList.of(Features.Placements.BEES_002_PLACEMENT)).build()));

    public static ConfiguredFeature<BaseTreeFeatureConfig, ?> CONIC_GINKGO_TREE;
    public static ConfiguredFeature<BaseTreeFeatureConfig, ?> GINKGO_FANCY_TREE;
    public static ConfiguredFeature<BaseTreeFeatureConfig, ?> LARGE_CONIC_GINKGO_TREE;
    public static ConfiguredFeature<BaseTreeFeatureConfig, ?> ANCIENT_GINKGO_TREE;

    public static void registerDioeciousTreeFeatures() {

        CONIC_GINKGO_TREE = register("conic_ginkgo_tree",
                ModFeature.DIOECIOUS_TREE_INSTANCE.withConfiguration(
                        new BaseTreeFeatureConfig.Builder(
                                new SimpleBlockStateProvider(States.GINKGO_LOG),
                                new SimpleBlockStateProvider(States.GINKGO_LEAVES),
                                new SpruceFoliagePlacer(
                                        FeatureSpread.create(2, 1),
                                        FeatureSpread.create(0, 2),
                                        FeatureSpread.create(1, 1)),
                                new StraightTrunkPlacer(5, 5, 1),
                                new TwoLayerFeature(2, 0, 2))
                                .build()));

        GINKGO_FANCY_TREE = register("ginkgo_fancy_tree",
                ModFeature.DIOECIOUS_TREE_INSTANCE.withConfiguration(
                        new BaseTreeFeatureConfig.Builder(
                                new SimpleBlockStateProvider(States.GINKGO_LOG),
                                new SimpleBlockStateProvider(States.GINKGO_LEAVES),
                                new FancyFoliagePlacer(
                                        FeatureSpread.create(2),
                                        FeatureSpread.create(4), 4),
                                new FancyTrunkPlacer(3, 11, 0),
                                new TwoLayerFeature(0, 0, 0, OptionalInt.of(4)))
                                .setIgnoreVines()
                                .setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                                .build()));

        LARGE_CONIC_GINKGO_TREE = register("large_conic_ginkgo_tree",
                ModFeature.DIOECIOUS_TREE_INSTANCE.withConfiguration(
                        new BaseTreeFeatureConfig.Builder(
                                new SimpleBlockStateProvider(States.GINKGO_LOG),
                                new SimpleBlockStateProvider(States.GINKGO_LEAVES),
                                new MegaPineFoliagePlacer(
                                        FeatureSpread.create(0),
                                        FeatureSpread.create(0),
                                        FeatureSpread.create(13, 4)),
                                new GiantTrunkPlacer(13, 2, 14),
                                new TwoLayerFeature(1, 1, 2))
                                .build()));

        ANCIENT_GINKGO_TREE = register("ancient_ginkgo_tree",
                ModFeature.DIOECIOUS_TREE_INSTANCE.withConfiguration(
                        new BaseTreeFeatureConfig.Builder(
                                new SimpleBlockStateProvider(States.GINKGO_LOG),
                                new SimpleBlockStateProvider(States.GINKGO_LEAVES),
                                new FancyFoliagePlacer(
                                        FeatureSpread.create(2),
                                        FeatureSpread.create(4), 4),
                                new AncientMetrosiderosTrunkPlacer(5, 2, 1, 7, 5),
                                new ThreeLayerFeature(1, 1, 0, 1, 2, OptionalInt.empty()))
                                .setHeightmap(Heightmap.Type.MOTION_BLOCKING)
                                .setIgnoreVines()
                                .build()));
    }


    public static final class States {
        protected static final BlockState ACEROLA_LOG = ModWood.ACEROLA_LOG.get().getDefaultState();
        protected static final BlockState ACEROLA_LEAVES = OrchardTrees.ACEROLA_LEAVES.get().getDefaultState();

        protected static final BlockState LIQUIDAMBAR_LOG = ModWood.LIQUIDAMBAR_LOG.get().getDefaultState();
        protected static final BlockState LIQUIDAMBAR_LEAVES = Deciduous.LIQUIDAMBAR_LEAVES.get().getDefaultState();

        protected static final BlockState BAMBOOLEAF_OAK_LOG = ModWood.BAMBOOLEAF_OAK_LOG.get().getDefaultState();
        protected static final BlockState BAMBOOLEAF_OAK_LEAVES = Evergreen.BAMBOOLEAF_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState MYRTACEAE_LOG = ModWood.MYRTACEAE_LOG.get().getDefaultState();
        protected static final BlockState LILLY_PILLY_LEAVES = Evergreen.COMMON_LILLY_PILLY_LEAVES.get().getDefaultState();
        protected static final BlockState COMMON_MYRTLE_LEAVES = FloweringTrees.COMMON_MYRTLE_LEAVES.get().getDefaultState();
        protected static final BlockState GUAVA_LEAVES = OrchardTrees.GUAVA_LEAVES.get().getDefaultState();
        protected static final BlockState PURPLE_GUAVA_LEAVES = OrchardTrees.PURPLE_GUAVA_LEAVES.get().getDefaultState();

        protected static final BlockState BOTTLEBRUSH_LOG = ModWood.BOTTLEBRUSH_LOG.get().getDefaultState();
        protected static final BlockState POHUTUKAWA_LEAVES = FloweringTrees.POHUTUKAWA_LEAVES.get().getDefaultState();
        protected static final BlockState CALLISTEMON_LEAVES = FloweringTrees.CALLISTEMON_LEAVES.get().getDefaultState();

        protected static final BlockState LAUREL_LOG = ModWood.LAUREL_LOG.get().getDefaultState();
        protected static final BlockState AVOCADO_LEAVES = OrchardTrees.AVOCADO_LEAVES.get().getDefaultState();
        protected static final BlockState MACHILLUS_LEAVES = Evergreen.MACHILLUS_LEAVES.get().getDefaultState();
        protected static final BlockState OCOTEA_LEAVES = Evergreen.OCOTEA_LEAVES.get().getDefaultState();
        protected static final BlockState CALIFORNIA_LAUREL_LEAVES = Evergreen.CALIFORNIA_LAUREL_LEAVES.get().getDefaultState();
        protected static final BlockState REDBAY_LEAVES = Evergreen.REDBAY_LEAVES.get().getDefaultState();
        protected static final BlockState SWAMPBAY_LEAVES = Evergreen.SWAMPBAY_LEAVES.get().getDefaultState();
        protected static final BlockState PHOEBE_ZHENNAN_LEAVES = Evergreen.PHOEBE_ZHENNAN_LEAVES.get().getDefaultState();

        protected static final BlockState AGATHIS_LOG = ModWood.AGATHIS_LOG.get().getDefaultState();
        protected static final BlockState AGATHIS_LEAVES = Conifers.AGATHIS_LEAVES.get().getDefaultState();

        protected static final BlockState BLACKWOOD_ACACIA_LOG = ModWood.BLACKWOOD_ACACIA_LOG.get().getDefaultState();
        protected static final BlockState BLACKWOOD_ACACIA_LEAVES = FloweringTrees.BLACKWOOD_ACACIA_LEAVES.get().getDefaultState();

        protected static final BlockState STONE_OAK_LOG = ModWood.STONE_OAK_LOG.get().getDefaultState();
        protected static final BlockState STONE_OAK_LEAVES = Evergreen.STONE_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState RING_CUPPED_OAK_LOG = ModWood.RING_CUPPED_OAK_LOG.get().getDefaultState();
        protected static final BlockState RING_CUPPED_OAK_LEAVES = Evergreen.RING_CUPPED_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState SAND_LAUREL_OAK_LOG = ModWood.SAND_LAUREL_OAK_LOG.get().getDefaultState();
        protected static final BlockState SAND_LAUREL_OAK_LEAVES = Evergreen.SAND_LAUREL_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState RAINBOW_EUCALYPTUS_LOG = ModWood.RAINBOW_EUCALYPTUS_LOG.get().getDefaultState();
        protected static final BlockState RAINBOW_EUCALYPTUS_LEAVES = Evergreen.RAINBOW_EUCALYPTUS_LEAVES.get().getDefaultState();

        protected static final BlockState CAMPHOR_LOG = ModWood.CAMPHOR_LOG.get().getDefaultState();
        protected static final BlockState CAMPHOR_LEAVES = Evergreen.CAMPHOR_LEAVES.get().getDefaultState();



        protected static final BlockState LYCHEE_LOG = ModWood.LYCHEE_LOG.get().getDefaultState();
        protected static final BlockState LYCHEE_LEAVES = OrchardTrees.LYCHEE_LEAVES.get().getDefaultState();

        protected static final BlockState PRIVET_LOG = ModWood.PRIVET_LOG.get().getDefaultState();
        protected static final BlockState WAX_LEAF_PRIVET_LEAVES = Evergreen.WAX_LEAF_PRIVET_LEAVES.get().getDefaultState();
        protected static final BlockState MOCK_PRIVET_LEAVES = Evergreen.MOCK_PRIVET_LEAVES.get().getDefaultState();

        protected static final BlockState CINNAMON_LOG = ModWood.CINNAMON_LOG.get().getDefaultState();
        protected static final BlockState CINNAMON_LEAVES = Evergreen.CINNAMON_LEAVES.get().getDefaultState();

        protected static final BlockState CASTANOPSIS_LOG = ModWood.CASTANOPSIS_LOG.get().getDefaultState();
        protected static final BlockState CASTANOPSIS_LEAVES = Evergreen.CASTANOPSIS_LEAVES.get().getDefaultState();

        //protected static final BlockState JAPANESE_EVERGREEN_OAK_LOG = ModWood.JAPANESE_EVERGREEN_OAK_LOG.get().getDefaultState();
        //protected static final BlockState JAPANESE_EVERGREEN_OAK_LEAVES = Evergreen.JAPANESE_EVERGREEN_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState ANNONA_LOG = ModWood.ANNONA_LOG.get().getDefaultState();
        protected static final BlockState SUGAR_APPLE_LEAVES = OrchardTrees.SUGAR_APPLE_LEAVES.get().getDefaultState();
        //protected static final BlockState PAWPAW_LEAVES = OrchardTrees.PAWPAW_LEAVES.get().getDefaultState();

        protected static final BlockState COLIHUE_BAMBOO_LOG = ModWood.COLIHUE_BAMBOO_BLOCK.get().getDefaultState();
        protected static final BlockState COLIHUE_BAMBOO_LEAVES = Evergreen.COLIHUE_BAMBOO_LEAVES.get().getDefaultState();

        protected static final BlockState PATAGONIAN_CYPRESS_LOG = ModWood.PATAGONIAN_CYPRESS_LOG.get().getDefaultState();
        protected static final BlockState PATAGONIAN_CYPRESS_LEAVES = Conifers.PATAGONIAN_CYPRESS_LEAVES.get().getDefaultState();

        protected static final BlockState TEAK_LOG = ModWood.TEAK_LOG.get().getDefaultState();
        protected static final BlockState TEAK_LEAVES = Deciduous.TEAK_LEAVES.get().getDefaultState();

        protected static final BlockState PINK_IVORY_LOG = ModWood.PINK_IVORY_LOG.get().getDefaultState();
        protected static final BlockState PINK_IVORY_LEAVES = Deciduous.PINK_IVORY_LEAVES.get().getDefaultState();

        protected static final BlockState ORCHID_TREE_LOG = ModWood.ORCHID_TREE_LOG.get().getDefaultState();
        protected static final BlockState ORCHID_TREE_LEAVES = FloweringTrees.ORCHID_TREE_LEAVES.get().getDefaultState();

        protected static final BlockState MILKWOOD_LOG = ModWood.MILKWOOD_LOG.get().getDefaultState();
        protected static final BlockState RED_PLUMERIA_LEAVES = FloweringTrees.RED_PLUMERIA_LEAVES.get().getDefaultState();
        protected static final BlockState WHITE_PLUMERIA_LEAVES = FloweringTrees.WHITE_PLUMERIA_LEAVES.get().getDefaultState();
        protected static final BlockState YELLOW_PLUMERIA_LEAVES = FloweringTrees.YELLOW_PLUMERIA_LEAVES.get().getDefaultState();
        protected static final BlockState PINK_PLUMERIA_LEAVES = FloweringTrees.PINK_PLUMERIA_LEAVES.get().getDefaultState();
        protected static final BlockState ORANGE_PLUMERIA_LEAVES = FloweringTrees.ORANGE_PLUMERIA_LEAVES.get().getDefaultState();
        protected static final BlockState RED_OLEANDER_LEAVES = FloweringTrees.OLEANDER_RED_LEAVES.get().getDefaultState();
        protected static final BlockState WHITE_OLEANDER_LEAVES = FloweringTrees.OLEANDER_WHITE_LEAVES.get().getDefaultState();
        protected static final BlockState PINK_OLEANDER_LEAVES = FloweringTrees.OLEANDER_PINK_LEAVES.get().getDefaultState();
        protected static final BlockState DARK_PINK_OLEANDER_LEAVES = FloweringTrees.OLEANDER_DARK_PINK_LEAVES.get().getDefaultState();
        protected static final BlockState ORANGE_OLEANDER_LEAVES = FloweringTrees.ORANGE_OLEANDER_LEAVES.get().getDefaultState();
        protected static final BlockState YELLOW_OLEANDER_LEAVES = FloweringTrees.YELLOW_OLEANDER_LEAVES.get().getDefaultState();

        protected static final BlockState BANANA_LOG = OrchardTrees.BANANA_LOG.get().getDefaultState();
        protected static final BlockState BANANA_LEAVES = OrchardTrees.BANANA_LEAVES.get().getDefaultState();

        protected static final BlockState CHAMPAK_LOG = ModWood.CHAMPAK_LOG.get().getDefaultState();
        protected static final BlockState CHAMPAK_LEAVES = FloweringTrees.CHAMPAK_LEAVES.get().getDefaultState();

        protected static final BlockState PLUM_LOG = ModWood.PRUNUS_LOG.get().getDefaultState();
        protected static final BlockState CHERRY_PLUM_SPRING = OrchardTrees.CHERRY_PLUM_FLOWERING_LEAVES.get().getDefaultState();
        protected static final BlockState PEACH_SPRING = OrchardTrees.PEACH_BLOSSOM.get().getDefaultState();
        protected static final BlockState ALMOND_SPRING = OrchardTrees.ALMOND_BLOSSOM.get().getDefaultState();

        protected static final BlockState BALD_CYPRESS_LOG = ModWood.BALD_CYPRESS_LOG.get().getDefaultState();
        protected static final BlockState BALD_CYPRESS_LEAVES = Conifers.BALD_CYPRESS_LEAVES.get().getDefaultState();

        protected static final BlockState LARCH_LOG = ModWood.LARCH_LOG.get().getDefaultState();
        protected static final BlockState LARCH_LEAVES = Conifers.LARCH_LEAVES.get().getDefaultState();
        protected static final BlockState LARCH_TAIGA_SPRING_BRANCHES = Conifers.LARCH_BRANCHES.get().getDefaultState();

        protected static final BlockState PERSIMMON_LOG = ModWood.PERSIMMON_LOG.get().getDefaultState();
        protected static final BlockState PERSIMMON_LEAVES = OrchardTrees.PERSIMMON_LEAVES.get().getDefaultState();

        protected static final BlockState AFRICAN_EBONY_LOG = ModWood.AFRICAN_EBONY_LOG.get().getDefaultState();
        protected static final BlockState JACKALBERRY_LEAVES = Evergreen.JACKALBERRY_LEAVES.get().getDefaultState();
        //protected static final BlockState GABON_EBONY_LEAVES = Evergreen.GABON_EBONY_LEAVES.get().getDefaultState();

        protected static final BlockState FIR_LOG = ModWood.FIR_LOG.get().getDefaultState();
        protected static final BlockState SUBALPINE_FIR_LEAVES = Conifers.SUBALPINE_FIR_LEAVES.get().getDefaultState();
        protected static final BlockState WHITE_FIR_LEAVES = Conifers.WHITE_FIR_LEAVES.get().getDefaultState();

        protected static final BlockState MUGO_PINE_LOG = ModWood.MUGO_PINE_LOG.get().getDefaultState();
        protected static final BlockState MUGO_PINE_LEAVES = Conifers.MUGO_PINE_LEAVES.get().getDefaultState();

        protected static final BlockState YELLOW_PINE_LOG = ModWood.YELLOW_PINE_LOG.get().getDefaultState();
        protected static final BlockState SLASH_PINE_LEAVES = Conifers.SLASH_PINE_LEAVES.get().getDefaultState();
        protected static final BlockState LOBLOLLY_PINE_LEAVES = Conifers.LOBLOLLY_PINE_LEAVES.get().getDefaultState();

        protected static final BlockState OIL_PALM_LOG = ModWood.OIL_PALM_LOG.get().getDefaultState();
        protected static final BlockState OIL_PALM_LEAVES = OrchardTrees.OIL_PALM_LEAVES.get().getDefaultState();

        protected static final BlockState WILLOW_LOG = ModWood.WILLOW_LOG.get().getDefaultState();
        protected static final BlockState WEEPING_WILLOW_LEAVES = Deciduous.WEEPING_WILLOW_LEAVES.get().getDefaultState();

        protected static final BlockState BAOBAB_LOG = ModWood.BAOBAB_LOG.get().getDefaultState();
        protected static final BlockState BAOBAB_LEAVES = Deciduous.BAOBAB_LEAVES.get().getDefaultState();

        protected static final BlockState ASPEN_LOG = ModWood.ASPEN_LOG.get().getDefaultState();
        protected static final BlockState ASPEN_LEAVES = Deciduous.ASPEN_LEAVES.get().getDefaultState();
        protected static final BlockState ASPEN_TAIGA_SPRING_BRANCHES = Deciduous.ASPEN_BRANCHES.get().getDefaultState();

        protected static final BlockState SILVER_BISMARCK_PALM_LOG = ModWood.SILVER_BISMARCK_PALM_LOG.get().getDefaultState();
        protected static final BlockState SILVER_BISMARCK_PALM_LEAVES = Evergreen.SILVER_BISMARCK_PALM_LEAVES.get().getDefaultState();

        protected static final BlockState MARULA_LOG = ModWood.MARULA_LOG.get().getDefaultState();
        protected static final BlockState MARULA_LEAVES = OrchardTrees.MARULA_LEAVES.get().getDefaultState();

        protected static final BlockState HAZELNUT_LOG = ModWood.HAZELNUT_LOG.get().getDefaultState();
        protected static final BlockState HAZELNUT_SPRING = OrchardTrees.HAZELNUT_SPRING_BLOOM.get().getDefaultState();

        protected static final BlockState SAUSAGE_TREE_LOG = ModWood.SAUSAGE_TREE_LOG.get().getDefaultState();
        protected static final BlockState SAUSAGE_TREE_LEAVES = FloweringTrees.SAUSAGE_TREE_LEAVES.get().getDefaultState();

        protected static final BlockState BREADFRUIT_LEAVES = OrchardTrees.BREADFRUIT_LEAVES.get().getDefaultState();
        protected static final BlockState DURIAN_LEAVES = OrchardTrees.DURIAN_LEAVES.get().getDefaultState();

        protected static final BlockState SORBUS_LOG = ModWood.SORBUS_LOG.get().getDefaultState();
        protected static final BlockState ROWAN_SPRING = Deciduous.ROWAN_FLOWERING_LEAVES.get().getDefaultState();
        protected static final BlockState HAWTHORN_SPRING = FloweringTrees.HAWTHORN_FLOWERING_LEAVES.get().getDefaultState();
        protected static final BlockState PINK_CRABAPPLE_SPRING = FloweringTrees.PINK_CRABAPPLE_BLOSSOM.get().getDefaultState();
        protected static final BlockState WHITE_CRABAPPLE_SPRING = FloweringTrees.WHITE_CRABAPPLE_BLOSSOM.get().getDefaultState();
        protected static final BlockState RED_CRABAPPLE_SPRING = FloweringTrees.RED_CRABAPPLE_BLOSSOM.get().getDefaultState();
        protected static final BlockState LOQUAT_LEAVES = OrchardTrees.LOQUAT_LEAVES.get().getDefaultState();
        protected static final BlockState APPLE_SPRING = OrchardTrees.APPLE_BLOSSOM.get().getDefaultState();

        protected static final BlockState JUNIPER_LOG = ModWood.JUNIPER_LOG.get().getDefaultState();
        protected static final BlockState COMMON_JUNIPER_LEAVES = Conifers.COMMON_JUNIPER_LEAVES.get().getDefaultState();

        protected static final BlockState PONDEROSA_PINE_LOG = ModWood.PONDEROSA_PINE_LOG.get().getDefaultState();
        protected static final BlockState PONDEROSA_PINE_LEAVES = Conifers.PONDEROSA_PINE_LEAVES.get().getDefaultState();

        protected static final BlockState DOUGLAS_FIR_LOG = ModWood.DOUGLAS_FIR_LOG.get().getDefaultState();
        protected static final BlockState DOUGLAS_FIR_LEAVES = Conifers.DOUGLAS_FIR_LEAVES.get().getDefaultState();

        protected static final BlockState GINKGO_LOG = ModWood.GINKGO_LOG.get().getDefaultState();
        protected static final BlockState GINKGO_LEAVES = Deciduous.GINKGO_LEAVES.get().getDefaultState();

        protected static final BlockState PINYON_LOG = ModWood.PINYON_LOG.get().getDefaultState();
        protected static final BlockState PINYON_LEAVES = Conifers.PINYON_LEAVES.get().getDefaultState();

        protected static final BlockState CAROB_LOG = ModWood.CAROB_LOG.get().getDefaultState();
        protected static final BlockState CAROB_LEAVES = OrchardTrees.CAROB_LEAVES.get().getDefaultState();

        protected static final BlockState PLANE_LOG = ModWood.PLANE_LOG.get().getDefaultState();
        protected static final BlockState PLANE_LEAVES = Deciduous.PLANE_LEAVES.get().getDefaultState();

        protected static final BlockState SWEET_CHESTNUT_LOG = ModWood.SWEET_CHESTNUT_LOG.get().getDefaultState();
        protected static final BlockState SWEET_CHESTNUT_LEAVES = OrchardTrees.SWEET_CHESTNUT_LEAVES.get().getDefaultState();

        protected static final BlockState SABAL_LOG = ModWood.SABAL_LOG.get().getDefaultState();
        protected static final BlockState SABAL_LEAVES = Evergreen.SABAL_LEAVES.get().getDefaultState();

        protected static final BlockState WAX_PALM_LOG = ModWood.WAX_PALM_LOG.get().getDefaultState();
        protected static final BlockState WAX_PALM_LEAVES = Evergreen.WAX_PALM_LEAVES.get().getDefaultState();

        protected static final BlockState PISTACHIO_LOG = ModWood.PISTACHIO_LOG.get().getDefaultState();
        protected static final BlockState PISTACHIO_LEAVES = OrchardTrees.PISTACHIO_LEAVES.get().getDefaultState();
        protected static final BlockState MASTIC_LEAVES = Evergreen.MASTIC_LEAVES.get().getDefaultState();
        protected static final BlockState TEREBINTH_LEAVES = Deciduous.TEREBINTH_LEAVES.get().getDefaultState();

        protected static final BlockState COCONUT_LOG = ModWood.COCONUT_LOG.get().getDefaultState();
        protected static final BlockState COCONUT_LEAVES = OrchardTrees.COCONUT_LEAVES.get().getDefaultState();

        protected static final BlockState DATE_LOG = ModWood.DATE_LOG.get().getDefaultState();
        protected static final BlockState DATE_LEAVES = OrchardTrees.DATE_LEAVES.get().getDefaultState();
        protected static final BlockState CANARY_DATE_LEAVES = Evergreen.CANARY_DATE_LEAVES.get().getDefaultState();

        protected static final BlockState SOCOTRA_CUCUMBER_LOG = ModWood.SOCOTRA_CUCUMBER_LOG.get().getDefaultState();
        protected static final BlockState SOCOTRA_CUCUMBER_LEAVES = Deciduous.SOCOTRA_CUCUMBER_LEAVES.get().getDefaultState();

        protected static final BlockState YEW_LOG = ModWood.YEW_LOG.get().getDefaultState();
        protected static final BlockState YEW_LEAVES = Conifers.YEW_LEAVES.get().getDefaultState();

        protected static final BlockState JAPANESE_PINE_LOG = ModWood.JAPANESE_PINE_LOG.get().getDefaultState();
        protected static final BlockState JAPANESE_PINE_LEAVES = Conifers.JAPANESE_PINE_LEAVES.get().getDefaultState();

        protected static final BlockState DRAGON_BLOOD_LOG = ModWood.DRAGON_BLOOD_LOG.get().getDefaultState();
        protected static final BlockState DRAGON_BLOOD_LEAVES = Evergreen.DRAGON_BLOOD_LEAVES.get().getDefaultState();

        protected static final BlockState DESERT_ROSE_LOG = ModWood.SOCOTRA_DESERT_ROSE_LOG.get().getDefaultState();
        protected static final BlockState DESERT_ROSE_LEAVES = FloweringTrees.SOCOTRA_DESERT_ROSE_LEAVES.get().getDefaultState();

        protected static final BlockState BEECH_LOG = ModWood.BEECH_LOG.get().getDefaultState();
        protected static final BlockState BEECH_LEAVES = Deciduous.BEECH_LEAVES.get().getDefaultState();
        protected static final BlockState COOPER_BEECH_LEAVES = Deciduous.COOPER_BEECH_LEAVES.get().getDefaultState();

        protected static final BlockState HEMLOCK_LOG = ModWood.HEMLOCK_LOG.get().getDefaultState();
        protected static final BlockState WESTERN_HEMLOCK_LEAVES = Conifers.WESTERN_HEMLOCK_LEAVES.get().getDefaultState();
        protected static final BlockState MOUNTAIN_HEMLOCK_LEAVES = Conifers.MOUNTAIN_HEMLOCK_LEAVES.get().getDefaultState();

        protected static final BlockState ARAUCARIA_LOG = ModWood.ARAUCARIA_LOG.get().getDefaultState();
        protected static final BlockState COOK_PINE_LEAVES = Conifers.COOK_PINE_LEAVES.get().getDefaultState();
        protected static final BlockState NORFOLK_PINE_LEAVES = Conifers.NORFOLK_PINE_LEAVES.get().getDefaultState();
        protected static final BlockState MONKEY_PUZZLE_LEAVES = Conifers.MONKEY_PUZZLE_LEAVES.get().getDefaultState();
        protected static final BlockState BUNYA_PINE_LEAVES = Conifers.BUNYA_PINE_LEAVES.get().getDefaultState();
        protected static final BlockState HOOP_PINE_LEAVES = Conifers.HOOP_PINE_LEAVES.get().getDefaultState();

        protected static final BlockState HOLM_OAK_LOG = ModWood.HOLM_OAK_LOG.get().getDefaultState();
        protected static final BlockState HOLM_OAK_LEAVES = Evergreen.HOLM_OAK_LEAVES.get().getDefaultState();
        protected static final BlockState KERMES_OAK_LEAVES = Evergreen.KERMES_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState RED_OAK_LEAVES = Deciduous.RED_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState CORK_OAK_LOG = ModWood.CORK_OAK_LOG.get().getDefaultState();
        protected static final BlockState CORK_OAK_LEAVES = Evergreen.CORK_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState COAST_LIVE_OAK_LOG = ModWood.COAST_LIVE_OAK_LOG.get().getDefaultState();
        protected static final BlockState COAST_LIVE_OAK_LEAVES = Evergreen.COAST_LIVE_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState LAUREL_OAK_LOG = ModWood.LAUREL_OAK_LOG.get().getDefaultState();
        protected static final BlockState LAUREL_OAK_LEAVES = Deciduous.LAUREL_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState MESQUITE_LOG = ModWood.MESQUITE_LOG.get().getDefaultState();
        protected static final BlockState MESQUITE_LEAVES = Deciduous.MESQUITE_LEAVES.get().getDefaultState();

        protected static final BlockState COAST_COTTONWOOD_LOG = ModWood.COAST_COTTONWOOD_LOG.get().getDefaultState();
        protected static final BlockState COAST_COTTONWOOD_LEAVES = FloweringTrees.COAST_COTTONWOOD_LEAVES.get().getDefaultState();

        protected static final BlockState FIG_LOG = ModWood.FIG_LOG.get().getDefaultState();
        protected static final BlockState FIG_LEAVES = OrchardTrees.FIG_LEAVES.get().getDefaultState();
        protected static final BlockState WHITE_FIG_LEAVES = OrchardTrees.WHITE_FIG_LEAVES.get().getDefaultState();
        protected static final BlockState SYCAMORE_FIG_LEAVES = OrchardTrees.SYCAMORE_FIG_LEAVES.get().getDefaultState();
        protected static final BlockState WEEPING_FIG_LEAVES = Evergreen.WEEPING_FIG_LEAVES.get().getDefaultState();
        protected static final BlockState INDIAN_LAUREL_LEAVES = Evergreen.INDIAN_LAUREL_LEAVES.get().getDefaultState();
        protected static final BlockState RUBBER_TREE_LEAVES = Evergreen.RUBBER_TREE_LEAVES.get().getDefaultState();

        protected static final BlockState OLIVE_LOG = ModWood.OLIVE_LOG.get().getDefaultState();
        protected static final BlockState OLIVE_LEAVES = OrchardTrees.OLIVE_LEAVES.get().getDefaultState();

        protected static final BlockState ERYTHRINA_LOG = ModWood.ERYTHRINA_LOG.get().getDefaultState();
        protected static final BlockState INDIAN_CORAL_BRANCHES = FloweringTrees.INDIAN_CORAL_BRANCHES.get().getDefaultState();
        protected static final BlockState INDIAN_CORAL_LEAVES = FloweringTrees.INDIAN_CORAL_LEAVES.get().getDefaultState();

        protected static final BlockState TROPICAL_ALMOND_LOG = ModWood.TROPICAL_ALMOND_LOG.get().getDefaultState();
        protected static final BlockState TROPICAL_ALMOND_LEAVES = Deciduous.TROPICAL_ALMOND_LEAVES.get().getDefaultState();

        protected static final BlockState SOUTHERN_MAGNOLIA_LOG = ModWood.SOUTHERN_MAGNOLIA_LOG.get().getDefaultState();
        protected static final BlockState SOUTHERN_MAGNOLIA_LEAVES = FloweringTrees.SOUTHERN_MAGNOLIA_LEAVES.get().getDefaultState();


        protected static final BlockState CRAPE_MYRTLE_LOG = ModWood.CRAPE_MYRTLE_LOG.get().getDefaultState();
        protected static final BlockState RED_CRAPE_MYRTLE_LEAVES = FloweringTrees.RED_CRAPE_MYRTLE_LEAVES.get().getDefaultState();
        protected static final BlockState PURPLE_CRAPE_MYRTLE_LEAVES = FloweringTrees.PURPLE_CRAPE_MYRTLE_LEAVES.get().getDefaultState();
        protected static final BlockState WHITE_CRAPE_MYRTLE_LEAVES = FloweringTrees.WHITE_CRAPE_MYRTLE_LEAVES.get().getDefaultState();
        protected static final BlockState PINK_CRAPE_MYRTLE_LEAVES = FloweringTrees.PINK_CRAPE_MYRTLE_LEAVES.get().getDefaultState();

        protected static final BlockState POMEGRANATE_LOG = ModWood.POMEGRANATE_LOG.get().getDefaultState();
        protected static final BlockState POMEGRANATE_LEAVES = OrchardTrees.POMEGRANATE_LEAVES.get().getDefaultState();

        protected static final BlockState BAYBERRY_LOG = ModWood.BAYBERRY_LOG.get().getDefaultState();
        protected static final BlockState SOUTHERN_WAX_MYRTLE_LEAVES = Evergreen.SOUTHERN_WAX_MYRTLE_LEAVES.get().getDefaultState();

        protected static final BlockState STONE_PINE_LOG = ModWood.MEDITERRANEAN_PINE_LOG.get().getDefaultState();
        protected static final BlockState STONE_PINE_LEAVES = Conifers.STONE_PINE_LEAVES.get().getDefaultState();
        protected static final BlockState ALEPPO_PINE_LEAVES = Conifers.ALEPPO_PINE_LEAVES.get().getDefaultState();
        protected static final BlockState MARITIME_PINE_LEAVES = Conifers.MARITIME_PINE_LEAVES.get().getDefaultState();
        protected static final BlockState BRUTIA_PINE_LEAVES = Conifers.BRUTIA_PINE_LEAVES.get().getDefaultState();

        protected static final BlockState CHINESE_RED_PINE_LOG = ModWood.CHINESE_RED_PINE_LOG.get().getDefaultState();
        protected static final BlockState MASSON_PINE_LEAVES = Conifers.MASSON_PINE_LEAVES.get().getDefaultState();


        protected static final BlockState ELDERBERRY_LOG = ModWood.ELDERBERRY_LOG.get().getDefaultState();
        protected static final BlockState ELDERBERRY_LEAVES = FloweringTrees.ELDERBERRY_LEAVES.get().getDefaultState();

        protected static final BlockState STRAWBERRY_TREE_LOG = ModWood.STRAWBERRY_TREE_LOG.get().getDefaultState();
        protected static final BlockState STRAWBERRY_TREE_LEAVES = OrchardTrees.STRAWBERRY_TREE_LEAVES.get().getDefaultState();

        protected static final BlockState ITALIAN_CYPRESS_LOG = ModWood.ITALIAN_CYPRESS_LOG.get().getDefaultState();
        protected static final BlockState ITALIAN_CYPRESS_LEAVES = Conifers.ITALIAN_CYPRESS_LEAVES.get().getDefaultState();

        protected static final BlockState RED_KAPOK_LEAVES = FloweringTrees.RED_KAPOK_LEAVES.get().getDefaultState();
        protected static final BlockState JUNGLE_LOG = Blocks.JUNGLE_LOG.getDefaultState();
        protected static final BlockState JUNGLE_LEAVES = Blocks.JUNGLE_LEAVES.getDefaultState();

        protected static final BlockState ACACIA_LOG = Blocks.ACACIA_LOG.getDefaultState();
        protected static final BlockState ACACIA_LEAVES = Blocks.ACACIA_LEAVES.getDefaultState();

        protected static final BlockState OAK_LOG = Blocks.OAK_LOG.getDefaultState();
        protected static final BlockState OAK_LEAVES = Blocks.OAK_LEAVES.getDefaultState();

        protected static final BlockState JAPANESE_MAPLE_LOG = ModWood.MAPLE_LOG.get().getDefaultState();
        protected static final BlockState JAPANESE_MAPLE_LEAVES = Deciduous.JAPANESE_MAPLE_LEAVES.get().getDefaultState();
        protected static final BlockState RED_MAPLE_LEAVES = Deciduous.RED_MAPLE_LEAVES.get().getDefaultState();

        protected static final BlockState MULBERRY_LOG = ModWood.MULBERRY_LOG.get().getDefaultState();
        protected static final BlockState MULBERRY_LEAVES = OrchardTrees.MULBERRY_LEAVES.get().getDefaultState();

        protected static final BlockState STARFRUIT_LOG = ModWood.STARFRUIT_LOG.get().getDefaultState();
        protected static final BlockState STARFRUIT_LEAVES = OrchardTrees.STARFRUIT_LEAVES.get().getDefaultState();

        protected static final BlockState TEA_LOG = ModWood.TEA_LOG.get().getDefaultState();
        protected static final BlockState CAMELLIA_LEAVES = FloweringTrees.CAMELLIA_LEAVES.get().getDefaultState();
        protected static final BlockState TEA_LEAVES = Evergreen.TEA_LEAVES.get().getDefaultState();
        protected static final BlockState SCHIMA_LEAVES = FloweringTrees.SCHIMA_LEAVES.get().getDefaultState();

        protected static final BlockState CITRUS_LOG = ModWood.CITRUS_LOG.get().getDefaultState();
        protected static final BlockState ORANGE_LEAVES = OrchardTrees.ORANGE_LEAVES.get().getDefaultState();
        protected static final BlockState LEMON_LEAVES = OrchardTrees.LEMON_LEAVES.get().getDefaultState();
        protected static final BlockState MANDARIN_LEAVES = OrchardTrees.MANDARIN_LEAVES.get().getDefaultState();
        protected static final BlockState TAHITI_LIME_LEAVES = OrchardTrees.TAHITI_LIME_LEAVES.get().getDefaultState();
        protected static final BlockState CITRON_LEAVES = OrchardTrees.CITRON_LEAVES.get().getDefaultState();
        protected static final BlockState BUDDAH_HAND_LEAVES = OrchardTrees.BUDDHA_HAND_LEAVES.get().getDefaultState();
        protected static final BlockState GRAPEFRUIT_LEAVES = OrchardTrees.GRAPEFRUIT_LEAVES.get().getDefaultState();

        protected static final BlockState LIVE_OAK_LOG = ModWood.LIVE_OAK_LOG.get().getDefaultState();
        protected static final BlockState LIVE_OAK_LEAVES = Evergreen.LIVE_OAK_LEAVES.get().getDefaultState();

        protected static final BlockState ROYAL_POINCIANA_LOG = ModWood.ROYAL_POINCIANA_LOG.get().getDefaultState();
        protected static final BlockState ROYAL_POINCIANA_LEAVES = FloweringTrees.ROYAL_POINCIANA_LEAVES.get().getDefaultState();

        protected static final BlockState TAMARIND_LOG = ModWood.TAMARIND_LOG.get().getDefaultState();
        protected static final BlockState TAMARIND_LEAVES = OrchardTrees.TAMARIND_LEAVES.get().getDefaultState();

        protected static final BlockState PAPERBARK_LOG = ModWood.PAPERBARK_LOG.get().getDefaultState();
        protected static final BlockState EUCALYPTUS_LEAVES = Evergreen.EUCALYPTUS_LEAVES.get().getDefaultState();

        protected static final BlockState RUSTY_GUM_LOG = ModWood.RUSTY_GUM_LOG.get().getDefaultState();
        protected static final BlockState RUSTY_GUM_LEAVES = Evergreen.RUSTY_GUM_LEAVES.get().getDefaultState();

        protected static final BlockState CASUARINA_LOG = ModWood.CASUARINA_LOG.get().getDefaultState();
        protected static final BlockState CASUARINA_LEAVES = Evergreen.CASUARINA_LEAVES.get().getDefaultState();

        protected static final BlockState COTTONWOOD_LOG = ModWood.COTTONWOOD_LOG.get().getDefaultState();
        protected static final BlockState BLACK_POPLAR_LEAVES = Deciduous.BLACK_POPLAR_LEAVES.get().getDefaultState();
        protected static final BlockState FREMONT_POPLAR_LEAVES = Deciduous.FREMONT_POPLAR_LEAVES.get().getDefaultState();

        protected static final BlockState NOTHOFAGUS_LOG = ModWood.NOTHOFAGUS_LOG.get().getDefaultState();
        protected static final BlockState NOTHOFAGUS_ANTARCTICA_LEAVES = Deciduous.NOTHOFAGUS_ANTARCTICA_LEAVES.get().getDefaultState();
        protected static final BlockState COIHUE_LEAVES = Evergreen.COIHUE_LEAVES.get().getDefaultState();
        protected static final BlockState RED_AUTUMN_LENGA_LEAVES = Deciduous.RED_LENGA_LEAVES.get().getDefaultState();
        protected static final BlockState ORANGE_AUTUMN_LENGA_LEAVES = Deciduous.ORANGE_LENGA_LEAVES.get().getDefaultState();
        protected static final BlockState YELLOW_AUTUMN_LENGA_LEAVES = Deciduous.YELLOW_LENGA_LEAVES.get().getDefaultState();

        protected static final BlockState ILEX_LOG = ModWood.ILEX_LOG.get().getDefaultState();
        protected static final BlockState HOLLY_LEAVES = Evergreen.HOLLY_LEAVES.get().getDefaultState();

        protected static final BlockState PECAN_LOG = ModWood.PECAN_LOG.get().getDefaultState();
        protected static final BlockState PECAN_LEAVES = OrchardTrees.PECAN_LEAVES.get().getDefaultState();

        protected static final BlockState MANGO_LOG = ModWood.MANGO_LOG.get().getDefaultState();
        protected static final BlockState MANGO_LEAVES = OrchardTrees.MANGO_LEAVES.get().getDefaultState();

        protected static final BlockState WALNUT_LOG = ModWood.WALNUT_LOG.get().getDefaultState();
        protected static final BlockState WALNUT_LEAVES = OrchardTrees.WALNUT_LEAVES.get().getDefaultState();

        protected static final BlockState CANARY_PINE_LOG = ModWood.CANARY_PINE_LOG.get().getDefaultState();
        protected static final BlockState CANARY_PINE_LEAVES = Conifers.CANARY_PINE_LEAVES.get().getDefaultState();

        protected static final BlockState SPRUCE_LOG = Blocks.SPRUCE_LOG.getDefaultState();
        protected static final BlockState BLUE_SPRUCE_LEAVES = Conifers.BLUE_SPRUCE_LEAVES.get().getDefaultState();

        protected static final BlockState DARK_OAK_LOG = Blocks.DARK_OAK_LOG.getDefaultState();
        protected static final BlockState DARK_OAK_LEAVES = Blocks.DARK_OAK_LEAVES.getDefaultState();

        protected static final BlockState PODZOL = Blocks.PODZOL.getDefaultState();

    }

    static <FC extends IFeatureConfig> ConfiguredFeature<FC, ?> register(String p_243968_0_, ConfiguredFeature<FC, ?> p_243968_1_) {
        return Registry.register(WorldGenRegistries.CONFIGURED_FEATURE, p_243968_0_, p_243968_1_);
    }
}

