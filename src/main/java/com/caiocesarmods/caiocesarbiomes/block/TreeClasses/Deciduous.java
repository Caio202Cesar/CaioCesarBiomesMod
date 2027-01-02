package com.caiocesarmods.caiocesarbiomes.block.TreeClasses;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SocotraCucumberLeavesVineBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BaobabBudBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BaobabFlowerBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BaobabFruitBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BaobabStalkBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks.BeechCooperLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks.BeechFallLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks.JapaneseMapleFallLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks.JapaneseMapleLeaves;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.*;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.SoundType;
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

public class Deciduous {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);

    //Aspen
    public static final RegistryObject<Block> ASPEN_LEAVES = registerBlock("aspen_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ASPEN_FALL_LEAVES,
                    Deciduous.ASPEN_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 1,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> ASPEN_FALL_LEAVES = registerBlock("aspen_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ASPEN_LEAVES,
                    Deciduous.ASPEN_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 1,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> ASPEN_BRANCHES = registerBlock("aspen_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ASPEN_LEAVES,
                    Deciduous.ASPEN_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 1,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> ASPEN_SAPLING = registerBlock("aspen_sapling",
            AspenSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ASPEN_SAPLING = BLOCKS.register("potted_aspen_sapling",
            () -> new FlowerPotBlock(Deciduous.ASPEN_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Baobab
    public static final RegistryObject<Block> BAOBAB_LEAVES = registerBlock("baobab_leaves",
            () -> new BaobabLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BAOBAB_BRANCHES));
    public static final RegistryObject<Block> BAOBAB_BRANCHES = registerBlock("baobab_branches",
            () -> new BaobabBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BAOBAB_LEAVES));
    public static final RegistryObject<Block> BAOBAB_FLOWER = registerBlock("baobab_flower",
            BaobabFlowerBlock::new);
    public static final RegistryObject<Block> BAOBAB_STALK = registerBlock("baobab_stalk",
            BaobabStalkBlock::new);
    public static final RegistryObject<Block> BAOBAB_BUD = registerBlock("baobab_bud",
            BaobabBudBlock::new);
    public static final RegistryObject<Block> BAOBAB_FRUIT = registerBlock("baobab_fruit",
            BaobabFruitBlock::new);
    public static final RegistryObject<Block> BAOBAB_SAPLING = registerBlock("baobab_sapling",
            BaobabSapling::new);

    //Beech
    public static final RegistryObject<Block> BEECH_LEAVES = registerBlock("beech_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BEECH_FALL_LEAVES,
                    Deciduous.BEECH_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> BEECH_FALL_LEAVES = registerBlock("beech_fall_leaves",
            () -> new BeechFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BEECH_BRANCHES,
                    ModBlocks.DEAD_BRANCHES)); //NOT REPLACE!!!!
    public static final RegistryObject<Block> BEECH_BRANCHES = registerBlock("beech_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BEECH_LEAVES,
                    Deciduous.BEECH_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false, false));

    public static final RegistryObject<Block> COOPER_BEECH_LEAVES = registerBlock("beech_cooper_leaves",
            () -> new BeechCooperLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.COOPER_BEECH_FALL_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES)); //NOT REPLACE!!!!
    public static final RegistryObject<Block> COOPER_BEECH_FALL_LEAVES = registerBlock("beech_cooper_fall_leaves",
            () -> new BeechFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.COOPER_BEECH_BRANCHES,
                    ModBlocks.DEAD_BRANCHES)); //NOT REPLACE!!!!
    public static final RegistryObject<Block> COOPER_BEECH_BRANCHES = registerBlock("beech_cooper_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.COOPER_BEECH_LEAVES,
                    Deciduous.COOPER_BEECH_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> BEECH_SAPLING = registerBlock("beech_sapling",
            BeechSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BEECH_SAPLING = BLOCKS.register("potted_beech_sapling",
            () -> new FlowerPotBlock(Deciduous.BEECH_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Black Poplar
    public static final RegistryObject<Block> BLACK_POPLAR_LEAVES = registerBlock("black_poplar_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BLACK_POPLAR_FALL_LEAVES,
                    Deciduous.BLACK_POPLAR_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    //May produce cottons between late-spring and early summer => string source (if female) = class PoplarFruitingLeaves
    public static final RegistryObject<Block> BLACK_POPLAR_FALL_LEAVES = registerBlock("black_poplar_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BLACK_POPLAR_LEAVES,
                    Deciduous.BLACK_POPLAR_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> BLACK_POPLAR_BRANCHES = registerBlock("black_poplar_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.BLACK_POPLAR_LEAVES,
                    Deciduous.BLACK_POPLAR_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> BLACK_POPLAR_SAPLING = registerBlock("black_poplar_sapling",
            BlackPoplarSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BLACK_POPLAR_SAPLING = BLOCKS.register("potted_black_poplar_sapling",
            () -> new FlowerPotBlock(Deciduous.BLACK_POPLAR_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    ///F
    //Fremont Poplar
    public static final RegistryObject<Block> FREMONT_POPLAR_LEAVES = registerBlock("fremont_poplar_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.FREMONT_POPLAR_FALL_LEAVES,
                    Deciduous.FREMONT_POPLAR_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> FREMONT_POPLAR_FALL_LEAVES = registerBlock("fremont_poplar_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.FREMONT_POPLAR_LEAVES,
                    Deciduous.FREMONT_POPLAR_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> FREMONT_POPLAR_BRANCHES = registerBlock("fremont_poplar_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.FREMONT_POPLAR_LEAVES,
                    Deciduous.FREMONT_POPLAR_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> FREMONT_POPLAR_SAPLING = registerBlock("fremont_poplar_sapling",
            FremontPoplarSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_FREMONT_POPLAR_SAPLING = BLOCKS.register("potted_fremont_poplar_sapling",
            () -> new FlowerPotBlock(Deciduous.FREMONT_POPLAR_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    ///G
    //Ginkgo Forest
    public static final RegistryObject<Block> GINKGO_LEAVES = registerBlock("ginkgo_leaves",
            () -> new GinkgoLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.GINKGO_FALL_LEAVES,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING));
    //Only produced by female trees
    public static final RegistryObject<Block> GINKGO_FRUITING_LEAVES = registerBlock("ginkgo_fruiting_leaves",
            () -> new TemperateCropLeavesBlock(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.GINKGO_FALL_FRUITING_LEAVES,
                    ModItems.GINKGO_FRUIT, false));
                    //ModBlocks.SCORCHED_SMALL_BROAD_LEAVES
                    //(world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    //SummerHeat.COOLER, SummerHeat.SCORCHING, false
    public static final RegistryObject<Block> GINKGO_FALL_LEAVES = registerBlock("ginkgo_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.GINKGO_LEAVES,
                    Deciduous.GINKGO_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false,false));
    public static final RegistryObject<Block> GINKGO_FALL_FRUITING_LEAVES = registerBlock("ginkgo_fall_fruiting_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.GINKGO_FRUITING_LEAVES,
                    Deciduous.GINKGO_BRANCHES,
                    Deciduous.GINKGO_FALL_LEAVES,
                    ModItems.GINKGO_FRUIT,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, true,true));
    public static final RegistryObject<Block> GINKGO_BRANCHES = registerBlock("ginkgo_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.GINKGO_LEAVES,
                    Deciduous.GINKGO_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false,false));
    public static final RegistryObject<Block> GINKGO_FRUITING_BRANCHES = registerBlock("ginkgo_fruiting_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.GINKGO_FRUITING_LEAVES,
                    Deciduous.GINKGO_FALL_FRUITING_LEAVES,
                    Deciduous.GINKGO_BRANCHES,
                    ModItems.GINKGO_FRUIT,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false,false));
    public static final RegistryObject<Block> GINKGO_SAPLING = registerBlock("ginkgo_sapling",
            GinkgoSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_GINKGO_SAPLING = BLOCKS.register("potted_ginkgo_sapling",
            () -> new FlowerPotBlock(Deciduous.GINKGO_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// J
    //Japanese Maple
    public static final RegistryObject<Block> JAPANESE_MAPLE_LEAVES = registerBlock("japanese_maple_leaves",
            () -> new JapaneseMapleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.JAPANESE_MAPLE_FALL_LEAVES,
                    ModBlocks.SCORCHED_JAPANESE_MAPLE_LEAVES)); //Leaves need sheltering
    public static final RegistryObject<Block> JAPANESE_MAPLE_FALL_LEAVES = registerBlock("japanese_maple_fall_leaves",
            () -> new JapaneseMapleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.JAPANESE_MAPLE_BRANCHES,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES)); //Ageable
    public static final RegistryObject<Block> JAPANESE_MAPLE_BRANCHES = registerBlock("japanese_maple_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.JAPANESE_MAPLE_LEAVES,
                    Deciduous.JAPANESE_MAPLE_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_UPSIDE_DOWN_BRANCHES,
                    ModBlocks.CHARRED_UPSIDE_DOWN_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.VERY_HOT, false,false));
    public static final RegistryObject<Block> JAPANESE_MAPLE_SAPLING = registerBlock("japanese_maple_sapling",
            JapaneseMapleSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JAPANESE_MAPLE_SAPLING = BLOCKS.register("potted_japanese_maple_sapling",
            () -> new FlowerPotBlock(Deciduous.JAPANESE_MAPLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// L
    //Laurel Oak
    public static final RegistryObject<Block> LAUREL_OAK_LEAVES = registerBlock("laurel_oak_leaves",
            () -> new LaurelOakLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.LAUREL_OAK_FALL_LEAVES));
    public static final RegistryObject<Block> LAUREL_OAK_FALL_LEAVES = registerBlock("laurel_oak_fall_leaves",
            () -> new LaurelOakFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.LAUREL_OAK_BRANCHES));
    public static final RegistryObject<Block> LAUREL_OAK_BRANCHES = registerBlock("laurel_oak_branches",
            () -> new LaurelOakWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.LAUREL_OAK_LEAVES));
    public static final RegistryObject<Block> LAUREL_OAK_SAPLING = registerBlock("laurel_oak_sapling",
            LaurelOakSapling::new); //Hardy from zone 7 to 11

    //Lenga
    public static final RegistryObject<Block> RED_LENGA_LEAVES = registerBlock("lenga_red_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_LENGA_FALL_LEAVES,
                    Deciduous.RED_LENGA_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> RED_LENGA_FALL_LEAVES = registerBlock("lenga_red_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_LENGA_LEAVES,
                    Deciduous.RED_LENGA_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> RED_LENGA_BRANCHES = registerBlock("lenga_red_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_LENGA_LEAVES,
                    Deciduous.RED_LENGA_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> LENGA_RED_SAPLING = registerBlock("lenga_red_sapling",
            LengaRedSapling::new);

    public static final RegistryObject<Block> ORANGE_LENGA_LEAVES = registerBlock("lenga_orange_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ORANGE_LENGA_FALL_LEAVES,
                    Deciduous.ORANGE_LENGA_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> ORANGE_LENGA_FALL_LEAVES = registerBlock("lenga_orange_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ORANGE_LENGA_LEAVES,
                    Deciduous.ORANGE_LENGA_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> ORANGE_LENGA_BRANCHES = registerBlock("lenga_orange_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ORANGE_LENGA_LEAVES,
                    Deciduous.ORANGE_LENGA_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> LENGA_ORANGE_SAPLING = registerBlock("lenga_orange_sapling",
            LengaOrangeSapling::new);

    public static final RegistryObject<Block> YELLOW_LENGA_LEAVES = registerBlock("lenga_yellow_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.YELLOW_LENGA_FALL_LEAVES,
                    Deciduous.YELLOW_LENGA_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> YELLOW_LENGA_FALL_LEAVES = registerBlock("lenga_yellow_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.YELLOW_LENGA_LEAVES,
                    Deciduous.YELLOW_LENGA_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> YELLOW_LENGA_BRANCHES = registerBlock("lenga_yellow_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.YELLOW_LENGA_LEAVES,
                    Deciduous.YELLOW_LENGA_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> LENGA_YELLOW_SAPLING = registerBlock("lenga_yellow_sapling",
            LengaYellowSapling::new);

    //Liquidambar
    public static final RegistryObject<Block> LIQUIDAMBAR_LEAVES = registerBlock("liquidambar_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> LIQUIDAMBAR_SAPLING = registerBlock("liquidambar_sapling",
            LiquidambarSapling::new);

    /// M
    //Mesquite
    public static final RegistryObject<Block> MESQUITE_LEAVES = registerBlock("mesquite_leaves",
            () -> new MesquiteLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.MESQUITE_BRANCHES));
    public static final RegistryObject<Block> MESQUITE_BRANCHES = registerBlock("mesquite_branches",
            () -> new MesquiteWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.MESQUITE_LEAVES));
    public static final RegistryObject<Block> MESQUITE_SAPLING = registerBlock("mesquite_sapling",
            MesquiteSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MESQUITE_SAPLING = BLOCKS.register("potted_mesquite_sapling",
            () -> new FlowerPotBlock(Deciduous.MESQUITE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// N
    //Nothofagus Antarctica
    public static final RegistryObject<Block> NOTHOFAGUS_ANTARCTICA_LEAVES = registerBlock("nothofagus_antarctica_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.NOTHOFAGUS_ANTARCTICA_FALL_LEAVES,
                    Deciduous.NOTHOFAGUS_ANTARCTICA_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_SMALL_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> NOTHOFAGUS_ANTARCTICA_FALL_LEAVES = registerBlock("nothofagus_antarctica_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.NOTHOFAGUS_ANTARCTICA_LEAVES,
                    Deciduous.NOTHOFAGUS_ANTARCTICA_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> NOTHOFAGUS_ANTARCTICA_BRANCHES = registerBlock("nothofagus_antarctica_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.NOTHOFAGUS_ANTARCTICA_LEAVES,
                    Deciduous.NOTHOFAGUS_ANTARCTICA_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 6,
                    SummerHeat.ICY, SummerHeat.HOT, false,false));
    public static final RegistryObject<Block> NOTHOFAGUS_ANTARCTICA_SAPLING = registerBlock("nothofagus_antarctica_sapling",
            NothofagusAntarcticaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_NOTHOFAGUS_ANTARCTICA_SAPLING = BLOCKS.register("potted_nothofagus_antarctica_sapling",
            () -> new FlowerPotBlock(Deciduous.NOTHOFAGUS_ANTARCTICA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// P
    //Pink Ivory
    public static final RegistryObject<Block> PINK_IVORY_LEAVES = registerBlock("pink_ivory_leaves",
            () -> new PinkIvoryLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PINK_IVORY_FALL_LEAVES = registerBlock("pink_ivory_fall_leaves",
            () -> new PinkIvoryFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.PINK_IVORY_BRANCHES));
    public static final RegistryObject<Block> PINK_IVORY_FRUITING_LEAVES = registerBlock("pink_ivory_fruiting_leaves",
            () -> new PinkIvoryFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.PINK_IVORY_LEAVES));
    public static final RegistryObject<Block> PINK_IVORY_BRANCHES = registerBlock("pink_ivory_branches",
            () -> new PinkIvoryDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.PINK_IVORY_LEAVES));
    public static final RegistryObject<Block> PINK_IVORY_SAPLING = registerBlock("pink_ivory_sapling",
            PinkIvorySapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINK_IVORY_SAPLING = BLOCKS.register("potted_pink_ivory_sapling",
            () -> new FlowerPotBlock(Deciduous.PINK_IVORY_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Plane
    public static final RegistryObject<Block> PLANE_LEAVES = registerBlock("plane_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.PLANE_FALL_LEAVES,
                    Deciduous.PLANE_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.UNBEARABLE, false, false));
    public static final RegistryObject<Block> PLANE_FALL_LEAVES = registerBlock("plane_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.PLANE_LEAVES,
                    Deciduous.PLANE_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> PLANE_BRANCHES = registerBlock("plane_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.PLANE_LEAVES,
                    Deciduous.PLANE_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 4,
                    SummerHeat.TUNDRA_COLD, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> PLANE_SAPLING = registerBlock("plane_sapling",
            PlaneSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PLANE_SAPLING = BLOCKS.register("potted_plane_sapling",
            () -> new FlowerPotBlock(Deciduous.PLANE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// R
    //Red Maple
    public static final RegistryObject<Block> RED_MAPLE_LEAVES = registerBlock("red_maple_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_MAPLE_FALL_LEAVES,
                    Deciduous.RED_MAPLE_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                     SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, false));
    public static final RegistryObject<Block> RED_MAPLE_FALL_LEAVES = registerBlock("red_maple_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_MAPLE_LEAVES,
                    Deciduous.RED_MAPLE_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, false));
    public static final RegistryObject<Block> RED_MAPLE_BRANCHES = registerBlock("red_maple_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_MAPLE_LEAVES,
                    Deciduous.RED_MAPLE_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, false));
    public static final RegistryObject<Block> RED_MAPLE_SAPLING = registerBlock("red_maple_sapling",
            RedMapleSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RED_MAPLE_SAPLING = BLOCKS.register("potted_red_maple_sapling",
            () -> new FlowerPotBlock(Deciduous.RED_MAPLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Red Oak
    public static final RegistryObject<Block> RED_OAK_LEAVES = registerBlock("red_oak_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_OAK_FALL_LEAVES,
                    Deciduous.RED_OAK_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, false));
    public static final RegistryObject<Block> RED_OAK_FALL_LEAVES = registerBlock("red_oak_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_OAK_LEAVES,
                    Deciduous.RED_MAPLE_BRANCHES,
                    null,
                    com.caiocesarmods.caioclimates.item.ModItems.DARK_OAK_ACORN,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, true));
    public static final RegistryObject<Block> RED_OAK_BRANCHES = registerBlock("red_oak_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.RED_OAK_LEAVES,
                    Deciduous.RED_OAK_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.TUNDRA_COLD, SummerHeat.VERY_HOT, false, true));
    public static final RegistryObject<Block> RED_OAK_SAPLING = registerBlock("red_oak_sapling",
            RedOakSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RED_OAK_SAPLING = BLOCKS.register("potted_red_oak_sapling",
            () -> new FlowerPotBlock(Deciduous.RED_OAK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Rowan
    public static final RegistryObject<Block> ROWAN_LEAVES = registerBlock("rowan_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ROWAN_FALL_LEAVES,
                    Deciduous.ROWAN_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> ROWAN_FRUITING_LEAVES = registerBlock("rowan_fruiting_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ROWAN_FALL_FRUITING_LEAVES,
                    Deciduous.ROWAN_FRUITING_BRANCHES,
                    Deciduous.ROWAN_LEAVES,
                    ModItems.ROWAN_BERRIES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, true, false));
    public static final RegistryObject<Block> ROWAN_FLOWERING_LEAVES = registerBlock("rowan_flowering_leaves",
            () -> new RowanFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.ROWAN_FRUITING_LEAVES));
    public static final RegistryObject<Block> ROWAN_FALL_LEAVES = registerBlock("rowan_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ROWAN_LEAVES,
                    Deciduous.ROWAN_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> ROWAN_FALL_FRUITING_LEAVES = registerBlock("rowan_fall_fruiting_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ROWAN_FRUITING_LEAVES,
                    Deciduous.ROWAN_FRUITING_BRANCHES,
                    Deciduous.ROWAN_FALL_LEAVES,
                    ModItems.ROWAN_BERRIES,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, true, false));
    public static final RegistryObject<Block> ROWAN_BRANCHES = registerBlock("rowan_branches",
            () -> new TemperateDeciduousBlossomingBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ROWAN_FLOWERING_LEAVES,
                    Deciduous.ROWAN_LEAVES,
                    Deciduous.ROWAN_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, false, false));
    public static final RegistryObject<Block> ROWAN_FRUITING_BRANCHES = registerBlock("rowan_fruiting_branches",
            () -> new TemperateDeciduousBlossomingBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.ROWAN_FLOWERING_LEAVES,
                    Deciduous.ROWAN_FRUITING_LEAVES,
                    Deciduous.ROWAN_FALL_FRUITING_LEAVES,
                    Deciduous.ROWAN_BRANCHES,
                    ModItems.ROWAN_BERRIES,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 2,
                    SummerHeat.TUNDRA_COLD, SummerHeat.HOT, true, true));

    public static final RegistryObject<Block> ROWAN_SAPLING = registerBlock("rowan_sapling",
            RowanSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ROWAN_SAPLING = BLOCKS.register("potted_rowan_sapling",
            () -> new FlowerPotBlock(Deciduous.ROWAN_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// S
    //Scrub Oak
    /*
    public static final RegistryObject<Block> SCRUB_OAK_LEAVES = registerBlock("scrub_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SCRUB_OAK_SAPLING = registerBlock("scrub_oak_sapling",
            ScrubOakSapling::new);*/

    //Socotra Cucumber
    public static final RegistryObject<Block> SOCOTRA_CUCUMBER_LEAVES = registerBlock("socotra_cucumber_leaves",
            () -> new SocotraCucumberLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.SOCOTRA_CUCUMBER_BRANCHES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES,
                    SummerHeat.MILD, SummerHeat.SCORCHING));
    public static final RegistryObject<Block> SOCOTRA_CUCUMBER_LEAVES_VINE = registerBlock("socotra_cucumber_leaves_vine",
            () -> new SocotraCucumberLeavesVineBlock(AbstractBlock.Properties.create(Material.PLANTS, MaterialColor.GREEN_TERRACOTTA).tickRandomly().
                    doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.VINE),
                    SummerHeat.MILD, SummerHeat.SCORCHING));
    public static final RegistryObject<Block> SOCOTRA_CUCUMBER_BRANCHES = registerBlock("socotra_cucumber_branches",
            () -> new SocotraCucumberBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Deciduous.SOCOTRA_CUCUMBER_LEAVES,
                    ModBlocks.DEAD_UPSIDE_DOWN_BRANCHES,
                    SummerHeat.MILD, SummerHeat.SCORCHING));
    public static final RegistryObject<Block> SOCOTRA_CUCUMBER_BRANCHES_VINE = registerBlock("socotra_cucumber_branches_vine",
            () -> new SocotraCucumberBranchesVineBlock(AbstractBlock.Properties.create(Material.PLANTS, MaterialColor.GREEN_TERRACOTTA).tickRandomly().
                    doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.VINE),
                    SummerHeat.MILD, SummerHeat.SCORCHING));
    public static final RegistryObject<Block> SOCOTRA_CUCUMBER_SAPLING = registerBlock("socotra_cucumber_sapling",
            SocotraCucumberSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SOCOTRA_CUCUMBER_SAPLING = BLOCKS.register("potted_socotra_cucumber_sapling",
            () -> new FlowerPotBlock(Deciduous.SOCOTRA_CUCUMBER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// T
    //Teak
    public static final RegistryObject<Block> TEAK_LEAVES = registerBlock("teak_leaves",
            () -> new TeakLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> TEAK_FLOWERING_LEAVES = registerBlock("teak_flowering_leaves",
            () -> new TeakFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEAK_FRUITING_LEAVES));
    public static final RegistryObject<Block> TEAK_FRUITING_LEAVES = registerBlock("teak_fruiting_leaves",
            () -> new TeakFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEAK_FALL_LEAVES));
    public static final RegistryObject<Block> TEAK_FALL_LEAVES = registerBlock("teak_fall_leaves",
            () -> new TeakFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEAK_BRANCHES));
    public static final RegistryObject<Block> TEAK_BRANCHES = registerBlock("teak_branches",
            () -> new TeakDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEAK_LEAVES));
    public static final RegistryObject<Block> TEAK_SAPLING = registerBlock("teak_sapling",
            TeakSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_TEAK_SAPLING = BLOCKS.register("potted_teak_sapling",
            () -> new FlowerPotBlock(Deciduous.TEAK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Terebinth
    public static final RegistryObject<Block> TEREBINTH_LEAVES = registerBlock("terebinth_leaves",
            () -> new TerebinthLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> TEREBINTH_FRUITING_LEAVES = registerBlock("terebinth_fruiting_leaves",
            () -> new TerebinthFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEREBINTH_FALL_LEAVES));
    public static final RegistryObject<Block> TEREBINTH_FALL_LEAVES = registerBlock("terebinth_fall_leaves",
            () -> new TerebinthFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEREBINTH_BRANCHES));
    public static final RegistryObject<Block> TEREBINTH_BRANCHES = registerBlock("terebinth_branches",
            () -> new TerebinthBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEREBINTH_FLOWERING_BRANCHES));
    public static final RegistryObject<Block> TEREBINTH_FLOWERING_BRANCHES = registerBlock("terebinth_flowering_branches",
            () -> new TerebinthFloweringBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TEREBINTH_LEAVES));
    public static final RegistryObject<Block> TEREBINTH_SAPLING = registerBlock("terebinth_sapling",
            TerebinthSapling::new);

    //Tropical Almond
    public static final RegistryObject<Block> TROPICAL_ALMOND_NEW_LEAVES = registerBlock("tropical_almond_new_leaves",
            () -> new TropicalAlmondNewLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TROPICAL_ALMOND_LEAVES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_LEAVES = registerBlock("tropical_almond_leaves",
            () -> new TropicalAlmondLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TROPICAL_ALMOND_FALL_LEAVES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_FALL_LEAVES = registerBlock("tropical_almond_fall_leaves",
            () -> new TropicalAlmondFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TROPICAL_ALMOND_BRANCHES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_BRANCHES = registerBlock("tropical_almond_branches",
            () -> new TropicalAlmondDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.TROPICAL_ALMOND_NEW_LEAVES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_SAPLING = registerBlock("tropical_almond_sapling",
            TropicalAlmondSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_TROPICAL_ALMOND_SAPLING = BLOCKS.register("potted_tropical_almond_sapling",
            () -> new FlowerPotBlock(Deciduous.TROPICAL_ALMOND_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// W
    //Weeping Willow
    public static final RegistryObject<Block> WEEPING_WILLOW_LEAVES = registerBlock("weeping_willow_leaves",
            () -> new WeepingWillowLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.WEEPING_WILLOW_FALL_LEAVES));
    public static final RegistryObject<Block> WEEPING_WILLOW_FALL_LEAVES = registerBlock("weeping_willow_fall_leaves",
            () -> new WeepingWillowFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.WEEPING_WILLOW_BRANCHES));
    public static final RegistryObject<Block> WEEPING_WILLOW_BRANCHES = registerBlock("weeping_willow_branches",
            () -> new WeepingWillowBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Deciduous.WEEPING_WILLOW_LEAVES));
    public static final RegistryObject<Block> WEEPING_WILLOW_SAPLING = registerBlock("weeping_willow_sapling",
            WeepingWillowSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WEEPING_WILLOW_SAPLING = BLOCKS.register("potted_weeping_willow_sapling",
            () -> new FlowerPotBlock(Deciduous.WEEPING_WILLOW_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.DECIDUOUS)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
