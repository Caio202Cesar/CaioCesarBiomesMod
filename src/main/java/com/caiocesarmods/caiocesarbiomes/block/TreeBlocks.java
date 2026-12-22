package com.caiocesarmods.caiocesarbiomes.block;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.*;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import com.caiocesarmods.caioclimates.Climate.HardinessZones.HardinessZones;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.*;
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

public class TreeBlocks {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);




    ///Palms




    //Royal Palm
    public static final RegistryObject<Block> ROYAL_PALM_LEAVES = registerBlock("royal_palm_leaves",
            ModLeaves::new);
    //public static final RegistryObject<Block> ROYAL_PALM_SAPLING = registerBlock("royal_palm_sapling", RoyalPalmSapling::new);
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
            () -> new FlowerPotBlock(TreeBlocks.WEEPING_FIG_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));




    ///Fir

    //White Fir
    public static final RegistryObject<Block> WHITE_FIR_LEAVES = registerBlock("white_fir_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WHITE_FIR_SAPLING = registerBlock("white_fir_sapling",
            WhiteFirSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WHITE_FIR_SAPLING = BLOCKS.register("potted_white_fir_sapling",
            () -> new FlowerPotBlock(TreeBlocks.WHITE_FIR_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    /*
    public static final RegistryObject<Block> SCRUB_OAK_LEAVES = registerBlock("scrub_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> SCRUB_OAK_SAPLING = registerBlock("scrub_oak_sapling",
            ScrubOakSapling::new);*/



    ///Bayberry

    //Yum Berry (subtropical laurel and oak forests)
    public static final RegistryObject<Block> YUM_BERRY_LEAVES = registerBlock("yum_berry_leaves",
            () -> new MulberryLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> YUM_BERRY_FRUITING_LEAVES = registerBlock("yum_berry_fruiting_leaves",
            () -> new MulberryFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> YUM_BERRY_SAPLING = registerBlock("yum_berry_sapling",
            SouthernWaxMyrtleSapling::new);
    //Faya
    public static final RegistryObject<Block> FAYA_LEAVES = registerBlock("faya_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> FAYA_SAPLING = registerBlock("faya_sapling",
            SouthernWaxMyrtleSapling::new);



    /// Casca-de-anta/Winterbark
    //Drimys brasiliensis/winterii (added to Megellanic Subpolar Forest, Valdivian Temperate Forest and also to Araucaria Plateau in BrazillianBiomes).
    public static final RegistryObject<Block> WINTERBARK_LEAVES = registerBlock("winterbark_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WINTERBARK_SAPLING = registerBlock("winterbark_sapling",
            SouthernWaxMyrtleSapling::new);





























    //Terebinth
    public static final RegistryObject<Block> TEREBINTH_LEAVES = registerBlock("terebinth_leaves",
            () -> new TerebinthLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> TEREBINTH_FRUITING_LEAVES = registerBlock("terebinth_fruiting_leaves",
            () -> new TerebinthFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TEREBINTH_FALL_LEAVES));
    public static final RegistryObject<Block> TEREBINTH_FALL_LEAVES = registerBlock("terebinth_fall_leaves",
            () -> new TerebinthFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TEREBINTH_BRANCHES));
    public static final RegistryObject<Block> TEREBINTH_BRANCHES = registerBlock("terebinth_branches",
            () -> new TerebinthBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TEREBINTH_FLOWERING_BRANCHES));
    public static final RegistryObject<Block> TEREBINTH_FLOWERING_BRANCHES = registerBlock("terebinth_flowering_branches",
            () -> new TerebinthFloweringBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TEREBINTH_LEAVES));
    public static final RegistryObject<Block> TEREBINTH_SAPLING = registerBlock("terebinth_sapling",
            TerebinthSapling::new);




























































    ///Tropical Almond
    public static final RegistryObject<Block> TROPICAL_ALMOND_NEW_LEAVES = registerBlock("tropical_almond_new_leaves",
            () -> new TropicalAlmondNewLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TROPICAL_ALMOND_LEAVES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_LEAVES = registerBlock("tropical_almond_leaves",
            () -> new TropicalAlmondLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TROPICAL_ALMOND_FALL_LEAVES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_FALL_LEAVES = registerBlock("tropical_almond_fall_leaves",
            () -> new TropicalAlmondFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TROPICAL_ALMOND_BRANCHES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_BRANCHES = registerBlock("tropical_almond_branches",
            () -> new TropicalAlmondDriedBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.TROPICAL_ALMOND_NEW_LEAVES));
    public static final RegistryObject<Block> TROPICAL_ALMOND_SAPLING = registerBlock("tropical_almond_sapling",
            TropicalAlmondSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_TROPICAL_ALMOND_SAPLING = BLOCKS.register("potted_tropical_almond_sapling",
            () -> new FlowerPotBlock(TreeBlocks.TROPICAL_ALMOND_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));




    //Walnut
    public static final RegistryObject<Block> WALNUT_LEAVES = registerBlock("walnut_leaves",
            () -> new WalnutLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> WALNUT_FRUITING_LEAVES = registerBlock("walnut_fruiting_leaves",
            () -> new WalnutFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WALNUT_FALL_LEAVES));
    public static final RegistryObject<Block> WALNUT_FALL_LEAVES = registerBlock("walnut_fall_leaves",
            () -> new WalnutFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WALNUT_BRANCHES));
    public static final RegistryObject<Block> WALNUT_BRANCHES = registerBlock("walnut_branches",
            () -> new WalnutWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WALNUT_LEAVES));
    public static final RegistryObject<Block> WALNUT_SAPLING = registerBlock("walnut_sapling",
            WalnutSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WALNUT_SAPLING = BLOCKS.register("potted_walnut_sapling",
            () -> new FlowerPotBlock(TreeBlocks.WALNUT_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    //Hemlock
    public static final RegistryObject<Block> WESTERN_HEMLOCK_LEAVES = registerBlock("western_hemlock_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> WESTERN_HEMLOCK_SAPLING = registerBlock("western_hemlock_sapling",
            WesternHemlockSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WESTERN_HEMLOCK_SAPLING = BLOCKS.register("potted_western_hemlock_sapling",
            () -> new FlowerPotBlock(TreeBlocks.WESTERN_HEMLOCK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));



    ///Willow
    public static final RegistryObject<Block> WEEPING_WILLOW_LEAVES = registerBlock("weeping_willow_leaves",
            () -> new WeepingWillowLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WEEPING_WILLOW_FALL_LEAVES));
    public static final RegistryObject<Block> WEEPING_WILLOW_FALL_LEAVES = registerBlock("weeping_willow_fall_leaves",
            () -> new WeepingWillowFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WEEPING_WILLOW_BRANCHES));
    public static final RegistryObject<Block> WEEPING_WILLOW_BRANCHES = registerBlock("weeping_willow_branches",
            () -> new WeepingWillowBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WEEPING_WILLOW_LEAVES));
    public static final RegistryObject<Block> WEEPING_WILLOW_SAPLING = registerBlock("weeping_willow_sapling",
            WeepingWillowSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_WEEPING_WILLOW_SAPLING = BLOCKS.register("potted_weeping_willow_sapling",
            () -> new FlowerPotBlock(TreeBlocks.WEEPING_WILLOW_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));


    ///Yew
    public static final RegistryObject<Block> YEW_LEAVES = registerBlock("yew_leaves",
            () -> new YewLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.YEW_FRUITING_LEAVES));
    public static final RegistryObject<Block> YEW_FRUITING_LEAVES = registerBlock("yew_fruiting_leaves",
            () -> new YewFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.YEW_LEAVES));
    public static final RegistryObject<Block> YEW_SAPLING = registerBlock("yew_sapling",
            YewSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_YEW_SAPLING = BLOCKS.register("potted_yew_sapling",
            () -> new FlowerPotBlock(TreeBlocks.YEW_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

















    /// Privet
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_LEAVES = registerBlock("wax_leaf_privet_leaves",
            () -> new PrivetLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WAX_LEAF_PRIVET_FLOWERING_LEAVES));
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_FLOWERING_LEAVES = registerBlock("wax_leaf_privet_flowering_leaves",
            () -> new PrivetFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WAX_LEAF_PRIVET_FRUITING_LEAVES));
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_FRUITING_LEAVES = registerBlock("wax_leaf_privet_fruiting_leaves",
            () -> new PrivetFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), TreeBlocks.WAX_LEAF_PRIVET_LEAVES));
    public static final RegistryObject<Block> WAX_LEAF_PRIVET_SAPLING = registerBlock("wax_leaf_privet_sapling",
            WaxLeafPrivetSapling::new);





























    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.TREES)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
