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
        RenderTypeLookup.setRenderLayer(OrchardTrees.ACEROLA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_ACEROLA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.AGATHIS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.ALEPPO_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.ALMOND_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_ALMOND_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.APPLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.ASPEN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_ASPEN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.AVOCADO_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_AVOCADO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BALD_CYPRESS_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_BALD_CYPRESS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.BANANA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_BANANA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.BAOBAB_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.BEECH_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_BEECH_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.BISMARCK_PALM_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_BISMARCK_PALM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.BLACK_POPLAR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_BLACK_POPLAR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.BLACKWOOD_ACACIA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BLUE_SPRUCE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_BLUE_SPRUCE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.BREADFRUIT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_BREADFRUIT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BRUTIA_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.BUDDHA_HAND_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_BUDDHA_HAND_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.BUNYA_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_BUNYA_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CALIFORNIA_LAUREL_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.CALLISTEMON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.CAMELLIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_CAMELLIA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CAMPHOR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CANARY_DATE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_CANARY_DATE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.CANARY_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_CANARY_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.CAROB_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_CAROB_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CASTANOPSIS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CASUARINA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_CASUARINA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.CHAMPAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.CHERRY_PLUM_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_CHERRY_PLUM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CINNAMON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.CITRON_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_CITRON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.COAST_COTTONWOOD_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_COAST_COTTONWOOD_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.COAST_LIVE_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.COCONUT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_COCONUT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.COIHUE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.COLIHUE_BAMBOO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.COMMON_MYRTLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.COOK_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_COOK_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CORK_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_CORK_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.OLEANDER_DARK_PINK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_OLEANDER_DARK_PINK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.DATE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_DATE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.DOUGLAS_FIR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_DOUGLAS_FIR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.DRAGON_BLOOD_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_DRAGON_BLOOD_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.DURIAN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_DURIAN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.ELDERBERRY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_ELDERBERRY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.EUCALYPTUS_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_EUCALYPTUS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.FIG_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_FIG_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.FREMONT_POPLAR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_FREMONT_POPLAR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.GINKGO_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_GINKGO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.GRAPEFRUIT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_GRAPEFRUIT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.HAWTHORN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_HAWTHORN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.HAZELNUT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_HAZELNUT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.HOLLY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_HOLLY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.HOLM_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_HOLM_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.HOOP_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.INDIAN_CORAL_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_INDIAN_CORAL_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.INDIAN_LAUREL_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_INDIAN_LAUREL_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.ITALIAN_CYPRESS_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_ITALIAN_CYPRESS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.JACKALBERRY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_JACKALBERRY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.JAPANESE_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_JAPANESE_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.JUNIPER_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_JUNIPER_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.KERMES_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.LARCH_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_LARCH_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.LAUREL_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.LEMON_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_LEMON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.LILLY_PILLY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.LIVE_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_LIVE_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.MOSSED_LIVE_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_MOSSED_LIVE_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.LOBLOLLY_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_LOBLOLLY_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.LOQUAT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_LOQUAT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.LYCHEE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.MACHILLUS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.MANDARIN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_MANDARIN_SAPLING.get(), RenderType.getCutout());

    }
}
