package com.caiocesarmods.caiocesarbiomes.block.TreeClasses;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks.BaldCypressBranches;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks.BaldCypressLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.plants.BaldCypressAerialRoot;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.EvergreenLeaves;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateDeciduousBranches;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateDeciduousFallLeaves;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateDecidous.TemperateDeciduousLeaves;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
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

public class Conifers {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);

    /// A
    //Agathis
    public static final RegistryObject<Block> AGATHIS_LEAVES = registerBlock("agathis_leaves",
            () -> new EvergreenLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f)
                    .tickRandomly().notSolid().sound(SoundType.PLANT),
                    ModBlocks.SCORCHED_CONIFER_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9,
                    SummerHeat.COOLER, SummerHeat.VERY_HOT));
    public static final RegistryObject<Block> AGATHIS_SAPLING = registerBlock("agathis_sapling",
            AgathisSapling::new);

    //Aleppo Pine
    public static final RegistryObject<Block> ALEPPO_PINE_LEAVES = registerBlock("aleppo_pine_leaves",
            () -> new EvergreenLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f)
                    .tickRandomly().notSolid().sound(SoundType.PLANT),
                    ModBlocks.SCORCHED_CONIFER_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 8,
                    SummerHeat.COOLER, SummerHeat.SCORCHING));
    public static final RegistryObject<Block> ALEPPO_PINE_SAPLING = registerBlock("aleppo_pine_sapling",
            AleppoPineSapling::new);

    /// B
    //Bald Cypress
    public static final RegistryObject<Block> BALD_CYPRESS_LEAVES = registerBlock("bald_cypress_leaves",
            () -> new BaldCypressLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Conifers.BALD_CYPRESS_FALL_LEAVES,
                    Conifers.BALD_CYPRESS_BRANCHES,
                    ModBlocks.SCORCHED_CONIFER_LEAVES));
    public static final RegistryObject<Block> BALD_CYPRESS_FALL_LEAVES = registerBlock("bald_cypress_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Conifers.BALD_CYPRESS_LEAVES,
                    Conifers.BALD_CYPRESS_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 3,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> BALD_CYPRESS_BRANCHES = registerBlock("bald_cypress_branches",
            () -> new BaldCypressBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Conifers.BALD_CYPRESS_LEAVES,
                    ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> BALD_CYPRESS_AERIAL_ROOT_LARGE = registerBlock("bald_cypress_aerial_root_large",
            BaldCypressAerialRoot::new);
    public static final RegistryObject<Block> BALD_CYPRESS_AERIAL_ROOT_SMALL = registerBlock("bald_cypress_aerial_root_small",
            BaldCypressAerialRoot::new);
    public static final RegistryObject<Block> BALD_CYPRESS_SAPLING = registerBlock("bald_cypress_sapling",
            BaldCypressSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BALD_CYPRESS_SAPLING = BLOCKS.register("potted_bald_cypress_sapling",
            () -> new FlowerPotBlock(Conifers.BALD_CYPRESS_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Blue Spruce
    public static final RegistryObject<Block> BLUE_SPRUCE_LEAVES = registerBlock("blue_spruce_leaves",
            () -> new EvergreenLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f)
                    .tickRandomly().notSolid().sound(SoundType.PLANT),
                    ModBlocks.SCORCHED_CONIFER_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 8,
                    SummerHeat.TUNDRA_COLD, SummerHeat.WARM));
    public static final RegistryObject<Block> BLUE_SPRUCE_SAPLING = registerBlock("blue_spruce_sapling",
            BlueSpruceSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BLUE_SPRUCE_SAPLING = BLOCKS.register("potted_blue_spruce_sapling",
            () -> new FlowerPotBlock(Conifers.BLUE_SPRUCE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Brutia Pine
    public static final RegistryObject<Block> BRUTIA_PINE_LEAVES = registerBlock("brutia_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BRUTIA_PINE_SAPLING = registerBlock("brutia_pine_sapling",
            BrutiaPineSapling::new);

    //Bunya Pine
    public static final RegistryObject<Block> BUNYA_PINE_LEAVES = registerBlock("bunya_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BUNYA_PINE_SAPLING = registerBlock("bunya_pine_sapling",
            BunyaPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BUNYA_PINE_SAPLING = BLOCKS.register("potted_bunya_pine_sapling",
            () -> new FlowerPotBlock(Conifers.BUNYA_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// C
    //Canary Pine
    public static final RegistryObject<Block> CANARY_PINE_LEAVES = registerBlock("canary_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CANARY_PINE_SAPLING = registerBlock("canary_pine_sapling",
            CanaryPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CANARY_PINE_SAPLING = BLOCKS.register("potted_canary_pine_sapling",
            () -> new FlowerPotBlock(Conifers.CANARY_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    // Common Juniper (taiga biomes)
    public static final RegistryObject<Block> COMMON_JUNIPER_LEAVES = registerBlock("common_juniper_leaves",
            JuniperLeaves::new);
    public static final RegistryObject<Block> COMMON_JUNIPER_SAPLING = registerBlock("common_juniper_sapling",
            CommonJuniperSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_COMMON_JUNIPER_SAPLING = BLOCKS.register("potted_common_juniper_sapling",
            () -> new FlowerPotBlock(Conifers.COMMON_JUNIPER_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Cook Pine
    public static final RegistryObject<Block> COOK_PINE_LEAVES = registerBlock("cook_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> COOK_PINE_SAPLING = registerBlock("cook_pine_sapling",
            CookPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_COOK_PINE_SAPLING = BLOCKS.register("potted_cook_pine_sapling",
            () -> new FlowerPotBlock(Conifers.COOK_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// D
    //Douglas Fir
    public static final RegistryObject<Block> DOUGLAS_FIR_LEAVES = registerBlock("douglas_fir_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> DOUGLAS_FIR_SAPLING = registerBlock("douglas_fir_sapling",
            DouglasFirSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_DOUGLAS_FIR_SAPLING = BLOCKS.register("potted_douglas_fir_sapling",
            () -> new FlowerPotBlock(Conifers.DOUGLAS_FIR_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// H
    //Hoop Pine
    public static final RegistryObject<Block> HOOP_PINE_LEAVES = registerBlock("hoop_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> HOOP_PINE_SAPLING = registerBlock("hoop_pine_sapling",
            HoopPineSapling::new);

    /// I
    //Italian Cypress
    public static final RegistryObject<Block> ITALIAN_CYPRESS_LEAVES = registerBlock("italian_cypress_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> ITALIAN_CYPRESS_SAPLING = registerBlock("italian_cypress_sapling",
            ItalianCypressSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ITALIAN_CYPRESS_SAPLING = BLOCKS.register("potted_italian_cypress_sapling",
            () -> new FlowerPotBlock(Conifers.ITALIAN_CYPRESS_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// J
    //Japanese Pine
    public static final RegistryObject<Block> JAPANESE_PINE_LEAVES = registerBlock("japanese_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> JAPANESE_PINE_SAPLING = registerBlock("japanese_pine_sapling",
            JapanesePineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JAPANESE_PINE_SAPLING = BLOCKS.register("potted_japanese_pine_sapling",
            () -> new FlowerPotBlock(Conifers.JAPANESE_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// L
    //Larch
    public static final RegistryObject<Block> LARCH_LEAVES = registerBlock("larch_leaves",
            () -> new TemperateDeciduousLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Conifers.LARCH_FALL_LEAVES,
                    Conifers.LARCH_BRANCHES,
                    null,
                    null,
                    ModBlocks.SCORCHED_CONIFER_LEAVES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 1,
                    SummerHeat.TUNDRA_COLD, SummerHeat.WARM, false,false));
    public static final RegistryObject<Block> LARCH_FALL_LEAVES = registerBlock("larch_fall_leaves",
            () -> new TemperateDeciduousFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Conifers.LARCH_LEAVES,
                    Conifers.LARCH_BRANCHES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 1,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> LARCH_BRANCHES = registerBlock("larch_branches",
            () -> new TemperateDeciduousBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Conifers.LARCH_LEAVES,
                    Conifers.LARCH_FALL_LEAVES,
                    null,
                    null,
                    ModBlocks.DEAD_BRANCHES,
                    ModBlocks.CHARRED_BRANCHES,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 1,
                    SummerHeat.COOLER, SummerHeat.SCORCHING, false, false));
    public static final RegistryObject<Block> LARCH_SAPLING = registerBlock("larch_sapling",
            LarchSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_LARCH_SAPLING = BLOCKS.register("potted_larch_sapling",
            () -> new FlowerPotBlock(Conifers.LARCH_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Loblolly Pine
    public static final RegistryObject<Block> LOBLOLLY_PINE_LEAVES = registerBlock("loblolly_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> LOBLOLLY_PINE_SAPLING = registerBlock("loblolly_pine_sapling",
            LoblollyPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_LOBLOLLY_PINE_SAPLING = BLOCKS.register("potted_loblolly_pine_sapling",
            () -> new FlowerPotBlock(Conifers.LOBLOLLY_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// M
    //Maritime Pine
    public static final RegistryObject<Block> MARITIME_PINE_LEAVES = registerBlock("maritime_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> MARITIME_PINE_SAPLING = registerBlock("maritime_pine_sapling",
            MaritimePineSapling::new);

    //Masson Pine
    public static final RegistryObject<Block> MASSON_PINE_LEAVES = registerBlock("masson_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> MASSON_PINE_SAPLING = registerBlock("masson_pine_sapling",
            MassonPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MASSON_PINE_SAPLING = BLOCKS.register("potted_masson_pine_sapling",
            () -> new FlowerPotBlock(Conifers.MASSON_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Monkey Puzzle
    public static final RegistryObject<Block> MONKEY_PUZZLE_LEAVES = registerBlock("monkey_puzzle_leaves",
            () -> new MonkeyPuzzleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), ModBlocks.SCORCHED_MONKEY_PUZZLE_LEAVES));
    public static final RegistryObject<Block> MONKEY_PUZZLE_SAPLING = registerBlock("monkey_puzzle_sapling",
            MonkeyPuzzleSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MONKEY_PUZZLE_SAPLING = BLOCKS.register("potted_monkey_puzzle_sapling",
            () -> new FlowerPotBlock(Conifers.MONKEY_PUZZLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Mountain Hemlock
    public static final RegistryObject<Block> MOUNTAIN_HEMLOCK_LEAVES = registerBlock("mountain_hemlock_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> MOUNTAIN_HEMLOCK_SAPLING = registerBlock("mountain_hemlock_sapling",
            MountainHemlockSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MOUNTAIN_HEMLOCK_SAPLING = BLOCKS.register("potted_mountain_hemlock_sapling",
            () -> new FlowerPotBlock(Conifers.MOUNTAIN_HEMLOCK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Mugo Pine
    public static final RegistryObject<Block> MUGO_PINE_LEAVES = registerBlock("mugo_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> MUGO_PINE_SAPLING = registerBlock("mugo_pine_sapling",
            MugoPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MUGO_PINE_SAPLING = BLOCKS.register("potted_mugo_pine_sapling",
            () -> new FlowerPotBlock(Conifers.MUGO_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// N
    //Norfolk Pine
    public static final RegistryObject<Block> NORFOLK_PINE_LEAVES = registerBlock("norfolk_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> NORFOLK_PINE_SAPLING = registerBlock("norfolk_pine_sapling",
            NorfolkPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_NORFOLK_PINE_SAPLING = BLOCKS.register("potted_norfolk_pine_sapling",
            () -> new FlowerPotBlock(Conifers.NORFOLK_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// P
    // Patagonian Cypress
    public static final RegistryObject<Block> PATAGONIAN_CYPRESS_LEAVES = registerBlock("patagonian_cypress_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PATAGONIAN_CYPRESS_SAPLING = registerBlock("patagonian_cypress_sapling",
            PatagonianCypressSapling::new);

    //Pinyon
    public static final RegistryObject<Block> PINYON_LEAVES = registerBlock("pinyon_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PINYON_SAPLING = registerBlock("pinyon_sapling",
            PinyonSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PINYON_SAPLING = BLOCKS.register("potted_pinyon_sapling",
            () -> new FlowerPotBlock(Conifers.PINYON_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Ponderosa Pine
    public static final RegistryObject<Block> PONDEROSA_PINE_LEAVES = registerBlock("ponderosa_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PONDEROSA_PINE_SAPLING = registerBlock("ponderosa_pine_sapling",
            PonderosaPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PONDEROSA_PINE_SAPLING = BLOCKS.register("potted_ponderosa_pine_sapling",
            () -> new FlowerPotBlock(Conifers.PONDEROSA_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// S
    //Slash Pine
    public static final RegistryObject<Block> SLASH_PINE_LEAVES = registerBlock("slash_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SLASH_PINE_SAPLING = registerBlock("slash_pine_sapling",
            SlashPineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SLASH_PINE_SAPLING = BLOCKS.register("potted_slash_pine_sapling",
            () -> new FlowerPotBlock(Conifers.SLASH_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Stone Pine
    public static final RegistryObject<Block> STONE_PINE_LEAVES = registerBlock("stone_pine_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> STONE_PINE_SAPLING = registerBlock("stone_pine_sapling",
            StonePineSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_STONE_PINE_SAPLING = BLOCKS.register("potted_stone_pine_sapling",
            () -> new FlowerPotBlock(Conifers.STONE_PINE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Sub-alpine fir
    public static final RegistryObject<Block> SUBALPINE_FIR_LEAVES = registerBlock("subalpine_fir_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SUBALPINE_FIR_SAPLING = registerBlock("subalpine_fir_sapling",
            SubalpineFirSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SUBALPINE_FIR_SAPLING = BLOCKS.register("potted_subalpine_fir_sapling",
            () -> new FlowerPotBlock(Conifers.SUBALPINE_FIR_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// W
    //Western Hemlock
    public static final RegistryObject<Block> WESTERN_HEMLOCK_LEAVES = registerBlock("western_hemlock_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WESTERN_HEMLOCK_SAPLING = registerBlock("western_hemlock_sapling",
            WesternHemlockSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WESTERN_HEMLOCK_SAPLING = BLOCKS.register("potted_western_hemlock_sapling",
            () -> new FlowerPotBlock(Conifers.WESTERN_HEMLOCK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //White Fir
    public static final RegistryObject<Block> WHITE_FIR_LEAVES = registerBlock("white_fir_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WHITE_FIR_SAPLING = registerBlock("white_fir_sapling",
            WhiteFirSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_FIR_SAPLING = BLOCKS.register("potted_white_fir_sapling",
            () -> new FlowerPotBlock(Conifers.WHITE_FIR_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Yew
    public static final RegistryObject<Block> YEW_LEAVES = registerBlock("yew_leaves",
            () -> new YewLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Conifers.YEW_FRUITING_LEAVES));
    public static final RegistryObject<Block> YEW_FRUITING_LEAVES = registerBlock("yew_fruiting_leaves",
            () -> new YewFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Conifers.YEW_LEAVES));
    public static final RegistryObject<Block> YEW_SAPLING = registerBlock("yew_sapling",
            YewSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_YEW_SAPLING = BLOCKS.register("potted_yew_sapling",
            () -> new FlowerPotBlock(Conifers.YEW_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.CONIFER)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
