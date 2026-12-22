package com.caiocesarmods.caiocesarbiomes.item;

import com.caiocesarmods.caiocesarbiomes.block.DyedWood;
import com.caiocesarmods.caiocesarbiomes.block.MiscBlocks;
import com.caiocesarmods.caiocesarbiomes.block.ModPlants;
import com.caiocesarmods.caiocesarbiomes.block.ModWood;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.*;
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

    //Conifers
    public static final ItemGroup CONIFER = new ItemGroup("CaioCesarBiomes:ConiferTrees") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(Conifers.ITALIAN_CYPRESS_LEAVES.get());
        }
    };

    //Evergreen trees
    public static final ItemGroup EVERGREEN = new ItemGroup("CaioCesarBiomes:EvergreenTrees") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(Evergreen.CASTANOPSIS_LEAVES.get());
        }
    };

    public static final ItemGroup ORCHARD = new ItemGroup("CaioCesarBiomes:OrchardTrees") {
        @Override
        public ItemStack createIcon() {return new ItemStack(OrchardTrees.APPLE_FRUITING_LEAVES.get());}
    };

    public static final ItemGroup FLOWERING = new ItemGroup("CaioCesarBiomes:FloweringTrees")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(FloweringTrees.POHUTUKAWA_FLOWERING_LEAVES.get());
        }

    };

    public static final ItemGroup DECIDUOUS = new ItemGroup("CaioCesarBiomes:DeciduousTrees")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(Deciduous.BEECH_BRANCHES.get());
        }

    };

    public static final ItemGroup WOOD = new ItemGroup("CaioCesarBiomes:Wood")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(ModWood.OLIVE_PLANKS.get());
        }

    };

    public static final ItemGroup DYED_WOOD = new ItemGroup("CaioCesarBiomes:DyedWood")
    {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(DyedWood.BLUE_PLANKS.get());
        }

    };
}
