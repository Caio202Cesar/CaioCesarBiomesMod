package com.caiocesarmods.caiocesarbiomes.block.TreeClasses;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.Vines.PohutukawaBeardBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.CropLeavesBlocks.AppleBlossom;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.CropLeavesBlocks.AppleFallLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.CropLeavesBlocks.AppleLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.CropLeavesBlocks.AppleWinterBranches;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateCropLeavesBlock;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateDeciduousBlossomingBranches;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateDeciduousFallLeaves;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TropicalDecidous.TropicalSubtropicalDeciduousBranches;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TropicalDecidous.TropicalSubtropicalDeciduousLeaves;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class FloweringTrees {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);

    /// B
    //Blackwood acacia
    public static final RegistryObject<Block> BLACKWOOD_ACACIA_LEAVES = registerBlock("blackwood_acacia_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BLACKWOOD_ACACIA_SAPLING = registerBlock("blackwood_acacia_sapling",
            BlackwoodAcaciaSapling::new);

    /// C
    //Callistemon
    public static final RegistryObject<Block> CALLISTEMON_LEAVES = registerBlock("callistemon_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CALLISTEMON_SAPLING = registerBlock("callistemon_sapling",
            CallistemonSapling::new);

    //Camellia
    public static final RegistryObject<Block> CAMELLIA_LEAVES = registerBlock("camellia_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CAMELLIA_SAPLING = registerBlock("camellia_sapling",
            CamelliaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CAMELLIA_SAPLING = BLOCKS.register("potted_camellia_sapling",
            () -> new FlowerPotBlock(FloweringTrees.CAMELLIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Champak
    public static final RegistryObject<Block> CHAMPAK_LEAVES = registerBlock("champak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CHAMPAK_SAPLING = registerBlock("champak_sapling",
            ChampakSapling::new);

    //Coast Cottonwood
    public static final RegistryObject<Block> COAST_COTTONWOOD_LEAVES = registerBlock("coast_cottonwood_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> COAST_COTTONWOOD_SAPLING = registerBlock("coast_cottonwood_sapling",
            CoastCottonwoodSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_COAST_COTTONWOOD_SAPLING = BLOCKS.register("potted_coast_cottonwood_sapling",
            () -> new FlowerPotBlock(FloweringTrees.COAST_COTTONWOOD_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Common Myrtle
    public static final RegistryObject<Block> COMMON_MYRTLE_LEAVES = registerBlock("common_myrtle_leaves",
            () -> new CommonMyrtleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.COMMON_MYRTLE_FLOWERING_LEAVES));
    public static final RegistryObject<Block> COMMON_MYRTLE_FLOWERING_LEAVES = registerBlock("common_myrtle_flowering_leaves",
            () -> new CommonMyrtleFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.COMMON_MYRTLE_FRUITING_LEAVES));
    public static final RegistryObject<Block> COMMON_MYRTLE_FRUITING_LEAVES = registerBlock("common_myrtle_fruiting_leaves",
            () -> new CommonMyrtleFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.COMMON_MYRTLE_LEAVES));
    public static final RegistryObject<Block> COMMON_MYRTLE_SAPLING = registerBlock("common_myrtle_sapling",
            CommonMyrtleSapling::new);

    //Crabapple
    public static final RegistryObject<Block> PINK_CRABAPPLE_LEAVES = registerBlock("crabapple_pink_leaves",
            () -> new AppleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRABAPPLE_FALL_LEAVES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> PINK_CRABAPPLE_BLOSSOM = registerBlock("crabapple_pink_blossom",
            () -> new AppleBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRABAPPLE_FRUITING_LEAVES,
                    FloweringTrees.PINK_CRABAPPLE_BRANCHES,
                    FloweringTrees.PINK_CRABAPPLE_BRANCHES));
    public static final RegistryObject<Block> PINK_CRABAPPLE_FRUITING_LEAVES = registerBlock("crabapple_pink_fruiting_leaves",
            () -> new TemperateCropLeavesBlock(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRABAPPLE_LEAVES,
                    ModItems.CRABAPPLES,
                    false));
    public static final RegistryObject<Block> PINK_CRABAPPLE_FALL_LEAVES = registerBlock("crabapple_pink_fall_leaves",
            () -> new AppleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRABAPPLE_BRANCHES));
    public static final RegistryObject<Block> PINK_CRABAPPLE_BRANCHES = registerBlock("crabapple_pink_branches",
            () -> new AppleWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRABAPPLE_BLOSSOM,
                    ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> PINK_CRABAPPLE_SAPLING = registerBlock("crabapple_pink_sapling",
            CrabapplePinkSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_CRABAPPLE_SAPLING = BLOCKS.register("potted_crabapple_pink_sapling",
            () -> new FlowerPotBlock(FloweringTrees.PINK_CRABAPPLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> RED_CRABAPPLE_LEAVES = registerBlock("crabapple_red_leaves",
            () -> new AppleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRABAPPLE_FALL_LEAVES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> RED_CRABAPPLE_BLOSSOM = registerBlock("crabapple_red_blossom",
            () -> new AppleBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRABAPPLE_FRUITING_LEAVES,
                    FloweringTrees.RED_CRABAPPLE_BRANCHES,
                    FloweringTrees.RED_CRABAPPLE_BRANCHES));
    public static final RegistryObject<Block> RED_CRABAPPLE_FRUITING_LEAVES = registerBlock("crabapple_red_fruiting_leaves",
            () -> new TemperateCropLeavesBlock(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRABAPPLE_LEAVES,
                    ModItems.CRABAPPLES,
                    false));
    public static final RegistryObject<Block> RED_CRABAPPLE_FALL_LEAVES = registerBlock("crabapple_red_fall_leaves",
            () -> new AppleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRABAPPLE_BRANCHES));
    public static final RegistryObject<Block> RED_CRABAPPLE_BRANCHES = registerBlock("crabapple_red_branches",
            () -> new AppleWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRABAPPLE_BLOSSOM,
                    ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> RED_CRABAPPLE_SAPLING = registerBlock("crabapple_red_sapling",
            CrabappleRedSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RED_CRABAPPLE_SAPLING = BLOCKS.register("potted_crabapple_red_sapling",
            () -> new FlowerPotBlock(FloweringTrees.RED_CRABAPPLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> WHITE_CRABAPPLE_LEAVES = registerBlock("crabapple_white_leaves",
            () -> new AppleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRABAPPLE_FALL_LEAVES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> WHITE_CRABAPPLE_BLOSSOM = registerBlock("crabapple_white_blossom",
            () -> new AppleBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRABAPPLE_FRUITING_LEAVES,
                    FloweringTrees.WHITE_CRABAPPLE_BRANCHES,
                    FloweringTrees.WHITE_CRABAPPLE_BRANCHES));
    public static final RegistryObject<Block> WHITE_CRABAPPLE_FRUITING_LEAVES = registerBlock("crabapple_white_fruiting_leaves",
            () -> new TemperateCropLeavesBlock(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRABAPPLE_LEAVES,
                    ModItems.CRABAPPLES,
                    false));
    public static final RegistryObject<Block> WHITE_CRABAPPLE_FALL_LEAVES = registerBlock("crabapple_white_fall_leaves",
            () -> new AppleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRABAPPLE_BRANCHES));
    public static final RegistryObject<Block> WHITE_CRABAPPLE_BRANCHES = registerBlock("crabapple_white_branches",
            () -> new AppleWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRABAPPLE_BLOSSOM,
                    ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> WHITE_CRABAPPLE_SAPLING = registerBlock("crabapple_white_sapling",
            CrabappleWhiteSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_CRABAPPLE_SAPLING = BLOCKS.register("potted_crabapple_white_sapling",
            () -> new FlowerPotBlock(FloweringTrees.WHITE_CRABAPPLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Crape Myrtle
    public static final RegistryObject<Block> RED_CRAPE_MYRTLE_LEAVES = registerBlock("crape_myrtle_red_leaves",
            () -> new CrapeMyrtleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRAPE_MYRTLE_FLOWERING_LEAVES,
                    FloweringTrees.RED_CRAPE_MYRTLE_FALL_LEAVES,
                    FloweringTrees.RED_CRAPE_MYRTLE_BRANCHES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> RED_CRAPE_MYRTLE_FLOWERING_LEAVES = registerBlock("crape_myrtle_red_flowering_leaves",
            () -> new CrapeMyrtleFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRAPE_MYRTLE_LEAVES, ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> RED_CRAPE_MYRTLE_FALL_LEAVES = registerBlock("crape_myrtle_red_fall_leaves",
            () -> new CrapeMyrtleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRAPE_MYRTLE_BRANCHES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> RED_CRAPE_MYRTLE_BRANCHES = registerBlock("crape_myrtle_red_branches",
            () -> new CrapeMyrtleBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_CRAPE_MYRTLE_LEAVES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> RED_CRAPE_MYRTLE_SAPLING = registerBlock("crape_myrtle_red_sapling",
            CrapeMyrtleRedSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RED_CRAPE_MYRTLE_SAPLING = BLOCKS.register("potted_crape_myrtle_red_sapling",
            () -> new FlowerPotBlock(FloweringTrees.RED_CRAPE_MYRTLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> WHITE_CRAPE_MYRTLE_LEAVES = registerBlock("crape_myrtle_white_leaves",
            () -> new CrapeMyrtleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRAPE_MYRTLE_FLOWERING_LEAVES,
                    FloweringTrees.WHITE_CRAPE_MYRTLE_FALL_LEAVES,
                    FloweringTrees.WHITE_CRAPE_MYRTLE_BRANCHES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> WHITE_CRAPE_MYRTLE_FLOWERING_LEAVES = registerBlock("crape_myrtle_white_flowering_leaves",
            () -> new CrapeMyrtleFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRAPE_MYRTLE_LEAVES, ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> WHITE_CRAPE_MYRTLE_FALL_LEAVES = registerBlock("crape_myrtle_white_fall_leaves",
            () -> new CrapeMyrtleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRAPE_MYRTLE_BRANCHES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> WHITE_CRAPE_MYRTLE_BRANCHES = registerBlock("crape_myrtle_white_branches",
            () -> new CrapeMyrtleBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_CRAPE_MYRTLE_LEAVES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> WHITE_CRAPE_MYRTLE_SAPLING = registerBlock("crape_myrtle_white_sapling",
            CrapeMyrtleWhiteSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_CRAPE_MYRTLE_SAPLING = BLOCKS.register("potted_crape_myrtle_white_sapling",
            () -> new FlowerPotBlock(FloweringTrees.WHITE_CRAPE_MYRTLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> PURPLE_CRAPE_MYRTLE_LEAVES = registerBlock("crape_myrtle_purple_leaves",
            () -> new CrapeMyrtleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PURPLE_CRAPE_MYRTLE_FLOWERING_LEAVES,
                    FloweringTrees.PURPLE_CRAPE_MYRTLE_FALL_LEAVES,
                    FloweringTrees.PURPLE_CRAPE_MYRTLE_BRANCHES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PURPLE_CRAPE_MYRTLE_FLOWERING_LEAVES = registerBlock("crape_myrtle_purple_flowering_leaves",
            () -> new CrapeMyrtleFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PURPLE_CRAPE_MYRTLE_LEAVES, ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PURPLE_CRAPE_MYRTLE_FALL_LEAVES = registerBlock("crape_myrtle_purple_fall_leaves",
            () -> new CrapeMyrtleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PURPLE_CRAPE_MYRTLE_BRANCHES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> PURPLE_CRAPE_MYRTLE_BRANCHES = registerBlock("crape_myrtle_purple_branches",
            () -> new CrapeMyrtleBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PURPLE_CRAPE_MYRTLE_LEAVES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> PURPLE_CRAPE_MYRTLE_SAPLING = registerBlock("crape_myrtle_purple_sapling",
            CrapeMyrtlePurpleSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PURPLE_CRAPE_MYRTLE_SAPLING = BLOCKS.register("potted_crape_myrtle_purple_sapling",
            () -> new FlowerPotBlock(FloweringTrees.PURPLE_CRAPE_MYRTLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> PINK_CRAPE_MYRTLE_LEAVES = registerBlock("crape_myrtle_pink_leaves",
            () -> new CrapeMyrtleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRAPE_MYRTLE_FLOWERING_LEAVES,
                    FloweringTrees.PINK_CRAPE_MYRTLE_FALL_LEAVES,
                    FloweringTrees.PINK_CRAPE_MYRTLE_BRANCHES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PINK_CRAPE_MYRTLE_FLOWERING_LEAVES = registerBlock("crape_myrtle_pink_flowering_leaves",
            () -> new CrapeMyrtleFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRAPE_MYRTLE_LEAVES, ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> PINK_CRAPE_MYRTLE_FALL_LEAVES = registerBlock("crape_myrtle_pink_fall_leaves",
            () -> new CrapeMyrtleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRAPE_MYRTLE_BRANCHES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> PINK_CRAPE_MYRTLE_BRANCHES = registerBlock("crape_myrtle_pink_branches",
            () -> new CrapeMyrtleBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_CRAPE_MYRTLE_LEAVES, ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> PINK_CRAPE_MYRTLE_SAPLING = registerBlock("crape_myrtle_pink_sapling",
            CrapeMyrtlePinkSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_CRAPE_MYRTLE_SAPLING = BLOCKS.register("potted_crape_myrtle_pink_sapling",
            () -> new FlowerPotBlock(FloweringTrees.PINK_CRAPE_MYRTLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// E
    //Elderberry
    public static final RegistryObject<Block> ELDERBERRY_LEAVES = registerBlock("elderberry_leaves",
            () -> new ElderberryLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> ELDERBERRY_FLOWERING_LEAVES = registerBlock("elderberry_flowering_leaves",
            () -> new ElderberryFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.ELDERBERRY_FRUITING_LEAVES));
    public static final RegistryObject<Block> ELDERBERRY_FRUITING_LEAVES = registerBlock("elderberry_fruiting_leaves",
            () -> new ElderberryFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> ELDERBERRY_FALL_LEAVES = registerBlock("elderberry_fall_leaves",
            () -> new ElderberryFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.ELDERBERRY_BRANCHES));
    public static final RegistryObject<Block> ELDERBERRY_FALL_FRUITING_LEAVES = registerBlock("elderberry_fall_fruiting_leaves",
            () -> new ElderberryFallFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.ELDERBERRY_BRANCHES));
    public static final RegistryObject<Block> ELDERBERRY_BRANCHES = registerBlock("elderberry_branches",
            () -> new ElderberryWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.ELDERBERRY_LEAVES));
    public static final RegistryObject<Block> ELDERBERRY_SAPLING = registerBlock("elderberry_sapling",
            ElderberrySapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ELDERBERRY_SAPLING = BLOCKS.register("potted_elderberry_sapling",
            () -> new FlowerPotBlock(FloweringTrees.ELDERBERRY_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// H
    //Hawthorn
    public static final RegistryObject<Block> HAWTHORN_LEAVES = registerBlock("hawthorn_leaves",
            () -> new HawthornLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> HAWTHORN_FRUITING_LEAVES = registerBlock("hawthorn_fruiting_leaves",
            () -> new HawthornFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> HAWTHORN_FLOWERING_LEAVES = registerBlock("hawthorn_flowering_leaves",
            () -> new HawthornFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.HAWTHORN_FRUITING_LEAVES));
    public static final RegistryObject<Block> HAWTHORN_FALL_LEAVES = registerBlock("hawthorn_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.HAWTHORN_LEAVES,
                    FloweringTrees.HAWTHORN_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, false));
    public static final RegistryObject<Block> HAWTHORN_FALL_FRUITING_LEAVES = registerBlock("hawthorn_fall_fruiting_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.HAWTHORN_FRUITING_LEAVES,
                    FloweringTrees.HAWTHORN_FRUITING_BRANCHES,
                    FloweringTrees.HAWTHORN_FALL_LEAVES,
                    ModItems.ROWAN_BERRIES,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, true, false));
    public static final RegistryObject<Block> HAWTHORN_BRANCHES = registerBlock("hawthorn_branches",
            () -> new TemperateDeciduousBlossomingBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.HAWTHORN_FLOWERING_LEAVES,
                    FloweringTrees.HAWTHORN_LEAVES,
                    FloweringTrees.HAWTHORN_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, false));
    public static final RegistryObject<Block> HAWTHORN_FRUITING_BRANCHES = registerBlock("hawthorn_fruiting_branches",
            () -> new TemperateDeciduousBlossomingBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.HAWTHORN_FLOWERING_LEAVES,
                    FloweringTrees.HAWTHORN_LEAVES,
                    FloweringTrees.HAWTHORN_FALL_LEAVES,
                    FloweringTrees.HAWTHORN_BRANCHES,
                    ModItems.HAWTHORN_BERRIES,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, true, true));
    public static final RegistryObject<Block> HAWTHORN_SAPLING = registerBlock("hawthorn_sapling",
            HawthornSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_HAWTHORN_SAPLING = BLOCKS.register("potted_hawthorn_sapling",
            () -> new FlowerPotBlock(FloweringTrees.HAWTHORN_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// I
    //Indian Coral
    public static final RegistryObject<Block> INDIAN_CORAL_LEAVES = registerBlock("indian_coral_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.INDIAN_CORAL_BRANCHES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> INDIAN_CORAL_BRANCHES = registerBlock("indian_coral_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.INDIAN_CORAL_LEAVES,
                    ModBlocks.DEAD_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> INDIAN_CORAL_SAPLING = registerBlock("indian_coral_sapling",
            IndianCoralSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_INDIAN_CORAL_SAPLING = BLOCKS.register("potted_indian_coral_sapling",
            () -> new FlowerPotBlock(FloweringTrees.INDIAN_CORAL_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// O
    //Oleander
    public static final RegistryObject<Block> OLEANDER_DARK_PINK_LEAVES = registerBlock("oleander_dark_pink_leaves",
            () -> new OleanderLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_DARK_PINK_DIEBACK_LEAVES));
    public static final RegistryObject<Block> OLEANDER_DARK_PINK_DIEBACK_LEAVES = registerBlock("oleander_dark_pink_dieback_leaves",
            () -> new OleanderDiebackLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_DARK_PINK_LEAVES));
    public static final RegistryObject<Block> OLEANDER_DARK_PINK_SAPLING = registerBlock("oleander_dark_pink_sapling",
            OleanderDarkPinkSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_OLEANDER_DARK_PINK_SAPLING = BLOCKS.register("potted_oleander_dark_pink_sapling",
            () -> new FlowerPotBlock(FloweringTrees.OLEANDER_DARK_PINK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> OLEANDER_PINK_LEAVES = registerBlock("oleander_pink_leaves",
            () -> new OleanderLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_PINK_DIEBACK_LEAVES));
    public static final RegistryObject<Block> OLEANDER_PINK_DIEBACK_LEAVES = registerBlock("oleander_pink_dieback_leaves",
            () -> new OleanderDiebackLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_PINK_LEAVES));
    public static final RegistryObject<Block> OLEANDER_PINK_SAPLING = registerBlock("oleander_pink_sapling",
            OleanderPinkSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_OLEANDER_PINK_SAPLING = BLOCKS.register("potted_oleander_pink_sapling",
            () -> new FlowerPotBlock(FloweringTrees.OLEANDER_PINK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> OLEANDER_RED_LEAVES = registerBlock("oleander_red_leaves",
            () -> new OleanderLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_RED_DIEBACK_LEAVES));
    public static final RegistryObject<Block> OLEANDER_RED_DIEBACK_LEAVES = registerBlock("oleander_red_dieback_leaves",
            () -> new OleanderDiebackLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_RED_LEAVES));
    public static final RegistryObject<Block> OLEANDER_RED_SAPLING = registerBlock("oleander_red_sapling",
            OleanderRedSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_OLEANDER_RED_SAPLING = BLOCKS.register("potted_oleander_red_sapling",
            () -> new FlowerPotBlock(FloweringTrees.OLEANDER_RED_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> OLEANDER_WHITE_LEAVES = registerBlock("oleander_white_leaves",
            () -> new OleanderLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_WHITE_DIEBACK_LEAVES));
    public static final RegistryObject<Block> OLEANDER_WHITE_DIEBACK_LEAVES = registerBlock("oleander_white_dieback_leaves",
            () -> new OleanderDiebackLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.OLEANDER_WHITE_LEAVES));
    public static final RegistryObject<Block> OLEANDER_WHITE_SAPLING = registerBlock("oleander_white_sapling",
            OleanderWhiteSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_OLEANDER_WHITE_SAPLING = BLOCKS.register("potted_oleander_white_sapling",
            () -> new FlowerPotBlock(FloweringTrees.OLEANDER_WHITE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> YELLOW_OLEANDER_LEAVES = registerBlock("yellow_oleander_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> YELLOW_OLEANDER_SAPLING = registerBlock("yellow_oleander_sapling",
            OleanderYellowSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_YELLOW_OLEANDER_SAPLING = BLOCKS.register("potted_yellow_oleander_sapling",
            () -> new FlowerPotBlock(FloweringTrees.YELLOW_OLEANDER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> ORANGE_OLEANDER_LEAVES = registerBlock("orange_oleander_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> ORANGE_OLEANDER_SAPLING = registerBlock("orange_oleander_sapling",
            OleanderOrangeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ORANGE_OLEANDER_SAPLING = BLOCKS.register("potted_orange_oleander_sapling",
            () -> new FlowerPotBlock(FloweringTrees.ORANGE_OLEANDER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Orchid tree
    public static final RegistryObject<Block> ORCHID_TREE_LEAVES = registerBlock("orchid_tree_leaves",
            () -> new OrchidTreeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> ORCHID_TREE_BRANCHES = registerBlock("orchid_tree_branches",
            () -> new OrchidTreeDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.ORCHID_TREE_FLOWERING_BRANCHES));
    public static final RegistryObject<Block> ORCHID_TREE_FLOWERING_BRANCHES = registerBlock("orchid_tree_flowering_branches",
            () -> new OrchidTreeFloweringBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.ORCHID_TREE_LEAVES));
    public static final RegistryObject<Block> ORCHID_TREE_SAPLING = registerBlock("orchid_tree_sapling",
            OrchidTreeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ORCHID_TREE_SAPLING = BLOCKS.register("potted_orchid_tree_sapling",
            () -> new FlowerPotBlock(FloweringTrees.ORCHID_TREE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// P
    //Plumeria
    public static final RegistryObject<Block> RED_PLUMERIA_LEAVES = registerBlock("plumeria_red_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_PLUMERIA_BRANCHES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> RED_PLUMERIA_BRANCHES = registerBlock("plumeria_red_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.RED_PLUMERIA_LEAVES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> RED_PLUMERIA_SAPLING = registerBlock("plumeria_red_sapling",
            PlumeriaRedSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RED_PLUMERIA_SAPLING = BLOCKS.register("potted_plumeria_red_sapling",
            () -> new FlowerPotBlock(FloweringTrees.RED_PLUMERIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> WHITE_PLUMERIA_LEAVES = registerBlock("plumeria_white_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_PLUMERIA_BRANCHES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> WHITE_PLUMERIA_BRANCHES = registerBlock("plumeria_white_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.WHITE_PLUMERIA_LEAVES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> WHITE_PLUMERIA_SAPLING = registerBlock("plumeria_white_sapling",
            () -> new PlumeriaSapling(new PlumeriaSapling.WhitePlumeriaTree(), AbstractBlock.Properties.create(Material.PLANTS).doesNotBlockMovement().tickRandomly()
                    .zeroHardnessAndResistance().sound(SoundType.PLANT)));
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_PLUMERIA_SAPLING = BLOCKS.register("potted_plumeria_white_sapling",
            () -> new FlowerPotBlock(FloweringTrees.WHITE_PLUMERIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> YELLOW_PLUMERIA_LEAVES = registerBlock("plumeria_yellow_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.YELLOW_PLUMERIA_BRANCHES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> YELLOW_PLUMERIA_BRANCHES = registerBlock("plumeria_yellow_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.YELLOW_PLUMERIA_LEAVES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> YELLOW_PLUMERIA_SAPLING = registerBlock("plumeria_yellow_sapling",
            PlumeriaYellowSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_YELLOW_PLUMERIA_SAPLING = BLOCKS.register("potted_plumeria_yellow_sapling",
            () -> new FlowerPotBlock(FloweringTrees.YELLOW_PLUMERIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> PINK_PLUMERIA_LEAVES = registerBlock("plumeria_pink_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_PLUMERIA_BRANCHES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> PINK_PLUMERIA_BRANCHES = registerBlock("plumeria_pink_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.PINK_PLUMERIA_LEAVES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> PINK_PLUMERIA_SAPLING = registerBlock("plumeria_pink_sapling",
            PlumeriaPinkSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_PLUMERIA_SAPLING = BLOCKS.register("potted_plumeria_pink_sapling",
            () -> new FlowerPotBlock(FloweringTrees.PINK_PLUMERIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    public static final RegistryObject<Block> ORANGE_PLUMERIA_LEAVES = registerBlock("plumeria_orange_leaves",
            () -> new TropicalSubtropicalDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.ORANGE_PLUMERIA_BRANCHES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> ORANGE_PLUMERIA_BRANCHES = registerBlock("plumeria_orange_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.ORANGE_PLUMERIA_LEAVES,
                    ModBlocks.DEAD_PLUMERIA_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> ORANGE_PLUMERIA_SAPLING = registerBlock("plumeria_orange_sapling",
            PlumeriaOrangeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ORANGE_PLUMERIA_SAPLING = BLOCKS.register("potted_plumeria_orange_sapling",
            () -> new FlowerPotBlock(FloweringTrees.ORANGE_PLUMERIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Pohutukawa
    public static final RegistryObject<Block> POHUTUKAWA_LEAVES = registerBlock("pohutukawa_leaves",
            () -> new PohutukawaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.POHUTUKAWA_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> POHUTUKAWA_FLOWERING_LEAVES = registerBlock("pohutukawa_flowering_leaves",
            () -> new PohutukawaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.POHUTUKAWA_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES));
    public static final RegistryObject<Block> POHUTUKAWA_BEARD = registerBlock("pohutukawa_beard",
            () -> new PohutukawaBeardBlock(AbstractBlock.Properties.create(Material.PLANTS, MaterialColor.BROWN)
                    .tickRandomly().hardnessAndResistance(0.4F).notSolid().sound(SoundType.VINE)));
    public static final RegistryObject<Block> POHUTUKAWA_SAPLING = registerBlock("pohutukawa_sapling",
            PohutukawaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_POHUTUKAWA_SAPLING = BLOCKS.register("potted_pohutukawa_sapling",
            () -> new FlowerPotBlock(FloweringTrees.POHUTUKAWA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    ///R
    //Red Kapok
    public static final RegistryObject<Block> RED_KAPOK_LEAVES = registerBlock("red_kapok_leaves",
            () -> new RedKapokLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.RED_KAPOK_BRANCHES));
    public static final RegistryObject<Block> RED_KAPOK_BRANCHES = registerBlock("red_kapok_branches",
            () -> new RedKapokWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.RED_KAPOK_FLOWERING_BRANCHES));
    public static final RegistryObject<Block> RED_KAPOK_FLOWERING_BRANCHES = registerBlock("red_kapok_flowering_branches",
            () -> new RedKapokFloweringBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.RED_KAPOK_FRUITING_LEAVES));
    public static final RegistryObject<Block> RED_KAPOK_FRUITING_LEAVES = registerBlock("red_kapok_fruiting_leaves",
            () -> new RedKapokFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.RED_KAPOK_LEAVES));
    public static final RegistryObject<Block> RED_KAPOK_SAPLING = registerBlock("red_kapok_sapling",
            RedKapokSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RED_KAPOK_SAPLING = BLOCKS.register("potted_red_kapok_sapling",
            () -> new FlowerPotBlock(FloweringTrees.RED_KAPOK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Royal Poinciana
    public static final RegistryObject<Block> ROYAL_POINCIANA_LEAVES = registerBlock("royal_poinciana_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> ROYAL_POINCIANA_SAPLING = registerBlock("royal_poinciana_sapling",
            RoyalPoincianaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ROYAL_POINCIANA_SAPLING = BLOCKS.register("potted_royal_poinciana_sapling",
            () -> new FlowerPotBlock(FloweringTrees.ROYAL_POINCIANA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// S
    //Santa Barbara Ceanothus
    public static final RegistryObject<Block> SANTA_BARBARA_CEANOTHUS_LEAVES = registerBlock("santa_barbara_ceanothus_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SANTA_BARBARA_CEANOTHUS_SAPLING = registerBlock("santa_barbara_ceanothus_sapling",
            CoastLiveOakSapling::new);

    //Sausage Tree
    public static final RegistryObject<Block> SAUSAGE_TREE_LEAVES = registerBlock("sausage_tree_leaves",
            () -> new SausageTreeLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.SAUSAGE_TREE_FLOWERING_LEAVES));
    public static final RegistryObject<Block> SAUSAGE_TREE_FLOWERING_LEAVES = registerBlock("sausage_tree_flowering_leaves",
            () -> new SausageTreeFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.SAUSAGE_TREE_FRUITING_LEAVES));
    public static final RegistryObject<Block> SAUSAGE_TREE_FRUITING_LEAVES = registerBlock("sausage_tree_fruiting_leaves",
            () -> new SausageTreeFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), FloweringTrees.SAUSAGE_TREE_LEAVES));
    public static final RegistryObject<Block> SAUSAGE_TREE_BRANCHES = registerBlock("sausage_tree_branches",
            () -> new TropicalSubtropicalDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    FloweringTrees.SAUSAGE_TREE_LEAVES,
                    ModBlocks.DEAD_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 10,
                    SummerHeat.MILD, SummerHeat.SCORCHING));
    public static final RegistryObject<Block> SAUSAGE_TREE_SAPLING = registerBlock("sausage_tree_sapling",
            SausageTreeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SAUSAGE_TREE_SAPLING = BLOCKS.register("potted_sausage_tree_sapling",
            () -> new FlowerPotBlock(FloweringTrees.SAUSAGE_TREE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Schima
    public static final RegistryObject<Block> SCHIMA_LEAVES = registerBlock("schima_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SCHIMA_SAPLING = registerBlock("schima_sapling",
            SchimaSapling::new);

    //Socotra Desert Rose
    public static final RegistryObject<Block> SOCOTRA_DESERT_ROSE_LEAVES = registerBlock("socotra_desert_rose_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SOCOTRA_DESERT_ROSE_SAPLING = registerBlock("socotra_desert_rose_sapling",
            SocotraDesertRoseSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SOCOTRA_DESERT_ROSE_SAPLING = BLOCKS.register("potted_socotra_desert_rose_sapling",
            () -> new FlowerPotBlock(FloweringTrees.SOCOTRA_DESERT_ROSE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Southern Magnolia
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_LEAVES = registerBlock("southern_magnolia_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_SAPLING = registerBlock("southern_magnolia_sapling",
            SouthernMagnoliaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SOUTHERN_MAGNOLIA_SAPLING = BLOCKS.register("potted_southern_magnolia_sapling",
            () -> new FlowerPotBlock(FloweringTrees.SOUTHERN_MAGNOLIA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// W
    //Winterbark (casca de anta/Drimys brasiliensis/winterii - Megellanic Subpolar Forest, Valdivian Temperate Forest and also to Araucaria Plateau in BrazillianBiomes)
    public static final RegistryObject<Block> WINTERBARK_LEAVES = registerBlock("winterbark_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WINTERBARK_SAPLING = registerBlock("winterbark_sapling",
            SouthernWaxMyrtleSapling::new);


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.FLOWERING)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
