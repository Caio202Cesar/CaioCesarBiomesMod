package com.caiocesarmods.caiocesarbiomes.block.custom.Saplings;

import com.caiocesarmods.caiocesarbiomes.block.TreeBlocks;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.*;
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

        RenderTypeLookup.setRenderLayer(Deciduous.ASPEN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_ASPEN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.AVOCADO_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_AVOCADO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BALD_CYPRESS_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_BALD_CYPRESS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.BANANA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_BANANA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.BAOBAB_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.BEECH_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_BEECH_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.BISMARCK_PALM_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_BISMARCK_PALM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.BLACK_POPLAR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_BLACK_POPLAR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.BLACKWOOD_ACACIA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BLUE_SPRUCE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_BLUE_SPRUCE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.BREADFRUIT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_BREADFRUIT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BRUTIA_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.BUDDHA_HAND_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_BUDDHA_HAND_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BUNYA_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_BUNYA_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CALIFORNIA_LAUREL_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.CALLISTEMON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.CAMELLIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_CAMELLIA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CAMPHOR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.CANARY_DATE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_CANARY_DATE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.CANARY_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_CANARY_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.CAROB_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_CAROB_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CASTANOPSIS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CASUARINA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_CASUARINA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.CHAMPAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.CHERRY_PLUM_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_CHERRY_PLUM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CINNAMON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.CITRON_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_CITRON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.COAST_COTTONWOOD_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_COAST_COTTONWOOD_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.COAST_LIVE_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.COCONUT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_COCONUT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.COIHUE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.COLIHUE_BAMBOO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.COMMON_MYRTLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.COOK_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_COOK_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CORK_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_CORK_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.OLEANDER_DARK_PINK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_OLEANDER_DARK_PINK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.DATE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_DATE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.DOUGLAS_FIR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_DOUGLAS_FIR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.DRAGON_BLOOD_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_DRAGON_BLOOD_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.DURIAN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_DURIAN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.ELDERBERRY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_ELDERBERRY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.EUCALYPTUS_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_EUCALYPTUS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.FIG_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_FIG_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.FREMONT_POPLAR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_FREMONT_POPLAR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.GINKGO_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_GINKGO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.GRAPEFRUIT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_GRAPEFRUIT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FruitTrees.HAWTHORN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FruitTrees.POTTED_HAWTHORN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(TreeBlocks.HAZELNUT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(TreeBlocks.POTTED_HAZELNUT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());

    }
}
