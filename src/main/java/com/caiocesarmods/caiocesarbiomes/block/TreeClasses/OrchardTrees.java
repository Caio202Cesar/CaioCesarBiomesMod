package com.caiocesarmods.caiocesarbiomes.block.TreeClasses;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.TreeBlocks;
import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BananaBunchBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BananaFlowerBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BananaGreenBunchBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.BananaStalkBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.logs.BananaLog;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import com.caiocesarmods.caioclimates.block.ModBlocks;
import com.caiocesarmods.caioclimates.block.SeasonalLeaves.TemperateCropLeavesBlock;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class OrchardTrees {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);

    //Acerola
    public static final RegistryObject<Block> ACEROLA_LEAVES = registerBlock("acerola_leaves",
            () -> new AcerolaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> ACEROLA_FLOWERING_LEAVES = registerBlock("acerola_flowering_leaves",
            () -> new AcerolaFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> ACEROLA_FRUITING_LEAVES = registerBlock("acerola_fruiting_leaves",
            () -> new AcerolaFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> ACEROLA_SAPLING = registerBlock("acerola_sapling",
            AcerolaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ACEROLA_SAPLING = BLOCKS.register("potted_acerola_sapling",
            () -> new FlowerPotBlock(OrchardTrees.ACEROLA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Almond
    public static final RegistryObject<Block> ALMOND_LEAVES = registerBlock("almond_leaves",
            () -> new AlmondLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> ALMOND_FALL_LEAVES = registerBlock("almond_fall_leaves",
            () -> new AlmondFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.ALMOND_BRANCHES));
    public static final RegistryObject<Block> ALMOND_BRANCHES = registerBlock("almond_branches",
            () -> new AlmondWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.ALMOND_BLOSSOM));
    public static final RegistryObject<Block> ALMOND_BLOSSOM = registerBlock("almond_blossom",
            () -> new AlmondBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.ALMOND_FRUITING_LEAVES));
    public static final RegistryObject<Block> ALMOND_FRUITING_LEAVES = registerBlock("almond_fruiting_leaves",
            () -> new AlmondFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.ALMOND_RIPE_FRUITING_LEAVES));
    public static final RegistryObject<Block> ALMOND_RIPE_FRUITING_LEAVES = registerBlock("almond_ripe_fruiting_leaves",
            () -> new AlmondRipeFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.ALMOND_FALL_LEAVES));
    public static final RegistryObject<Block> ALMOND_SAPLING = registerBlock("almond_sapling",
            AlmondSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_ALMOND_SAPLING = BLOCKS.register("potted_almond_sapling",
            () -> new FlowerPotBlock(OrchardTrees.ALMOND_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Apple
    public static final RegistryObject<Block> APPLE_LEAVES = registerBlock("apple_leaves",
            () -> new AppleLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.APPLE_FALL_LEAVES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> APPLE_BLOSSOM = registerBlock("apple_blossom",
            () -> new AppleBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.APPLE_FRUITING_LEAVES,
                    OrchardTrees.APPLE_BRANCHES,
                    OrchardTrees.APPLE_BRANCHES));
    public static final RegistryObject<Block> APPLE_FRUITING_LEAVES = registerBlock("apple_fruiting_leaves",
            () -> new TemperateCropLeavesBlock(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.APPLE_LEAVES,
                    () -> Items.APPLE,
                    false));
    public static final RegistryObject<Block> APPLE_FALL_LEAVES = registerBlock("apple_fall_leaves",
            () -> new AppleFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.APPLE_BRANCHES));
    public static final RegistryObject<Block> APPLE_BRANCHES = registerBlock("apple_branches",
            () -> new AppleWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.APPLE_BLOSSOM,
                    ModBlocks.DEAD_BRANCHES));
    public static final RegistryObject<Block> APPLE_SAPLING = registerBlock("apple_sapling",
            AppleSapling::new);

    //Avocado
    public static final RegistryObject<Block> AVOCADO_LEAVES = registerBlock("avocado_leaves",
            () -> new AvocadoLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.AVOCADO_FLOWERING_LEAVES));
    public static final RegistryObject<Block> AVOCADO_FLOWERING_LEAVES = registerBlock("avocado_flowering_leaves",
            () -> new AvocadoFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.AVOCADO_FRUITING_LEAVES));
    public static final RegistryObject<Block> AVOCADO_FRUITING_LEAVES = registerBlock("avocado_fruiting_leaves",
            () -> new AvocadoFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.AVOCADO_LEAVES));
    public static final RegistryObject<Block> AVOCADO_SAPLING = registerBlock("avocado_sapling",
            AvocadoSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_AVOCADO_SAPLING = BLOCKS.register("potted_avocado_sapling",
            () -> new FlowerPotBlock(OrchardTrees.AVOCADO_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Banana
    public static final RegistryObject<Block> BANANA_LOG = registerBlock("banana_log",
            BananaLog::new);
    public static final RegistryObject<Block> BANANA_LEAVES = registerBlock("banana_leaves",
            () -> new BananaLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2f)
                    .tickRandomly().notSolid().sound(SoundType.PLANT)));
    public static final RegistryObject<Block> BANANA_SAPLING = registerBlock("banana_sapling",
            BananaSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_BANANA_SAPLING = BLOCKS.register("potted_banana_sapling",
            () -> new FlowerPotBlock(OrchardTrees.BANANA_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));
    public static final RegistryObject<Block> BANANA_FLOWER = registerBlock("banana_flower",
            BananaFlowerBlock::new); //Can be harvested and cooked
    public static final RegistryObject<Block> BANANA_BUNCH = registerBlock("banana_bunch",
            BananaBunchBlock::new);
    public static final RegistryObject<Block> BANANA_GREEN_BUNCH = registerBlock("banana_green_bunch",
            BananaGreenBunchBlock::new);
    public static final RegistryObject<Block> BANANA_STALK = registerBlock("banana_stalk",
            BananaStalkBlock::new);



    //Cherry Plum
    public static final RegistryObject<Block> CHERRY_PLUM_LEAVES = registerBlock("cherry_plum_leaves",
            () -> new CherryPlumLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.CHERRY_PLUM_FALL_LEAVES));
    public static final RegistryObject<Block> CHERRY_PLUM_FLOWERING_LEAVES = registerBlock("cherry_plum_flowering_leaves",
            () -> new CherryPlumFloweringLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.CHERRY_PLUM_FRUITING_LEAVES,
                    OrchardTrees.CHERRY_PLUM_LEAVES,
                    OrchardTrees.CHERRY_PLUM_FALL_LEAVES,
                    ModBlocks.SCORCHED_LARGE_BROAD_LEAVES));
    public static final RegistryObject<Block> CHERRY_PLUM_FRUITING_LEAVES = registerBlock("cherry_plum_fruiting_leaves",
            () -> new CherryPlumFruitingLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.CHERRY_PLUM_FALL_LEAVES));
    public static final RegistryObject<Block> CHERRY_PLUM_FALL_LEAVES = registerBlock("cherry_plum_fall_leaves",
            () -> new CherryPlumFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.CHERRY_PLUM_BRANCHES));
    public static final RegistryObject<Block> CHERRY_PLUM_BRANCHES = registerBlock("cherry_plum_branches",
            () -> new CherryPlumWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> CHERRY_PLUM_SAPLING = registerBlock("cherry_plum_sapling",
            CherryPlumSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_CHERRY_PLUM_SAPLING = BLOCKS.register("potted_cherry_plum_sapling",
            () -> new FlowerPotBlock(OrchardTrees.CHERRY_PLUM_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    //Peach
    public static final RegistryObject<Block> PEACH_LEAVES = registerBlock("peach_leaves",
            () -> new PeachLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PEACH_FALL_LEAVES = registerBlock("peach_fall_leaves",
            () -> new PeachFallLeaves(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.PEACH_BRANCHES));
    public static final RegistryObject<Block> PEACH_BRANCHES = registerBlock("peach_branches",
            () -> new PeachWinterBranches(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE), OrchardTrees.PEACH_BLOSSOM));
    public static final RegistryObject<Block> PEACH_BLOSSOM = registerBlock("peach_blossom",
            () -> new PeachBlossom(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE)));
    public static final RegistryObject<Block> PEACH_FRUITING_LEAVES = registerBlock("peach_fruiting_leaves",
            () -> new TemperateCropLeavesBlock(AbstractBlock.Properties.create(Material.LEAVES).hardnessAndResistance(0.2F).tickRandomly()
                    .notSolid().sound(SoundType.PLANT).harvestTool(ToolType.HOE),
                    OrchardTrees.PEACH_LEAVES,
                    ModItems.PEACH,
                    false));
    public static final RegistryObject<Block> PEACH_SAPLING = registerBlock("peach_sapling",
            PeachSapling::new);
    @SuppressWarnings("deprecation")
    public static final RegistryObject<Block> POTTED_PEACH_SAPLING = BLOCKS.register("potted_peach_sapling",
            () -> new FlowerPotBlock(OrchardTrees.PEACH_SAPLING.get(), AbstractBlock.Properties.create(Material.MISCELLANEOUS)
                    .zeroHardnessAndResistance().notSolid()));

    /// Sorbus (malinae)
    //Apple



    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.ORCHARD)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
