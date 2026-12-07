package com.caiocesarmods.caiocesarbiomes.block;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.block.custom.ButterMixerBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.ToasterBlock;
import com.caiocesarmods.caiocesarbiomes.item.ModItemGroup;
import com.caiocesarmods.caiocesarbiomes.item.ModItems;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.common.ToolType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class MiscBlocks {
    public static List<Block> blocksList = new ArrayList<>();

    public static final DeferredRegister<Block> BLOCKS
            = DeferredRegister.create(ForgeRegistries.BLOCKS, CaioCesarBiomesMod.MOD_ID);

    //Culinary
    public static final RegistryObject<Block> SALT_BLOCK = registerBlock("salt_block",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SNOW).
                    setRequiresTool().hardnessAndResistance(0.4F).sound(SoundType.NETHERRACK)));

    public static final RegistryObject<Block> LIMESTONE = registerBlock("limestone",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND).
                    setRequiresTool().hardnessAndResistance(0.4F).sound(SoundType.STONE)));
    /*
    public static final RegistryObject<Block> LIMESTONE_WALL = registerBlock("limestone_wall",
            () -> new WallBlock(AbstractBlock.Properties.from(MiscBlocks.LIMESTONE.get())));
    public static final RegistryObject<Block> LIMESTONE_SLAB = registerBlock("limestone_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND)
                    .setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));
    public static final RegistryObject<Block> LIMESTONE_STAIRS = registerBlock("limestone_stairs",
            () -> new StairsBlock(MiscBlocks.LIMESTONE.get().getDefaultState(), AbstractBlock.Properties.from(MiscBlocks.LIMESTONE.get())));*/

    public static final RegistryObject<Block> LIME_COBBLESTONE = registerBlock("lime_cobblestone",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND).
                    setRequiresTool().hardnessAndResistance(0.4F).sound(SoundType.STONE)));/*
    public static final RegistryObject<Block> LIME_COBBLESTONE_BRICK_WALL = registerBlock("lime_cobblestone_wall",
            () -> new WallBlock(AbstractBlock.Properties.from(MiscBlocks.LIMESTONE_BRICKS.get())));
    public static final RegistryObject<Block> LIME_COBBLESTONE_SLAB = registerBlock("lime_cobblestone_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND)
                    .setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));*/

    public static final RegistryObject<Block> LIMESTONE_BRICKS = registerBlock("limestone_bricks",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND).setRequiresTool()
                    .hardnessAndResistance(1.5F, 6.0F)));/*
    public static final RegistryObject<Block> LIMESTONE_BRICK_WALL = registerBlock("limestone_brick_wall",
            () -> new WallBlock(AbstractBlock.Properties.from(MiscBlocks.LIMESTONE_BRICKS.get())));
    public static final RegistryObject<Block> LIMESTONE_BRICK_SLAB = registerBlock("limestone_brick_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND)
                    .setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));*/

    public static final RegistryObject<Block> SMOOTH_LIMESTONE = registerBlock("smooth_limestone",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND).setRequiresTool()
                    .hardnessAndResistance(2.0F, 6.0F)));/*
    public static final RegistryObject<Block> SMOOTH_LIMESTONE_SLAB = registerBlock("smooth_limestone_slab",
            () -> new SlabBlock(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SAND)
                    .setRequiresTool().hardnessAndResistance(2.0F, 6.0F)));

    public static final RegistryObject<Block> CHISELED_LIMESTONE_BRICKS = registerBlock("chiseled_limestone_bricks",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK).setRequiresTool()
                    .hardnessAndResistance(1.5F, 6.0F)));*/

    public static final RegistryObject<Block> TOASTER = registerBlock("toaster",
            () -> new ToasterBlock(AbstractBlock.Properties.create(Material.ANVIL).notSolid()));

    public static final RegistryObject<Block> BUTTER_MIXER = registerBlock("butter_mixer",
            () -> new ButterMixerBlock(AbstractBlock.Properties.create(Material.WOOD)
                    .hardnessAndResistance(1.0F, 3.0F).notSolid()));

    public static final RegistryObject<Block> SULPHUR_ORE = registerBlock("sulphur_ore",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK).harvestTool(ToolType.PICKAXE)
                    .setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));

    public static final RegistryObject<Block> SULPHUR_NETHER_ORE = registerBlock("sulphur_nether_ore",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK).harvestTool(ToolType.PICKAXE)
                    .setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));

    public static final RegistryObject<Block> SULPHUR_BLOCK = registerBlock("sulphur_block",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SNOW).
                    setRequiresTool().hardnessAndResistance(0.4F).sound(SoundType.NETHERRACK)));

    public static final RegistryObject<Block> SALTPETER_ORE = registerBlock("saltpeter_ore",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK).harvestTool(ToolType.PICKAXE)
                    .setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));

    public static final RegistryObject<Block> SALTPETER_BLOCK = registerBlock("saltpeter_block",
            () -> new Block(AbstractBlock.Properties.create(Material.ROCK, MaterialColor.SNOW).
                    setRequiresTool().hardnessAndResistance(0.4F).sound(SoundType.NETHERRACK)));

    public static final RegistryObject<Block> COLUN_SAND = registerBlock("colun_sand",
            () -> new SandBlock(13353390, AbstractBlock.Properties.create(Material.SAND, MaterialColor.CLAY)
                    .hardnessAndResistance(0.5F).sound(SoundType.SAND)));

    //Bog biome
    /*public static final RegistryObject<Block> PEAT_BLOCK = registerBlock("peat_block",
            () -> new Block(AbstractBlock.Properties.create(Material.CLAY).harvestTool(ToolType.PICKAXE)
                    .setRequiresTool().hardnessAndResistance(3.0F, 3.0F)));*/


    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties().group(ModItemGroup.CCB_GROUP)));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}

