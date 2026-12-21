package com.caiocesarmods.caiocesarbiomes.block.custom.Saplings;

import com.caiocesarmods.caiocesarbiomes.block.TreeBlocks;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Conifers;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Deciduous;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.FruitTrees;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderTypeLookup;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class ModSaplings {
    @OnlyIn(Dist.CLIENT)
    public static void registerRenderLayer() {
        RenderTypeLookup.setRenderLayer(FruitTrees.ACEROLA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_ACEROLA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.AGATHIS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.ALEPPO_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.ALMOND_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_ALMOND_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.APPLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());



    }
}
