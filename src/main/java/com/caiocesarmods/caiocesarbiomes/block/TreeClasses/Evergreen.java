package com.caiocesarmods.caiocesarbiomes.block.TreeClasses;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.FicusRootsPlantBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SpecialLeavesBlocks.TeaLeaves;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.Climate.SummerHeat.SummerHeat;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.EvergreenLeaves;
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

public class Evergreen {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);

    /// B
    //Bambooleaf Oak
    public static final RegistryObject<Block> BAMBOOLEAF_OAK_LEAVES = registerBlock("bambooleaf_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BAMBOOLEAF_OAK_SAPLING = registerBlock("bambooleaf_oak_sapling",
            RingCuppedOakSapling::new);

    /// C
    //California Laurel
    public static final RegistryObject<Block> CALIFORNIA_LAUREL_LEAVES = registerBlock("california_laurel_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CALIFORNIA_LAUREL_SAPLING = registerBlock("california_laurel_sapling",
            CaliforniaLaurelSapling::new);

    //Camphor
    public static final RegistryObject<Block> CAMPHOR_LEAVES = registerBlock("camphor_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CAMPHOR_SAPLING = registerBlock("camphor_sapling",
            CamphorSapling::new);

    //Canary date
    public static final RegistryObject<Block> CANARY_DATE_LEAVES = registerBlock("canary_date_leaves",
            () -> new DateLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f)
                    .tickRandomly().notSolid().sound(SoundType.PLANT)));
    public static final RegistryObject<Block> CANARY_DATE_SAPLING = registerBlock("canary_date_sapling",
            CanaryDateSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CANARY_DATE_SAPLING = BLOCKS.register("potted_canary_date_sapling",
            () -> new FlowerPotBlock(Evergreen.CANARY_DATE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Castanopsis = produces nuts
    public static final RegistryObject<Block> CASTANOPSIS_LEAVES = registerBlock("castanopsis_leaves",
            () -> new CastanopsisLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.CASTANOPSIS_FLOWERING_LEAVES));
    public static final RegistryObject<Block> CASTANOPSIS_FLOWERING_LEAVES = registerBlock("castanopsis_flowering_leaves",
            () -> new CastanopsisFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.CASTANOPSIS_LEAVES));
    public static final RegistryObject<Block> CASTANOPSIS_SAPLING = registerBlock("castanopsis_sapling",
            CastanopsisSapling::new); //Hardy from zone 7 to 10

    //Casuarina
    public static final RegistryObject<Block> CASUARINA_LEAVES = registerBlock("casuarina_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CASUARINA_SAPLING = registerBlock("casuarina_sapling",
            CasuarinaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CASUARINA_SAPLING = BLOCKS.register("potted_casuarina_sapling",
            () -> new FlowerPotBlock(Evergreen.CASUARINA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Cinnamon
    public static final RegistryObject<Block> CINNAMON_LEAVES = registerBlock("cinnamon_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CINNAMON_SAPLING = registerBlock("cinnamon_sapling",
            CinnamonSapling::new);

    //Coast Live Oak
    public static final RegistryObject<Block> COAST_LIVE_OAK_LEAVES = registerBlock("coast_live_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> COAST_LIVE_OAK_SAPLING = registerBlock("coast_live_oak_sapling",
            CoastLiveOakSapling::new);

    //Coihue
    public static final RegistryObject<Block> COIHUE_LEAVES = registerBlock("coihue_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> COIHUE_SAPLING = registerBlock("coihue_sapling",
            CoihueSapling::new);

    //Colihue bamboo
    public static final RegistryObject<Block> COLIHUE_BAMBOO_LEAVES = registerBlock("colihue_bamboo_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> COLIHUE_BAMBOO_SAPLING = registerBlock("colihue_bamboo_sapling",
            ColihueBambooSapling::new);

    //Common Lilly Pilly
    public static final RegistryObject<Block> COMMON_LILLY_PILLY_LEAVES = registerBlock("common_lilly_pilly_leaves",
            () -> new LillyPillyLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.COMMON_LILLY_PILLY_FRUITING_LEAVES));
    public static final RegistryObject<Block> COMMON_LILLY_PILLY_FRUITING_LEAVES = registerBlock("common_lilly_pilly_fruiting_leaves",
            () -> new LillyPillyFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.COMMON_LILLY_PILLY_LEAVES));
    public static final RegistryObject<Block> COMMON_LILLY_PILLY_SAPLING = registerBlock("common_lilly_pilly_sapling",
            CommonLillyPillySapling::new);

    //Cork Oak
    public static final RegistryObject<Block> CORK_OAK_LEAVES = registerBlock("cork_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CORK_OAK_SAPLING = registerBlock("cork_oak_sapling",
            CorkOakSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CORK_OAK_SAPLING = BLOCKS.register("potted_cork_oak_sapling",
            () -> new FlowerPotBlock(Evergreen.CORK_OAK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// D
    //Dragon Blood Tree
    public static final RegistryObject<Block> DRAGON_BLOOD_LEAVES = registerBlock("dragon_blood_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> DRAGON_BLOOD_SAPLING = registerBlock("dragon_blood_sapling",
            DragonBloodSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_DRAGON_BLOOD_SAPLING = BLOCKS.register("potted_dragon_blood_sapling",
            () -> new FlowerPotBlock(Evergreen.DRAGON_BLOOD_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// E
    //Eucalyptus
    public static final RegistryObject<Block> EUCALYPTUS_LEAVES = registerBlock("eucalyptus_leaves",
            EucalyptusLeaves::new);
    public static final RegistryObject<Block> EUCALYPTUS_SAPLING = registerBlock("eucalyptus_sapling",
            EucalyptusSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_EUCALYPTUS_SAPLING = BLOCKS.register("potted_eucalyptus_sapling",
            () -> new FlowerPotBlock(Evergreen.EUCALYPTUS_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// F
    //Faya
    public static final RegistryObject<Block> FAYA_LEAVES = registerBlock("faya_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> FAYA_SAPLING = registerBlock("faya_sapling",
            SouthernWaxMyrtleSapling::new);

    //Ficus roots
    public static final RegistryObject<Block> FICUS_ROOTS_PLANT = registerBlock("ficus_roots_plant",
            () -> new FicusRootsPlantBlock(AbstractBlock.Properties.create(Material.PLANTS, MaterialColor.BROWN).tickRandomly().
                    doesNotBlockMovement().zeroHardnessAndResistance().sound(SoundType.VINE)));

    /// H
    //Henry's Stone Oak
    /*public static final RegistryObject<Block> HENRY_STONE_OAK_LEAVES = registerBlock("henry_stone_oak_leaves",
            () -> new HenryStoneOakLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.HENRY_STONE_OAK_FLOWERING_LEAVES));
    public static final RegistryObject<Block> HENRY_STONE_OAK_FLOWERING_LEAVES = registerBlock("henry_stone_oak_flowering_leaves",
            () -> new HenryStoneOakFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.HENRY_STONE_OAK_LEAVES));
    public static final RegistryObject<Block> HENRY_STONE_OAK_SAPLING = registerBlock("henry_stone_oak_sapling",
            HenryStoneOakSapling::new);*/

    //Holly
    public static final RegistryObject<Block> HOLLY_LEAVES = registerBlock("holly_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> HOLLY_SAPLING = registerBlock("holly_sapling",
            HollySapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_HOLLY_SAPLING = BLOCKS.register("potted_holly_sapling",
            () -> new FlowerPotBlock(Evergreen.HOLLY_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Holm Oak
    public static final RegistryObject<Block> HOLM_OAK_LEAVES = registerBlock("holm_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> HOLM_OAK_SAPLING = registerBlock("holm_oak_sapling",
            HolmOakSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_HOLM_OAK_SAPLING = BLOCKS.register("potted_holm_oak_sapling",
            () -> new FlowerPotBlock(Evergreen.HOLM_OAK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// I
    //Indian laurel
    public static final RegistryObject<Block> INDIAN_LAUREL_LEAVES = registerBlock("indian_laurel_leaves",
            UrostigmaLeaves::new);
    public static final RegistryObject<Block> INDIAN_LAUREL_SAPLING = registerBlock("indian_laurel_sapling",
            IndianLaurelSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_INDIAN_LAUREL_SAPLING = BLOCKS.register("potted_indian_laurel_sapling",
            () -> new FlowerPotBlock(Evergreen.INDIAN_LAUREL_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// J
    //Jackalberry
    public static final RegistryObject<Block> JACKALBERRY_LEAVES = registerBlock("jackalberry_leaves",
            JackalberryLeaves::new);
    public static final RegistryObject<Block> JACKALBERRY_SAPLING = registerBlock("jackalberry_sapling",
            JackalberrySapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_JACKALBERRY_SAPLING = BLOCKS.register("potted_jackalberry_sapling",
            () -> new FlowerPotBlock(Evergreen.JACKALBERRY_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// K
    //Kermes Oak
    public static final RegistryObject<Block> KERMES_OAK_LEAVES = registerBlock("kermes_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> KERMES_OAK_SAPLING = registerBlock("kermes_oak_sapling",
            KermesOakSapling::new);

    /// L
    //Live Oak
    public static final RegistryObject<Block> LIVE_OAK_LEAVES = registerBlock("live_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> LIVE_OAK_SAPLING = registerBlock("live_oak_sapling",
            LiveOakSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_LIVE_OAK_SAPLING = BLOCKS.register("potted_live_oak_sapling",
            () -> new FlowerPotBlock(Evergreen.LIVE_OAK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    public static final RegistryObject<Block> MOSSED_LIVE_OAK_SAPLING = registerBlock("mossed_live_oak_sapling",
            MossedLiveOakSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_MOSSED_LIVE_OAK_SAPLING = BLOCKS.register("potted_mossed_live_oak_sapling",
            () -> new FlowerPotBlock(Evergreen.MOSSED_LIVE_OAK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// M
    //Machillus
    public static final RegistryObject<Block> MACHILLUS_LEAVES = registerBlock("machillus_leaves",
            () -> new MachillusLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Evergreen.MACHILLUS_FLOWERING_LEAVES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> MACHILLUS_FLOWERING_LEAVES = registerBlock("machillus_flowering_leaves",
            () -> new MachillusFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    Evergreen.MACHILLUS_LEAVES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> MACHILLUS_SAPLING = registerBlock("machillus_sapling",
            MachillusSapling::new);

    //Mastic
    public static final RegistryObject<Block> MASTIC_LEAVES = registerBlock("mastic_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> MASTIC_SAPLING = registerBlock("mastic_sapling",
            MasticSapling::new);

    //Mock Privet
    public static final RegistryObject<Block> MOCK_PRIVET_LEAVES = registerBlock("mock_privet_leaves",
            () -> new PrivetLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.MOCK_PRIVET_FLOWERING_LEAVES));
    public static final RegistryObject<Block> MOCK_PRIVET_FLOWERING_LEAVES = registerBlock("mock_privet_flowering_leaves",
            () -> new PrivetLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.MOCK_PRIVET_FRUITING_LEAVES));
    public static final RegistryObject<Block> MOCK_PRIVET_FRUITING_LEAVES = registerBlock("mock_privet_fruiting_leaves",
            () -> new PrivetFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.MOCK_PRIVET_LEAVES));
    public static final RegistryObject<Block> MOCK_PRIVET_SAPLING = registerBlock("mock_privet_sapling",
            MockPrivetSapling::new);

    /// N
    //Narrow Leaved Mock Privet
    public static final RegistryObject<Block> NARROW_LEAVED_MOCK_PRIVET_LEAVES = registerBlock("narrow_leaved_mock_privet_leaves",
            () -> new PrivetLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.NARROW_LEAVED_MOCK_PRIVET_FRUITING_LEAVES));
    public static final RegistryObject<Block> NARROW_LEAVED_MOCK_PRIVET_FRUITING_LEAVES = registerBlock("narrow_leaved_mock_privet_fruiting_leaves",
            () -> new PrivetFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.NARROW_LEAVED_MOCK_PRIVET_LEAVES));
    public static final RegistryObject<Block> NARROW_LEAVED_MOCK_PRIVET_SAPLING = registerBlock("narrow_leaved_mock_privet_sapling",
            NarrowLeavedMockPrivetSapling::new);

    ///O
    //Ocotea
    public static final RegistryObject<Block> OCOTEA_LEAVES = registerBlock("ocotea_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> OCOTEA_SAPLING = registerBlock("ocotea_sapling",
            OcoteaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_OCOTEA_SAPLING = BLOCKS.register("potted_ocotea_sapling",
            () -> new FlowerPotBlock(Evergreen.OCOTEA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// P
    //Phoebe Zhennan (Laurel Jungle Tree)
    public static final RegistryObject<Block> PHOEBE_ZHENNAN_LEAVES = registerBlock("phoebe_zhennan_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> PHOEBE_ZHENNAN_SAPLING = registerBlock("phoebe_zhennan_sapling",
            PhoebeZhennanSapling::new);

    /// R
    //Rainbow Eucalyptus
    public static final RegistryObject<Block> RAINBOW_EUCALYPTUS_LEAVES = registerBlock("rainbow_eucalyptus_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> RAINBOW_EUCALYPTUS_SAPLING = registerBlock("rainbow_eucalyptus_sapling",
            RainbowEucalyptusSapling::new);

    //Redbay
    public static final RegistryObject<Block> REDBAY_LEAVES = registerBlock("redbay_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> REDBAY_SAPLING = registerBlock("redbay_sapling",
            RedbaySapling::new);

    // Ring Cupped Oak
    public static final RegistryObject<Block> RING_CUPPED_OAK_LEAVES = registerBlock("ring_cupped_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> RING_CUPPED_OAK_SAPLING = registerBlock("ring_cupped_oak_sapling",
            RingCuppedOakSapling::new); //Hardy from zone 7 to 9

    //Royal Palm
    public static final RegistryObject<Block> ROYAL_PALM_LEAVES = registerBlock("royal_palm_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> ROYAL_PALM_SAPLING = registerBlock("royal_palm_sapling",
            WaxPalmSapling::new);

    //Rubber tree
    public static final RegistryObject<Block> RUBBER_TREE_LEAVES = registerBlock("rubber_tree_leaves",
            UrostigmaLeaves::new);
    public static final RegistryObject<Block> RUBBER_TREE_SAPLING = registerBlock("rubber_tree_sapling",
            RubberTreeSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_RUBBER_TREE_SAPLING = BLOCKS.register("potted_rubber_tree_sapling",
            () -> new FlowerPotBlock(Evergreen.RUBBER_TREE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Rusty Gum
    public static final RegistryObject<Block> RUSTY_GUM_LEAVES = registerBlock("rusty_gum_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> RUSTY_GUM_SAPLING = registerBlock("rusty_gum_sapling",
            RustyGumSapling::new);

    /// S
    //Sabal
    public static final RegistryObject<Block> SABAL_LEAVES = registerBlock("sabal_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SABAL_SAPLING = registerBlock("sabal_sapling",
            SabalSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SABAL_SAPLING = BLOCKS.register("potted_sabal_sapling",
            () -> new FlowerPotBlock(Evergreen.SABAL_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Sand Laurel Oak
    public static final RegistryObject<Block> SAND_LAUREL_OAK_LEAVES = registerBlock("sand_laurel_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SAND_LAUREL_OAK_SAPLING = registerBlock("sand_laurel_oak_sapling",
            SandLaurelOakSapling::new);

    //Silver Bismarck Palm
    public static final RegistryObject<Block> SILVER_BISMARCK_PALM_LEAVES = registerBlock("silver_bismarck_palm_leaves",
            () -> new EvergreenLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f)
                    .tickRandomly().notSolid().sound(SoundType.PLANT),
                    ModBlocks.SCORCHED_SHORT_PALM_FROND,
                    (world, pos) -> HardinessZones.getZone(world, pos) < 9,
                    SummerHeat.MILD, SummerHeat.SCORCHING));
    public static final RegistryObject<Block> SILVER_BISMARCK_PALM_SAPLING = registerBlock("silver_bismarck_palm_sapling",
            SilverBismarckPalmSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SILVER_BISMARCK_PALM_SAPLING = BLOCKS.register("potted_silver_bismarck_palm_sapling",
            () -> new FlowerPotBlock(Evergreen.SILVER_BISMARCK_PALM_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    
    //Southern Wax Myrtle
    public static final RegistryObject<Block> SOUTHERN_WAX_MYRTLE_LEAVES = registerBlock("southern_wax_myrtle_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SOUTHERN_WAX_MYRTLE_SAPLING = registerBlock("southern_wax_myrtle_sapling",
            SouthernWaxMyrtleSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_SOUTHERN_WAX_MYRTLE_SAPLING = BLOCKS.register("potted_southern_wax_myrtle_sapling",
            () -> new FlowerPotBlock(Evergreen.SOUTHERN_WAX_MYRTLE_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Stone Oak
    public static final RegistryObject<Block> STONE_OAK_LEAVES = registerBlock("stone_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> STONE_OAK_SAPLING = registerBlock("stone_oak_sapling",
            StoneOakSapling::new); //Hardy from zone 7 to 10

    //Swampbay
    public static final RegistryObject<Block> SWAMPBAY_LEAVES = registerBlock("swampbay_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SWAMPBAY_SAPLING = registerBlock("swampbay_sapling",
            SwampbaySapling::new);

    /// T
    //Tea
    public static final RegistryObject<Block> TEA_LEAVES = registerBlock("tea_leaves",
            () -> new TeaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> TEA_SAPLING = registerBlock("tea_sapling",
            TeaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_TEA_SAPLING = BLOCKS.register("potted_tea_sapling",
            () -> new FlowerPotBlock(Evergreen.TEA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// W
    //Wax Leaf Privet
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_LEAVES = registerBlock("wax_leaf_privet_leaves",
            () -> new PrivetLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.WAX_LEAF_PRIVET_FLOWERING_LEAVES));
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_FLOWERING_LEAVES = registerBlock("wax_leaf_privet_flowering_leaves",
            () -> new PrivetFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.WAX_LEAF_PRIVET_FRUITING_LEAVES));
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_FRUITING_LEAVES = registerBlock("wax_leaf_privet_fruiting_leaves",
            () -> new PrivetFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), Evergreen.WAX_LEAF_PRIVET_LEAVES));
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_SAPLING = registerBlock("wax_leaf_privet_sapling",
            WaxLeafPrivetSapling::new);

    //Wax Palm
    public static final RegistryObject<Block> WAX_PALM_LEAVES = registerBlock("wax_palm_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WAX_PALM_SAPLING = registerBlock("wax_palm_sapling",
            WaxPalmSapling::new);

    //Weeping Fig
    public static final RegistryObject<Block> WEEPING_FIG_LEAVES = registerBlock("weeping_fig_leaves",
            UrostigmaLeaves::new);
    public static final RegistryObject<Block> WEEPING_FIG_SAPLING = registerBlock("weeping_fig_sapling",
            WeepingFigSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WEEPING_FIG_SAPLING = BLOCKS.register("potted_weeping_fig_sapling",
            () -> new FlowerPotBlock(Evergreen.WEEPING_FIG_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.EVERGREEN)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
