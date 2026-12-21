package com.caiocesarmods.caiocesarbiomes.item;

import com.caiocesarmods.caiocesarbiomes.block.MiscBlocks;
import com.caiocesarmods.caiocesarbiomes.block.ModPlants;
import com.caiocesarmods.caiocesarbiomes.block.ModWood;
import com.caiocesarmods.caiocesarbiomes.block.TreeBlocks;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Conifers;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.OrchardTrees;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;

public class ModItemGroup {

    public static final ItemGroup CCB_GROUP = new ItemGroup("CaioCesarBiomesTab")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(MiscBlocks.SALT_BLOCK.get());
        }

    };

    public static final ItemGroup CULINARY = new ItemGroup("CaioCesarBiomes:Culinary")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.SAVORY_RABBIT.get());
        }

    };

    public static final ItemGroup PLANT_BASED = new ItemGroup("CaioCesarBiomes:PlantBased")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModItems.FIG.get());
        }

    };

    public static final ItemGroup PLANTS = new ItemGroup("CaioCesarBiomes:Plants")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModPlants.DESERT_ROSE_PLANT.get());
        }

    };

    public static final ItemGroup CONIFER = new ItemGroup("CaioCesarBiomes:ConiferTrees")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(Conifers.COOK_PINE_SAPLING.get());
        }
    };

    public static final ItemGroup EVERGREEN = new ItemGroup("CaioCesarBiomes:EvergreenTrees")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(TreeBlocks.DATE_SAPLING.get());
        }

    };

    public static final ItemGroup FRUIT_TREE = new ItemGroup("CaioCesarBiomes:FruitTrees") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(OrchardTrees.ACEROLA_SAPLING.get());
        }
    };

    public static final ItemGroup FLOWERING = new ItemGroup("CaioCesarBiomes:FloweringTrees")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(TreeBlocks.DATE_SAPLING.get());
        }

    };

    public static final ItemGroup DECIDUOUS = new ItemGroup("CaioCesarBiomes:DeciduousTrees")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(TreeBlocks.DATE_SAPLING.get());
        }

    };

    public static final ItemGroup WOOD = new ItemGroup("CaioCesarBiomes:Wood")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModWood.OLIVE_PLANKS.get());
        }

    };
}
