package com.caiocesarmods.caiocesarbiomes.block.TreeClasses;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.TreeBlocks;
import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.CastanopsisFloweringLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.CastanopsisLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.DateLeaves;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.ModLeaves;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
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

public class Evergreen {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);

    /// B
    //Bismarck Palm
    public static final RegistryObject<Block> BISMARCK_PALM_LEAVES = registerBlock("bismarck_palm_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> BISMARCK_PALM_SAPLING = registerBlock("bismarck_palm_sapling",
            BismarckPalmSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BISMARCK_PALM_SAPLING = BLOCKS.register("potted_bismarck_palm_sapling",
            () -> new FlowerPotBlock(Evergreen.BISMARCK_PALM_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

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

    //Cork Oak
    public static final RegistryObject<Block> CORK_OAK_LEAVES = registerBlock("cork_oak_leaves",
            ModLeaves::new);
    public static final RegistryObject<Block> CORK_OAK_SAPLING = registerBlock("cork_oak_sapling",
            CorkOakSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CORK_OAK_SAPLING = BLOCKS.register("potted_cork_oak_sapling",
            () -> new FlowerPotBlock(Evergreen.CORK_OAK_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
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
