package com.caiocesarmods.caiocesarbiomes.block.custom.Saplings;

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

        RenderTypeLookup.setRenderLayer(Deciduous.BAOBAB_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.BEECH_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_BEECH_SAPLING.get(), RenderType.getCutout());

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

        RenderTypeLookup.setRenderLayer(Conifers.COMMON_JUNIPER_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_COMMON_JUNIPER_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.COMMON_LILLY_PILLY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.COMMON_MYRTLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.COOK_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_COOK_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.CORK_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_CORK_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.PINK_CRABAPPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_PINK_CRABAPPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.RED_CRABAPPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_RED_CRABAPPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.WHITE_CRABAPPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_WHITE_CRABAPPLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.PINK_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_PINK_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.PURPLE_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_PURPLE_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.RED_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_RED_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.WHITE_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_WHITE_CRAPE_MYRTLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.DATE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_DATE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.DOUGLAS_FIR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_DOUGLAS_FIR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.DRAGON_BLOOD_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_DRAGON_BLOOD_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.DURIAN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_DURIAN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.ELDERBERRY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_ELDERBERRY_SAPLING.get(), RenderType.getCutout());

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

        RenderTypeLookup.setRenderLayer(FloweringTrees.HAWTHORN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_HAWTHORN_SAPLING.get(), RenderType.getCutout());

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

        RenderTypeLookup.setRenderLayer(Evergreen.JACKALBERRY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_JACKALBERRY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_JAPANESE_MAPLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.JAPANESE_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_JAPANESE_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.KERMES_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.LARCH_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_LARCH_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.LAUREL_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.LEMON_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_LEMON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.LENGA_ORANGE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.LENGA_RED_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.LENGA_YELLOW_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.LIQUIDAMBAR_SAPLING.get(), RenderType.getCutout());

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

        RenderTypeLookup.setRenderLayer(OrchardTrees.MANGO_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_MANGO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.MARITIME_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.MARULA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_MARULA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.MASSON_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_MASSON_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.MASTIC_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.MESQUITE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_MESQUITE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.MOCK_PRIVET_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.MONKEY_PUZZLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_MONKEY_PUZZLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.MOUNTAIN_HEMLOCK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_MOUNTAIN_HEMLOCK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.MUGO_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_MUGO_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.MULBERRY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_MULBERRY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.NARROW_LEAVED_MOCK_PRIVET_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.NORFOLK_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_NORFOLK_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.NOTHOFAGUS_ANTARCTICA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_NOTHOFAGUS_ANTARCTICA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.OCOTEA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_OCOTEA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.OIL_PALM_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_OIL_PALM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.OLEANDER_DARK_PINK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_OLEANDER_DARK_PINK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.OLEANDER_PINK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_OLEANDER_PINK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.OLEANDER_RED_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_OLEANDER_RED_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.OLEANDER_WHITE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_OLEANDER_WHITE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.ORANGE_OLEANDER_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_ORANGE_OLEANDER_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.YELLOW_OLEANDER_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_YELLOW_OLEANDER_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.OLIVE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_OLIVE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.ORANGE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_ORANGE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.ORCHID_TREE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_ORCHID_TREE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.PATAGONIAN_CYPRESS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.PEACH_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_PEACH_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.PECAN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_PECAN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.PERSIMMON_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_PERSIMMON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.PHOEBE_ZHENNAN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.PINK_IVORY_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_PINK_IVORY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.PINYON_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_PINYON_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.PISTACHIO_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_PISTACHIO_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.PLANE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_PLANE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.ORANGE_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_ORANGE_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.PINK_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_PINK_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.RED_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_RED_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.WHITE_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_WHITE_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.YELLOW_PLUMERIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_YELLOW_PLUMERIA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.POHUTUKAWA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_POHUTUKAWA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.POMEGRANATE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_POMEGRANATE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.PONDEROSA_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_PONDEROSA_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.RAINBOW_EUCALYPTUS_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.REDBAY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.RED_KAPOK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_RED_KAPOK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.RED_MAPLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_RED_MAPLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.RED_OAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_RED_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.RING_CUPPED_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.ROWAN_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_ROWAN_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.ROYAL_POINCIANA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_ROYAL_POINCIANA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.RUBBER_TREE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_RUBBER_TREE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.RUSTY_GUM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.SABAL_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_SABAL_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.SAND_LAUREL_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.SAUSAGE_TREE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_SAUSAGE_TREE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.SCHIMA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.SILVER_BISMARCK_PALM_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_SILVER_BISMARCK_PALM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.SLASH_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_SLASH_PINE_SAPLING.get(), RenderType.getCutout());

        //Deciduous on dryness and cooler seasons
        RenderTypeLookup.setRenderLayer(Deciduous.SOCOTRA_CUCUMBER_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_SOCOTRA_CUCUMBER_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.SOCOTRA_DESERT_ROSE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_SOCOTRA_DESERT_ROSE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(FloweringTrees.SOUTHERN_MAGNOLIA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(FloweringTrees.POTTED_SOUTHERN_MAGNOLIA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.SOUTHERN_WAX_MYRTLE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_SOUTHERN_WAX_MYRTLE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.STARFRUIT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_STARFRUIT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.STONE_OAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.STONE_PINE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_STONE_PINE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.STRAWBERRY_TREE_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_STRAWBERRY_TREE_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.SUBALPINE_FIR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_SUBALPINE_FIR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.SWAMPBAY_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.SWEET_CHESTNUT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_SWEET_CHESTNUT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.SYCAMORE_FIG_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_SYCAMORE_FIG_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.TAHITI_LIME_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_TAHITI_LIME_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.TAMARIND_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_TAMARIND_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.TEAK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_TEAK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.TEA_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_TEA_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.TEREBINTH_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.TROPICAL_ALMOND_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_TROPICAL_ALMOND_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(OrchardTrees.WALNUT_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(OrchardTrees.POTTED_WALNUT_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.WAX_LEAF_PRIVET_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.WAX_PALM_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Evergreen.WEEPING_FIG_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Evergreen.POTTED_WEEPING_FIG_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Deciduous.WEEPING_WILLOW_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Deciduous.POTTED_WEEPING_WILLOW_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.WESTERN_HEMLOCK_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_WESTERN_HEMLOCK_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.WHITE_FIR_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_WHITE_FIR_SAPLING.get(), RenderType.getCutout());

        RenderTypeLookup.setRenderLayer(Conifers.YEW_SAPLING.get(), RenderType.getCutout());
        RenderTypeLookup.setRenderLayer(Conifers.POTTED_YEW_SAPLING.get(), RenderType.getCutout());
    }
}
