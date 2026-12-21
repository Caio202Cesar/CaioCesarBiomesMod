package com.caiocesarmods.caiocesarbiomes.block;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.custom.ModStandingSignBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.ModWallSignBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.logs.EucalyptusLog;
import com.caiocesarmods.caiocesarbiomes.block.custom.logs.ModLogs;
import com.caiocesarmods.caiocesarbiomes.block.custom.logs.SuculentTreeLog;
import com.caiocesarmods.caiocesarbiomes.block.custom.plants.ModPlanks;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import net.minecraft.block.*;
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

public class ModWood {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);


    /// ACACIA woodset
    public static final RegistryObject<Block> BLACKWOOD_ACACIA_LOG = registerBlock("blackwood_acacia_log",
            ModLogs::new);
    public static final RegistryObject<Block> BLACKWOOD_ACACIA_WOOD = registerBlock("blackwood_acacia_wood",
            ModLogs::new);

    ///BIRCH woodset
    //Crape Myrtle
    public static final RegistryObject<Block> CRAPE_MYRTLE_LOG = registerBlock("crape_myrtle_log",
            ModLogs::new);
    public static final RegistryObject<Block> CRAPE_MYRTLE_WOOD = registerBlock("crape_myrtle_wood",
            ModLogs::new);
    //Pomegranate
    public static final RegistryObject<Block> POMEGRANATE_LOG = registerBlock("pomegranate_log",
            ModLogs::new);
    public static final RegistryObject<Block> POMEGRANATE_WOOD = registerBlock("pomegranate_wood",
            ModLogs::new);
    //Sweetbay Magnolia
    public static final RegistryObject<Block> SWEETBAY_MAGNOLIA_LOG = registerBlock("sweetbay_magnolia_log",
            ModLogs::new);
    public static final RegistryObject<Block> SWEETBAY_MAGNOLIA_WOOD = registerBlock("sweetbay_magnolia_wood",
            ModLogs::new);
    //Elderberry
    public static final RegistryObject<Block> ELDERBERRY_LOG = registerBlock("elderberry_log",
            ModLogs::new);
    public static final RegistryObject<Block> ELDERBERRY_WOOD = registerBlock("elderberry_wood",
            ModLogs::new);
    //Royal Poinciana
    public static final RegistryObject<Block> ROYAL_POINCIANA_LOG = registerBlock("royal_poinciana_log",
            ModLogs::new);
    public static final RegistryObject<Block> ROYAL_POINCIANA_WOOD = registerBlock("royal_poinciana_wood",
            ModLogs::new);

    /// JUNGLE woodset



    ///Araucaria
    public static final RegistryObject<Block> ARAUCARIA_LOG = registerBlock("araucaria_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_ARAUCARIA_LOG = registerBlock("stripped_araucaria_log",
            ModLogs::new);
    public static final RegistryObject<Block> ARAUCARIA_WOOD = registerBlock("araucaria_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_ARAUCARIA_WOOD = registerBlock("stripped_araucaria_wood",
            ModLogs::new);
    public static final RegistryObject<Block> ARAUCARIA_PLANKS = registerBlock("araucaria_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> ARAUCARIA_SLAB = registerBlock("araucaria_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> ARAUCARIA_STAIRS = registerBlock("araucaria_stairs",
            () -> new StairsBlock(() -> ARAUCARIA_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> ARAUCARIA_FENCE = registerBlock("araucaria_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> ARAUCARIA_FENCE_GATE = registerBlock("araucaria_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Oaks
    //Holm Oak
    public static final RegistryObject<Block> HOLM_OAK_LOG = registerBlock("holm_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> HOLM_OAK_WOOD = registerBlock("holm_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_HOLM_OAK_LOG = registerBlock("stripped_holm_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_HOLM_OAK_WOOD = registerBlock("stripped_holm_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> HOLM_OAK_PLANKS = registerBlock("holm_oak_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> HOLM_OAK_SLAB = registerBlock("holm_oak_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> HOLM_OAK_STAIRS = registerBlock("holm_oak_stairs",
            () -> new StairsBlock(() -> HOLM_OAK_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> HOLM_OAK_FENCE = registerBlock("holm_oak_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> HOLM_OAK_FENCE_GATE = registerBlock("holm_oak_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    //Cork Oak
    public static final RegistryObject<Block> CORK_OAK_LOG = registerBlock("cork_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> CORK_OAK_WOOD = registerBlock("cork_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CORK_OAK_LOG = registerBlock("stripped_cork_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CORK_OAK_WOOD = registerBlock("stripped_cork_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CORK_OAK_PLANKS = registerBlock("cork_oak_planks",
            ModPlanks::new);



    /// Cypress
    public static final RegistryObject<Block> ITALIAN_CYPRESS_LOG = registerBlock("italian_cypress_log",
            ModLogs::new);
    public static final RegistryObject<Block> ITALIAN_CYPRESS_WOOD = registerBlock("italian_cypress_wood",
            ModLogs::new);
    public static final RegistryObject<Block> PATAGONIAN_CYPRESS_LOG = registerBlock("patagonian_cypress_log",
            ModLogs::new);
    public static final RegistryObject<Block> PATAGONIAN_CYPRESS_WOOD = registerBlock("patagonian_cypress_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CYPRESS_LOG = registerBlock("stripped_cypress_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CYPRESS_WOOD = registerBlock("stripped_cypress_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CYPRESS_PLANKS = registerBlock("cypress_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> CYPRESS_SLAB = registerBlock("cypress_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> CYPRESS_STAIRS = registerBlock("cypress_stairs",
            () -> new StairsBlock(() -> CYPRESS_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> CYPRESS_FENCE = registerBlock("cypress_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> CYPRESS_FENCE_GATE = registerBlock("cypress_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Palm woods
    public static final RegistryObject<Block> DATE_LOG = registerBlock("date_log",
            ModLogs::new);
    public static final RegistryObject<Block> DATE_WOOD = registerBlock("date_wood",
            ModLogs::new);
    public static final RegistryObject<Block> BISMARCK_PALM_LOG = registerBlock("bismarck_palm_log",
            ModLogs::new);
    public static final RegistryObject<Block> BISMARCK_PALM_WOOD = registerBlock("bismarck_palm_wood",
            ModLogs::new);
    public static final RegistryObject<Block> COCONUT_LOG = registerBlock("coconut_log",
            ModLogs::new);
    public static final RegistryObject<Block> COCONUT_WOOD = registerBlock("coconut_wood",
            ModLogs::new);
    public static final RegistryObject<Block> OIL_PALM_LOG = registerBlock("oil_palm_log",
            ModLogs::new);
    public static final RegistryObject<Block> OIL_PALM_WOOD = registerBlock("oil_palm_wood",
            ModLogs::new);
    public static final RegistryObject<Block> SABAL_LOG = registerBlock("sabal_log",
            ModLogs::new);
    public static final RegistryObject<Block> SABAL_WOOD = registerBlock("sabal_wood",
            ModLogs::new);
    public static final RegistryObject<Block> ROYAL_PALM_LOG = registerBlock("royal_palm_log",
            ModLogs::new);
    public static final RegistryObject<Block> ROYAL_PALM_WOOD = registerBlock("royal_palm_wood",
            ModLogs::new);
    public static final RegistryObject<Block> WAX_PALM_LOG = registerBlock("wax_palm_log",
            ModLogs::new);
    public static final RegistryObject<Block> WAX_PALM_WOOD = registerBlock("wax_palm_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PALM_LOG = registerBlock("stripped_palm_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PALM_WOOD = registerBlock("stripped_palm_wood",
            ModLogs::new);
    public static final RegistryObject<Block> PALM_PLANKS = registerBlock("palm_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> PALM_SLAB = registerBlock("palm_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PALM_STAIRS = registerBlock("palm_stairs",
            () -> new StairsBlock(() -> PALM_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> PALM_FENCE = registerBlock("palm_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PALM_FENCE_GATE = registerBlock("palm_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Mesquite
    public static final RegistryObject<Block> MESQUITE_LOG = registerBlock("mesquite_log",
            ModLogs::new);
    public static final RegistryObject<Block> MESQUITE_WOOD = registerBlock("mesquite_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MESQUITE_LOG = registerBlock("stripped_mesquite_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MESQUITE_WOOD = registerBlock("stripped_mesquite_wood",
            ModLogs::new);
    public static final RegistryObject<Block> MESQUITE_PLANKS = registerBlock("mesquite_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> MESQUITE_SLAB = registerBlock("mesquite_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MESQUITE_STAIRS = registerBlock("mesquite_stairs",
            () -> new StairsBlock(() -> MESQUITE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> MESQUITE_FENCE = registerBlock("mesquite_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MESQUITE_FENCE_GATE = registerBlock("mesquite_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Southern Magnolia
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_LOG = registerBlock("southern_magnolia_log",
            ModLogs::new);
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_WOOD = registerBlock("southern_magnolia_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_SOUTHERN_MAGNOLIA_LOG = registerBlock("stripped_southern_magnolia_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_SOUTHERN_MAGNOLIA_WOOD = registerBlock("stripped_southern_magnolia_wood",
            ModLogs::new);
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_PLANKS = registerBlock("southern_magnolia_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_SLAB = registerBlock("southern_magnolia_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_STAIRS = registerBlock("southern_magnolia_stairs",
            () -> new StairsBlock(() -> SOUTHERN_MAGNOLIA_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_FENCE = registerBlock("southern_magnolia_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> SOUTHERN_MAGNOLIA_FENCE_GATE = registerBlock("southern_magnolia_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Olive
    public static final RegistryObject<Block> OLIVE_LOG = registerBlock("olive_log",
            ModLogs::new);
    public static final RegistryObject<Block> OLIVE_PLANKS = registerBlock("olive_planks",
            ModPlanks::new);


    /// Lightwood (starfruit, elderberry, privet, ilex, tea, ceanothus, hydrangea, spondias, erythrina)
    //Starfruit
    public static final RegistryObject<Block> STARFRUIT_LOG = registerBlock("starfruit_log",
            ModLogs::new);
    public static final RegistryObject<Block> STARFRUIT_WOOD = registerBlock("starfruit_wood",
            ModLogs::new);
    //Ilex
    public static final RegistryObject<Block> ILEX_LOG = registerBlock("ilex_log",
            ModLogs::new);
    public static final RegistryObject<Block> ILEX_WOOD = registerBlock("ilex_wood",
            ModLogs::new);
    //Tea
    public static final RegistryObject<Block> TEA_LOG = registerBlock("tea_log",
            ModLogs::new);
    public static final RegistryObject<Block> TEA_WOOD = registerBlock("tea_wood",
            ModLogs::new);
    //Privet
    public static final RegistryObject<Block> PRIVET_LOG = registerBlock("privet_log",
            ModLogs::new);
    public static final RegistryObject<Block> PRIVET_WOOD = registerBlock("privet_wood",
            ModLogs::new);
    //Ceanothus
    public static final RegistryObject<Block> CEANOTHUS_LOG = registerBlock("ceanothus_log",
            ModLogs::new);
    public static final RegistryObject<Block> CEANOTHUS_WOOD = registerBlock("ceanothus_wood",
            ModLogs::new);
    //Milkwood (apocynaceae, like oleander, plumaeria, yellow oleander)
    public static final RegistryObject<Block> MILKWOOD_LOG = registerBlock("milkwood_log",
            SuculentTreeLog::new);
    public static final RegistryObject<Block> MILKWOOD_WOOD = registerBlock("milkwood_wood",
            SuculentTreeLog::new);
    //Socotra Desert Rose
    public static final RegistryObject<Block> SOCOTRA_DESERT_ROSE_LOG = registerBlock("socotra_desert_rose_log",
            SuculentTreeLog::new);
    //Erythrina
    public static final RegistryObject<Block> ERYTHRINA_LOG = registerBlock("erythrina_log",
            ModLogs::new);
    public static final RegistryObject<Block> ERYTHRINA_WOOD = registerBlock("erythrina_wood",
            ModLogs::new);
    //Persimmon
    public static final RegistryObject<Block> PERSIMMON_LOG = registerBlock("persimmon_log",
            ModLogs::new);
    public static final RegistryObject<Block> PERSIMMON_WOOD = registerBlock("persimmon_wood",
            ModLogs::new);
    //Coast Cottonwood
    public static final RegistryObject<Block> COAST_COTTONWOOD_LOG = registerBlock("coast_cottonwood_log",
            ModLogs::new);
    public static final RegistryObject<Block> COAST_COTTONWOOD_WOOD = registerBlock("coast_cottonwood_wood",
            ModLogs::new);
    //Jacaranda
    public static final RegistryObject<Block> JACARANDA_LOG = registerBlock("jacaranda_log",
            ModLogs::new);
    public static final RegistryObject<Block> JACARANDA_WOOD = registerBlock("jacaranda_wood",
            ModLogs::new);
    //Hazelnut
    public static final RegistryObject<Block> HAZELNUT_LOG = registerBlock("hazelnut_log",
            ModLogs::new);
    public static final RegistryObject<Block> HAZELNUT_WOOD = registerBlock("hazelnut_wood",
            ModLogs::new);
    //Sausage Tree
    public static final RegistryObject<Block> SAUSAGE_TREE_LOG = registerBlock("sausage_tree_log",
            ModLogs::new);
    public static final RegistryObject<Block> SAUSAGE_TREE_WOOD = registerBlock("sausage_tree_wood",
            ModLogs::new);
    // Bayberry (Myrica/Morella)
    public static final RegistryObject<Block> BAYBERRY_LOG = registerBlock("bayberry_log",
            ModLogs::new);
    public static final RegistryObject<Block> BAYBERRY_WOOD = registerBlock("bayberry_wood",
            ModLogs::new);
    //Fig
    public static final RegistryObject<Block> FIG_LOG = registerBlock("fig_log",
            SuculentTreeLog::new);
    public static final RegistryObject<Block> FIG_WOOD = registerBlock("fig_wood",
            SuculentTreeLog::new);
    //Acerola
    public static final RegistryObject<Block> ACEROLA_LOG = registerBlock("acerola_log",
            ModLogs::new);
    public static final RegistryObject<Block> ACEROLA_WOOD = registerBlock("acerola_wood",
            ModLogs::new);
    //Stripped
    public static final RegistryObject<Block> STRIPPED_LIGHTWOOD_LOG = registerBlock("stripped_lightwood_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LIGHTWOOD_WOOD = registerBlock("stripped_lightwood_wood",
            ModLogs::new);
    public static final RegistryObject<Block> LIGHTWOOD_PLANKS = registerBlock("lightwood_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> LIGHTWOOD_SLAB = registerBlock("lightwood_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIGHTWOOD_STAIRS = registerBlock("lightwood_stairs",
            () -> new StairsBlock(() -> LIGHTWOOD_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> LIGHTWOOD_FENCE = registerBlock("lightwood_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIGHTWOOD_FENCE_GATE = registerBlock("lightwood_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIGHTWOOD_SIGN = BLOCKS.register("lightwood_sign",
            () -> new ModStandingSignBlock(AbstractBlock.Properties.create(Material.WOOD), ModWoodTypes.LIGHTWOOD));
    public static final RegistryObject<Block> LIGHTWOOD_WALL_SIGN = BLOCKS.register("lightwood_wall_sign",
            () -> new ModWallSignBlock(AbstractBlock.Properties.create(Material.WOOD), ModWoodTypes.LIGHTWOOD));

    /// Strawberry Tree
    public static final RegistryObject<Block> STRAWBERRY_TREE_LOG = registerBlock("strawberry_tree_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRAWBERRY_TREE_WOOD = registerBlock("strawberry_tree_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_STRAWBERRY_TREE_LOG = registerBlock("stripped_strawberry_tree_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_STRAWBERRY_TREE_WOOD = registerBlock("stripped_strawberry_tree_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRAWBERRY_TREE_PLANKS = registerBlock("strawberry_tree_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> STRAWBERRY_TREE_SLAB = registerBlock("strawberry_tree_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> STRAWBERRY_TREE_STAIRS = registerBlock("strawberry_tree_stairs",
            () -> new StairsBlock(() -> STRAWBERRY_TREE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> STRAWBERRY_TREE_FENCE = registerBlock("strawberry_tree_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> STRAWBERRY_TREE_FENCE_GATE = registerBlock("strawberry_tree_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Maple
    public static final RegistryObject<Block> MAPLE_LOG = registerBlock("maple_log",
            ModLogs::new);
    public static final RegistryObject<Block> MAPLE_WOOD = registerBlock("maple_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MAPLE_LOG = registerBlock("stripped_maple_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MAPLE_WOOD = registerBlock("stripped_maple_wood",
            ModLogs::new);
    public static final RegistryObject<Block> MAPLE_PLANKS = registerBlock("maple_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> MAPLE_SLAB = registerBlock("maple_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MAPLE_STAIRS = registerBlock("maple_stairs",
            () -> new StairsBlock(() -> MAPLE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> MAPLE_FENCE = registerBlock("maple_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MAPLE_FENCE_GATE = registerBlock("maple_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Mulberry woodset
    public static final RegistryObject<Block> MULBERRY_LOG = registerBlock("mulberry_log",
            ModLogs::new);
    public static final RegistryObject<Block> MULBERRY_WOOD = registerBlock("mulberry_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MULBERRY_LOG = registerBlock("stripped_mulberry_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MULBERRY_WOOD = registerBlock("stripped_mulberry_wood",
            ModLogs::new);
    public static final RegistryObject<Block> MULBERRY_PLANKS = registerBlock("mulberry_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> MULBERRY_SLAB = registerBlock("mulberry_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MULBERRY_STAIRS = registerBlock("mulberry_stairs",
            () -> new StairsBlock(() -> MULBERRY_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> MULBERRY_FENCE = registerBlock("mulberry_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MULBERRY_FENCE_GATE = registerBlock("mulberry_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Tamarind
    public static final RegistryObject<Block> TAMARIND_LOG = registerBlock("tamarind_log",
            ModLogs::new);
    public static final RegistryObject<Block> TAMARIND_WOOD = registerBlock("tamarind_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_TAMARIND_LOG = registerBlock("stripped_tamarind_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_TAMARIND_WOOD = registerBlock("stripped_tamarind_wood",
            ModLogs::new);
    public static final RegistryObject<Block> TAMARIND_PLANKS = registerBlock("tamarind_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> TAMARIND_SLAB = registerBlock("tamarind_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> TAMARIND_STAIRS = registerBlock("tamarind_stairs",
            () -> new StairsBlock(() -> TAMARIND_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> TAMARIND_FENCE = registerBlock("tamarind_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> TAMARIND_FENCE_GATE = registerBlock("tamarind_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Prunus
    public static final RegistryObject<Block> PRUNUS_LOG = registerBlock("prunus_log",
            ModLogs::new);
    public static final RegistryObject<Block> PRUNUS_PLANKS = registerBlock("prunus_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> PRUNUS_SLAB = registerBlock("prunus_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PRUNUS_STAIRS = registerBlock("prunus_stairs",
            () -> new StairsBlock(() -> PRUNUS_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> PRUNUS_FENCE = registerBlock("prunus_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PRUNUS_FENCE_GATE = registerBlock("prunus_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Casuarina
    public static final RegistryObject<Block> CASUARINA_LOG = registerBlock("casuarina_log",
            ModLogs::new);
    public static final RegistryObject<Block> CASUARINA_WOOD = registerBlock("casuarina_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CASUARINA_LOG = registerBlock("stripped_casuarina_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CASUARINA_WOOD = registerBlock("stripped_casuarina_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CASUARINA_PLANKS = registerBlock("casuarina_planks",
            ModPlanks::new);


    /// Nothofagus
    public static final RegistryObject<Block> NOTHOFAGUS_LOG = registerBlock("nothofagus_log",
            ModLogs::new);
    public static final RegistryObject<Block> NOTHOFAGUS_PLANKS = registerBlock("nothofagus_planks",
            ModPlanks::new);


    /// Citrus
    public static final RegistryObject<Block> CITRUS_LOG = registerBlock("citrus_log",
            ModLogs::new);
    public static final RegistryObject<Block> CITRUS_WOOD = registerBlock("citrus_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CITRUS_LOG = registerBlock("stripped_citrus_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CITRUS_WOOD = registerBlock("stripped_citrus_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CITRUS_PLANKS = registerBlock("citrus_planks",
            ModPlanks::new);


    /// Cottonwood (https://www.theeyrye.com/populus.html)
    public static final RegistryObject<Block> COTTONWOOD_LOG = registerBlock("cottonwood_log",
            ModLogs::new);
    public static final RegistryObject<Block> COTTONWOOD_WOOD = registerBlock("cottonwood_wood",
            ModLogs::new);
    public static final RegistryObject<Block> ASPEN_LOG = registerBlock("aspen_log",
            ModLogs::new);
    public static final RegistryObject<Block> ASPEN_WOOD = registerBlock("aspen_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_COTTONWOOD_LOG = registerBlock("stripped_cottonwood_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_COTTONWOOD_WOOD = registerBlock("stripped_cottonwood_wood",
            ModLogs::new);
    public static final RegistryObject<Block> COTTONWOOD_PLANKS = registerBlock("cottonwood_planks",
            ModPlanks::new);


    /// Beech
    public static final RegistryObject<Block> BEECH_LOG = registerBlock("beech_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BEECH_LOG = registerBlock("stripped_beech_log",
            ModLogs::new);
    public static final RegistryObject<Block> BEECH_WOOD = registerBlock("beech_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BEECH_WOOD = registerBlock("stripped_beech_wood",
            ModLogs::new);
    public static final RegistryObject<Block> BEECH_PLANKS = registerBlock("beech_planks",
            ModPlanks::new);


    /// Hemlock
    public static final RegistryObject<Block> HEMLOCK_LOG = registerBlock("hemlock_log",
            ModLogs::new);
    public static final RegistryObject<Block> HEMLOCK_PLANKS = registerBlock("hemlock_planks",
            ModPlanks::new);


    /// Yew
    public static final RegistryObject<Block> YEW_LOG = registerBlock("yew_log",
            ModLogs::new);
    public static final RegistryObject<Block> YEW_PLANKS = registerBlock("yew_planks",
            ModPlanks::new);


    /// Sweet Chestnut
    public static final RegistryObject<Block> SWEET_CHESTNUT_LOG = registerBlock("sweet_chestnut_log",
            ModLogs::new);
    public static final RegistryObject<Block> SWEET_CHESTNUT_PLANKS = registerBlock("sweet_chestnut_planks",
            ModPlanks::new);


    /// Carob
    public static final RegistryObject<Block> CAROB_LOG = registerBlock("carob_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CAROB_LOG = registerBlock("stripped_carob_log",
            ModLogs::new);
    public static final RegistryObject<Block> CAROB_WOOD = registerBlock("carob_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CAROB_WOOD = registerBlock("stripped_carob_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CAROB_PLANKS = registerBlock("carob_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> CAROB_SLAB = registerBlock("carob_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> CAROB_STAIRS = registerBlock("carob_stairs",
            () -> new StairsBlock(() -> CAROB_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> CAROB_FENCE = registerBlock("carob_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> CAROB_FENCE_GATE = registerBlock("carob_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));




    public static final RegistryObject<Block> FIR_LOG = registerBlock("fir_log",
            ModLogs::new);




    public static final RegistryObject<Block> GINKGO_LOG = registerBlock("ginkgo_log",
            ModLogs::new);



    public static final RegistryObject<Block> SOCOTRA_CUCUMBER_LOG = registerBlock("socotra_cucumber_log",
            SuculentTreeLog::new);



    public static final RegistryObject<Block> LARCH_LOG = registerBlock("larch_log",
            ModLogs::new);
    public static final RegistryObject<Block> LARCH_PLANKS = registerBlock("larch_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> MANGO_LOG = registerBlock("mango_log",
            ModLogs::new);
    public static final RegistryObject<Block> MANGO_PLANKS = registerBlock("mango_planks",
            ModPlanks::new);


    /// Marula
    public static final RegistryObject<Block> MARULA_LOG = registerBlock("marula_log",
            ModLogs::new);
    public static final RegistryObject<Block> MARULA_PLANKS = registerBlock("marula_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> JUNIPER_LOG = registerBlock("juniper_log",
            ModLogs::new);
    public static final RegistryObject<Block> JUNIPER_PLANKS = registerBlock("juniper_planks",
            ModPlanks::new);

    ///
    public static final RegistryObject<Block> DOUGLAS_FIR_LOG = registerBlock("douglas_fir_log",
            ModLogs::new);
    public static final RegistryObject<Block> DOUGLAS_FIR_PLANKS = registerBlock("douglas_fir_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> WALNUT_LOG = registerBlock("walnut_log",
            ModLogs::new);
    public static final RegistryObject<Block> WALNUT_PLANKS = registerBlock("walnut_planks",
            ModPlanks::new);


    //public static final RegistryObject<Block> BLACK_WALNUT_LOG = registerBlock("black_walnut_log", ModLogs::new);
    public static final RegistryObject<Block> BLACK_WALNUT_PLANKS = registerBlock("black_walnut_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> STRIPPED_BLACK_WALNUT_LOG = registerBlock("stripped_black_walnut_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BLACK_WALNUT_WOOD = registerBlock("stripped_black_walnut_wood",
            ModLogs::new);
    public static final RegistryObject<Block> BLACK_WALNUT_SLAB = registerBlock("black_walnut_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BLACK_WALNUT_STAIRS = registerBlock("black_walnut_stairs",
            () -> new StairsBlock(() -> BLACK_WALNUT_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> BLACK_WALNUT_FENCE = registerBlock("black_walnut_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BLACK_WALNUT_FENCE_GATE = registerBlock("black_walnut_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    ///Pecan
    public static final RegistryObject<Block> PECAN_LOG = registerBlock("pecan_log",
            ModLogs::new);
    public static final RegistryObject<Block> PECAN_PLANKS = registerBlock("pecan_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> DRAGON_BLOOD_LOG = registerBlock("dragon_blood_log",
            SuculentTreeLog::new);


    /// Live Oak
    public static final RegistryObject<Block> LIVE_OAK_LOG = registerBlock("live_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> LIVE_OAK_WOOD = registerBlock("live_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LIVE_OAK_LOG = registerBlock("stripped_live_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LIVE_OAK_WOOD = registerBlock("stripped_live_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> LIVE_OAK_PLANKS = registerBlock("lie_oak_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> COAST_LIVE_OAK_LOG = registerBlock("coast_live_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> COAST_LIVE_OAK_WOOD = registerBlock("coast_live_oak_wood",
            ModLogs::new);

    ///Bald Cypress
    public static final RegistryObject<Block> BALD_CYPRESS_LOG = registerBlock("bald_cypress_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BALD_CYPRESS_LOG = registerBlock("stripped_bald_cypress_log",
            ModLogs::new);
    public static final RegistryObject<Block> BALD_CYPRESS_WOOD = registerBlock("bald_cypress_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BALD_CYPRESS_WOOD = registerBlock("stripped_bald_cypress_wood",
            ModLogs::new);
    public static final RegistryObject<Block> BALD_CYPRESS_PLANKS = registerBlock("bald_cypress_planks",
            ModPlanks::new);


    /// Plane
    public static final RegistryObject<Block> PLANE_LOG = registerBlock("plane_log",
            ModLogs::new);
    public static final RegistryObject<Block> PLANE_PLANKS = registerBlock("plane_planks",
            ModPlanks::new);


    /// Pistachio
    public static final RegistryObject<Block> PISTACHIO_LOG = registerBlock("pistachio_log",
            ModLogs::new);
    public static final RegistryObject<Block> PISTACHIO_PLANKS = registerBlock("pistachio_planks",
            ModPlanks::new);


    ///JUNGLE woodset
    //Orchid Tree
    public static final RegistryObject<Block> ORCHID_TREE_LOG = registerBlock("orchid_tree_log",
            ModLogs::new);
    public static final RegistryObject<Block> ORCHID_TREE_WOOD = registerBlock("orchid_tree_wood",
            ModLogs::new);


    /// Pink Ivory
    public static final RegistryObject<Block> PINK_IVORY_LOG = registerBlock("pink_ivory_log",
            ModLogs::new);
    public static final RegistryObject<Block> PINK_IVORY_PLANKS = registerBlock("pink_ivory_planks",
            ModPlanks::new);





    /// Lychee
    public static final RegistryObject<Block> LYCHEE_LOG = registerBlock("lychee_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LYCHEE_LOG = registerBlock("stripped_lychee_log",
            ModLogs::new);
    public static final RegistryObject<Block> LYCHEE_WOOD = registerBlock("lychee_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LYCHEE_WOOD = registerBlock("stripped_lychee_wood",
            ModLogs::new);
    public static final RegistryObject<Block> LYCHEE_PLANKS = registerBlock("lychee_planks",
            ModPlanks::new);



    public static final RegistryObject<Block> COLIHUE_BAMBOO_BLOCK = registerBlock("colihue_bamboo_block",
            ModLogs::new);



    public static final RegistryObject<Block> RING_CUPPED_OAK_LOG = registerBlock("ring_cupped_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> RING_CUPPED_OAK_WOOD = registerBlock("ring_cupped_oak_wood",
            ModLogs::new);

    /// Tropical Almond
    public static final RegistryObject<Block> TROPICAL_ALMOND_LOG = registerBlock("tropical_almond_log",
            ModLogs::new);

    /// Stone Oak
    public static final RegistryObject<Block> STONE_OAK_LOG = registerBlock("stone_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STONE_OAK_WOOD = registerBlock("stone_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_STONE_OAK_LOG = registerBlock("stripped_stone_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_STONE_OAK_WOOD = registerBlock("stripped_stone_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STONE_OAK_PLANKS = registerBlock("stone_oak_planks",
            ModPlanks::new);

    /// Castanopsis
    public static final RegistryObject<Block> CASTANOPSIS_LOG = registerBlock("castanopsis_log",
            ModLogs::new);
    public static final RegistryObject<Block> CASTANOPSIS_WOOD = registerBlock("castanopsis_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CASTANOPSIS_LOG = registerBlock("stripped_castanopsis_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CASTANOPSIS_WOOD = registerBlock("stripped_castanopsis_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CASTANOPSIS_PLANKS = registerBlock("castanopsis_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> ANNONA_LOG = registerBlock("annona_log",
            ModLogs::new);


    ///Baobab
    public static final RegistryObject<Block> BAOBAB_LOG = registerBlock("baobab_log",
            SuculentTreeLog::new);
    public static final RegistryObject<Block> BAOBAB_WOOD = registerBlock("baobab_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BAOBAB_LOG = registerBlock("stripped_baobab_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BAOBAB_WOOD = registerBlock("stripped_baobab_wood",
            ModLogs::new);
    public static final RegistryObject<Block> BAOBAB_PLANKS = registerBlock("baobab_planks",
            ModPlanks::new);

    ///Champak
    public static final RegistryObject<Block> CHAMPAK_LOG = registerBlock("champak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CHAMPAK_LOG = registerBlock("stripped_champak_log",
            ModLogs::new);
    public static final RegistryObject<Block> CHAMPAK_WOOD = registerBlock("champak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CHAMPAK_WOOD = registerBlock("stripped_champak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CHAMPAK_PLANKS = registerBlock("champak_planks",
            ModPlanks::new);

    ///Agathis
    public static final RegistryObject<Block> AGATHIS_LOG = registerBlock("agathis_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_AGATHIS_LOG = registerBlock("stripped_agathis_log",
            ModLogs::new);
    public static final RegistryObject<Block> AGATHIS_WOOD = registerBlock("agathis_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_AGATHIS_WOOD = registerBlock("stripped_agathis_wood",
            ModLogs::new);
    public static final RegistryObject<Block> AGATHIS_PLANKS = registerBlock("agathis_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> BAMBOOLEAF_OAK_LOG = registerBlock("bambooleaf_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> BAMBOOLEAF_OAK_WOOD = registerBlock("bambooleaf_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BAMBOOLEAF_OAK_LOG = registerBlock("stripped_bambooleaf_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_BAMBOOLEAF_OAK_WOOD = registerBlock("stripped_bambooleaf_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> BAMBOOLEAF_OAK_PLANKS = registerBlock("bambooleaf_oak_planks",
            ModPlanks::new);


    public static final RegistryObject<Block> LAUREL_OAK_LOG = registerBlock("laurel_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LAUREL_OAK_LOG = registerBlock("stripped_laurel_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> LAUREL_OAK_WOOD = registerBlock("laurel_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LAUREL_OAK_WOOD = registerBlock("stripped_laurel_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> SAND_LAUREL_OAK_LOG = registerBlock("sand_laurel_oak_log",
            ModLogs::new);
    public static final RegistryObject<Block> SAND_LAUREL_OAK_WOOD = registerBlock("sand_laurel_oak_wood",
            ModLogs::new);
    public static final RegistryObject<Block> LAUREL_OAK_PLANKS = registerBlock("laurel_oak_planks",
            ModPlanks::new);


    /// Podocarpus
    public static final RegistryObject<Block> PODOCARPUS_LOG = registerBlock("podocarpus_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PODOCARPUS_LOG = registerBlock("stripped_podocarpus_log",
            ModLogs::new);
    public static final RegistryObject<Block> PODOCARPUS_WOOD = registerBlock("podocarpus_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PODOCARPUS_WOOD = registerBlock("stripped_podocarpus_wood",
            ModLogs::new);
    public static final RegistryObject<Block> PODOCARPUS_PLANKS = registerBlock("podocarpus_planks",
            ModPlanks::new);


    ///Liquidambar
    public static final RegistryObject<Block> LIQUIDAMBAR_LOG = registerBlock("liquidambar_log",
            ModLogs::new);
    public static final RegistryObject<Block> LIQUIDAMBAR_WOOD = registerBlock("liquidambar_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LIQUIDAMBAR_LOG = registerBlock("stripped_liquidambar_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LIQUIDAMBAR_WOOD = registerBlock("stripped_liquidambar_wood",
            ModLogs::new);
    public static final RegistryObject<Block> LIQUIDAMBAR_PLANKS = registerBlock("liquidambar_planks",
            ModPlanks::new);


    ///Laurel
    public static final RegistryObject<Block> LAUREL_LOG = registerBlock("laurel_log",
            ModLogs::new);
    public static final RegistryObject<Block> LAUREL_WOOD = registerBlock("laurel_wood",
            ModLogs::new);
    //Cinnamon
    public static final RegistryObject<Block> CINNAMON_LOG = registerBlock("cinnamon_log",
            ModLogs::new);
    public static final RegistryObject<Block> CINNAMON_WOOD = registerBlock("cinnamon_wood",
            ModLogs::new);
    //Teak
    public static final RegistryObject<Block> TEAK_LOG = registerBlock("teak_log",
            ModLogs::new);
    public static final RegistryObject<Block> TEAK_WOOD = registerBlock("teak_wood",
            ModLogs::new);
    //Stripped
    public static final RegistryObject<Block> STRIPPED_LAUREL_LOG = registerBlock("stripped_laurel_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_LAUREL_WOOD = registerBlock("stripped_laurel_wood",
            ModLogs::new);
    public static final RegistryObject<Block> LAUREL_PLANKS = registerBlock("laurel_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> LAUREL_SLAB = registerBlock("laurel_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LAUREL_STAIRS = registerBlock("laurel_stairs",
            () -> new StairsBlock(() -> LAUREL_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> LAUREL_FENCE = registerBlock("laurel_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LAUREL_FENCE_GATE = registerBlock("laurel_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Camphor (laurel wood with special properties of repeling creepers)
    public static final RegistryObject<Block> CAMPHOR_LOG = registerBlock("camphor_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CAMPHOR_LOG = registerBlock("stripped_camphor_log",
            ModLogs::new);
    public static final RegistryObject<Block> CAMPHOR_WOOD = registerBlock("camphor_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_CAMPHOR_WOOD = registerBlock("stripped_camphor_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CAMPHOR_PLANKS = registerBlock("camphor_planks",
            ModLogs::new);


    ///Willow
    public static final RegistryObject<Block> WILLOW_LOG = registerBlock("willow_log",
            ModLogs::new);
    public static final RegistryObject<Block> WILLOW_WOOD = registerBlock("willow_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_WILLOW_LOG = registerBlock("stripped_willow_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_WILLOW_WOOD = registerBlock("stripped_willow_wood",
            ModLogs::new);
    public static final RegistryObject<Block> WILLOW_PLANKS = registerBlock("willow_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> WILLOW_SLAB = registerBlock("willow_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> WILLOW_STAIRS = registerBlock("willow_stairs",
            () -> new StairsBlock(() -> WILLOW_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> WILLOW_FENCE = registerBlock("willow_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> WILLOW_FENCE_GATE = registerBlock("willow_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Myrtaceae
    public static final RegistryObject<Block> MYRTACEAE_LOG = registerBlock("myrtaceae_log",
            ModLogs::new);
    public static final RegistryObject<Block> MYRTACEAE_WOOD = registerBlock("myrtaceae_wood",
            ModLogs::new);
    public static final RegistryObject<Block> BOTTLEBRUSH_LOG = registerBlock("bottlebrush_log",
            ModLogs::new); //Pohutukawa, callistemon, melaleuca (except for broad-leaf parperbark)
    public static final RegistryObject<Block> BOTTLEBRUSH_WOOD = registerBlock("bottlebrush_wood",
            ModLogs::new);
    //Former "eucalyptus log", renamed to "parperbark log" to include also melaleuca/myrtaceae species, like broad-leaf parperbark.
    public static final RegistryObject<Block> PAPERBARK_LOG = registerBlock("paperbark_log",
            EucalyptusLog::new);
    public static final RegistryObject<Block> PAPERBARK_WOOD = registerBlock("paperbark_wood",
            EucalyptusLog::new);
    public static final RegistryObject<Block> RUSTY_GUM_LOG = registerBlock("rusty_gum_log",
            EucalyptusLog::new);
    public static final RegistryObject<Block> RUSTY_GUM_WOOD = registerBlock("rusty_gum_wood",
            EucalyptusLog::new);
    public static final RegistryObject<Block> RAINBOW_EUCALYPTUS_LOG = registerBlock("rainbow_eucalyptus_log",
            EucalyptusLog::new);
    public static final RegistryObject<Block> RAINBOW_EUCALYPTUS_WOOD = registerBlock("rainbow_eucalyptus_wood",
            EucalyptusLog::new);
    public static final RegistryObject<Block> STRIPPED_MYRTACEAE_LOG = registerBlock("stripped_myrtaceae_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_MYRTACEAE_WOOD = registerBlock("stripped_myrtaceae_wood",
            ModLogs::new);
    public static final RegistryObject<Block> MYRTACEAE_PLANKS = registerBlock("myrtaceae_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> MYRTACEAE_SLAB = registerBlock("myrtaceae_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MYRTACEAE_STAIRS = registerBlock("myrtaceae_stairs",
            () -> new StairsBlock(() -> MYRTACEAE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> MYRTACEAE_FENCE = registerBlock("myrtaceae_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MYRTACEAE_FENCE_GATE = registerBlock("myrtaceae_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Sorbus
    public static final RegistryObject<Block> SORBUS_LOG = registerBlock("sorbus_log",
            ModLogs::new);
    public static final RegistryObject<Block> SORBUS_WOOD = registerBlock("sorbus_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_SORBUS_LOG = registerBlock("stripped_sorbus_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_SORBUS_WOOD = registerBlock("stripped_sorbus_wood",
            ModLogs::new);
    public static final RegistryObject<Block> SORBUS_PLANKS = registerBlock("sorbus_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> SORBUS_SLAB = registerBlock("sorbus_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> SORBUS_STAIRS = registerBlock("sorbus_stairs",
            () -> new StairsBlock(() -> SORBUS_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> SORBUS_FENCE = registerBlock("sorbus_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> SORBUS_FENCE_GATE = registerBlock("sorbus_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Pine (Pinus)
    public static final RegistryObject<Block> CANARY_PINE_LOG = registerBlock("canary_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> CANARY_PINE_WOOD = registerBlock("canary_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> CHINESE_RED_PINE_LOG = registerBlock("chinese_red_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> CHINESE_RED_PINE_WOOD = registerBlock("chinese_red_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> PINYON_LOG = registerBlock("pinyon_log",
            ModLogs::new);
    public static final RegistryObject<Block> PINYON_WOOD = registerBlock("pinyon_wood",
            ModLogs::new);
    public static final RegistryObject<Block> JAPANESE_PINE_LOG = registerBlock("japanese_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> JAPANESE_PINE_WOOD = registerBlock("japanese_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> MEDITERRANEAN_PINE_LOG = registerBlock("mediterranean_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> MEDITERRANEAN_PINE_WOOD = registerBlock("mediterranean_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> YELLOW_PINE_LOG = registerBlock("yellow_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> YELLOW_PINE_WOOD = registerBlock("yellow_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> MUGO_PINE_LOG = registerBlock("mugo_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> MUGO_PINE_WOOD = registerBlock("mugo_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> PONDEROSA_PINE_LOG = registerBlock("ponderosa_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> PONDEROSA_PINE_WOOD = registerBlock("ponderosa_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PINE_LOG = registerBlock("stripped_pine_log",
            ModLogs::new);
    public static final RegistryObject<Block> STRIPPED_PINE_WOOD = registerBlock("stripped_pine_wood",
            ModLogs::new);
    public static final RegistryObject<Block> PINE_PLANKS = registerBlock("pine_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> PINE_SLAB = registerBlock("pine_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PINE_STAIRS = registerBlock("pine_stairs",
            () -> new StairsBlock(() -> PINE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> PINE_FENCE = registerBlock("pine_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PINE_FENCE_GATE = registerBlock("pine_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    /// Colored planks
    //White
    public static final RegistryObject<Block> WHITE_PLANKS = registerBlock("white_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> WHITE_SLAB = registerBlock("white_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> WHITE_STAIRS = registerBlock("white_stairs",
            () -> new StairsBlock(() -> WHITE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> WHITE_FENCE = registerBlock("white_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> WHITE_FENCE_GATE = registerBlock("white_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Light Gray
    public static final RegistryObject<Block> LIGHT_GRAY_PLANKS = registerBlock("light_gray_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> LIGHT_GRAY_SLAB = registerBlock("light_gray_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIGHT_GRAY_STAIRS = registerBlock("light_gray_stairs",
            () -> new StairsBlock(() -> LIGHT_GRAY_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> LIGHT_GRAY_FENCE = registerBlock("light_gray_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIGHT_GRAY_FENCE_GATE = registerBlock("light_gray_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Gray
    public static final RegistryObject<Block> GRAY_PLANKS = registerBlock("gray_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> GRAY_SLAB = registerBlock("gray_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> GRAY_STAIRS = registerBlock("gray_stairs",
            () -> new StairsBlock(() -> GRAY_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> GRAY_FENCE = registerBlock("gray_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> GRAY_FENCE_GATE = registerBlock("gray_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Black
    public static final RegistryObject<Block> BLACK_PLANKS = registerBlock("black_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> BLACK_SLAB = registerBlock("black_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BLACK_STAIRS = registerBlock("black_stairs",
            () -> new StairsBlock(() -> BLACK_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> BLACK_FENCE = registerBlock("black_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BLACK_FENCE_GATE = registerBlock("black_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Blue
    public static final RegistryObject<Block> BLUE_PLANKS = registerBlock("blue_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> BLUE_SLAB = registerBlock("blue_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BLUE_STAIRS = registerBlock("blue_stairs",
            () -> new StairsBlock(() -> BLUE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> BLUE_FENCE = registerBlock("blue_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BLUE_FENCE_GATE = registerBlock("blue_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Brown
    public static final RegistryObject<Block> BROWN_PLANKS = registerBlock("brown_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> BROWN_SLAB = registerBlock("brown_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BROWN_STAIRS = registerBlock("brown_stairs",
            () -> new StairsBlock(() -> BROWN_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> BROWN_FENCE = registerBlock("brown_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> BROWN_FENCE_GATE = registerBlock("brown_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Cyan
    public static final RegistryObject<Block> CYAN_PLANKS = registerBlock("cyan_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> CYAN_SLAB = registerBlock("cyan_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> CYAN_STAIRS = registerBlock("cyan_stairs",
            () -> new StairsBlock(() -> CYAN_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> CYAN_FENCE = registerBlock("cyan_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> CYAN_FENCE_GATE = registerBlock("cyan_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Green
    public static final RegistryObject<Block> GREEN_PLANKS = registerBlock("green_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> GREEN_SLAB = registerBlock("green_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> GREEN_STAIRS = registerBlock("green_stairs",
            () -> new StairsBlock(() -> GREEN_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> GREEN_FENCE = registerBlock("green_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> GREEN_FENCE_GATE = registerBlock("green_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Light blue
    public static final RegistryObject<Block> LIGHT_BLUE_PLANKS = registerBlock("light_blue_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> LIGHT_BLUE_SLAB = registerBlock("light_blue_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIGHT_BLUE_STAIRS = registerBlock("light_blue_stairs",
            () -> new StairsBlock(() -> LIGHT_BLUE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> LIGHT_BLUE_FENCE = registerBlock("light_blue_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIGHT_BLUE_FENCE_GATE = registerBlock("light_blue_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Lime
    public static final RegistryObject<Block> LIME_PLANKS = registerBlock("lime_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> LIME_SLAB = registerBlock("lime_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIME_STAIRS = registerBlock("lime_stairs",
            () -> new StairsBlock(() -> LIME_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> LIME_FENCE = registerBlock("lime_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> LIME_FENCE_GATE = registerBlock("lime_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Magenta
    public static final RegistryObject<Block> MAGENTA_PLANKS = registerBlock("magenta_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> MAGENTA_SLAB = registerBlock("magenta_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MAGENTA_STAIRS = registerBlock("magenta_stairs",
            () -> new StairsBlock(() -> MAGENTA_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> MAGENTA_FENCE = registerBlock("magenta_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> MAGENTA_FENCE_GATE = registerBlock("magenta_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Orange
    public static final RegistryObject<Block> ORANGE_PLANKS = registerBlock("orange_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> ORANGE_SLAB = registerBlock("orange_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> ORANGE_STAIRS = registerBlock("orange_stairs",
            () -> new StairsBlock(() -> ORANGE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> ORANGE_FENCE = registerBlock("orange_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> ORANGE_FENCE_GATE = registerBlock("orange_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Pink
    public static final RegistryObject<Block> PINK_PLANKS = registerBlock("pink_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> PINK_SLAB = registerBlock("pink_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PINK_STAIRS = registerBlock("pink_stairs",
            () -> new StairsBlock(() -> PINK_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> PINK_FENCE = registerBlock("pink_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PINK_FENCE_GATE = registerBlock("pink_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Purple
    public static final RegistryObject<Block> PURPLE_PLANKS = registerBlock("purple_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> PURPLE_SLAB = registerBlock("purple_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PURPLE_STAIRS = registerBlock("purple_stairs",
            () -> new StairsBlock(() -> PURPLE_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> PURPLE_FENCE = registerBlock("purple_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> PURPLE_FENCE_GATE = registerBlock("purple_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Red
    public static final RegistryObject<Block> RED_PLANKS = registerBlock("red_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> RED_SLAB = registerBlock("red_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> RED_STAIRS = registerBlock("red_stairs",
            () -> new StairsBlock(() -> RED_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> RED_FENCE = registerBlock("red_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> RED_FENCE_GATE = registerBlock("red_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    //Yellow
    public static final RegistryObject<Block> YELLOW_PLANKS = registerBlock("yellow_planks",
            ModPlanks::new);
    public static final RegistryObject<Block> YELLOW_SLAB = registerBlock("yellow_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> YELLOW_STAIRS = registerBlock("yellow_stairs",
            () -> new StairsBlock(() -> YELLOW_PLANKS.get().getDefaultState(), AbstractBlock.Properties.create(Material.WOOD)
                    .harvestLevel(1).harvestTool(ToolType.AXE)));
    public static final RegistryObject<Block> YELLOW_FENCE = registerBlock("yellow_fence",
            () -> new FenceBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));
    public static final RegistryObject<Block> YELLOW_FENCE_GATE = registerBlock("yellow_fence_gate",
            () -> new FenceGateBlock(AbstractBlock.Properties.create(Material.WOOD).harvestLevel(2).harvestTool(ToolType.AXE)
                    .hardnessAndResistance(3f)));


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.WOOD)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}

