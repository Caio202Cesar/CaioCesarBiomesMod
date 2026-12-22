package com.caiocesarmods.caiocesarbiomes;

import com.caiocesarmods.caiocesarbiomes.block.custom.Saplings.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.TallPlants.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.Vines.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.crops.BlackCurrantCropBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.crops.CalabashCropBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.crops.FennelCropBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.crops.RedCurrantCropBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.fruiting.*;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.FicusRootsPlantBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.SocotraCucumberLeavesVineBlock;
import com.caiocesarmods.caiocesarbiomes.block.custom.plants.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = {Dist.CLIENT}
)

public class CaiocesarbiomesModBlocks$BlocksClientSideHandler {
    public CaiocesarbiomesModBlocks$BlocksClientSideHandler() {}

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        ModSaplings.registerRenderLayer();

        DesertRosePlant.registerRenderLayer();
        CreepingFigVine.registerRenderLayer();
        SpanishMoss.registerRenderLayer();
        MediterraneanFlower.registerRenderLayer();
        SubtropicalForestPlant.registerRenderLayer();
        ModTallPlant.registerRenderLayer();
        ModGrasses.registerRenderLayer();
        MediterraneanBeachFlower.registerRenderLayer();
        CropPlants.registerRenderLayer();
        FicusRootsPlantBlock.registerRenderLayer();
        SocotraCucumberLeavesVineBlock.registerRenderLayer();
        CoconutBunchBlock.registerRenderLayer();
        IvyVine.registerRenderLayer();
        KiwiVine.registerRenderLayer();
        PlantFanBlock.registerRenderLayer();
        PeppercornVine.registerRenderLayer();
        BaldCypressAerialRoot.registerRenderLayer();
        DateBunchBlock.registerRenderLayer();
        BananaFlowerBlock.registerRenderLayer();
        BananaBunchBlock.registerRenderLayer();
        BananaStalkBlock.registerRenderLayer();
        BananaGreenBunchBlock.registerRenderLayer();
        BunchberryPlant.registerRenderLayer();
        ModDesertPlant.registerRenderLayer();
        KiwiGoldVine.registerRenderLayer();
        ChileanBellflowerRed.registerRenderLayer();
        ChileanBellflowerWhite.registerRenderLayer();
        ChileanBellflowerPink.registerRenderLayer();
        ChileanBellflowerMagenta.registerRenderLayer();
        GloriosaLily.registerRenderLayer();
        //Grapevine.registerRenderLayer();
        BeachFlower.registerRenderLayer();

        ModCactuses.registerRenderLayer();

        ResurrectionFernBlock.registerRenderLayer();

        BlueberryBush.registerRenderLayer();
        BlueberryFloweringBush.registerRenderLayer();
        BlueberryFruitingBush.registerRenderLayer();
        InkberryBush.registerRenderLayer();
        CloudberryPlant.registerRenderLayer();
        CalafateBush.registerRenderLayer();
        ChileanGuavaBush.registerRenderLayer();

        RedCurrantCropBlock.registerRenderLayer();
        BlackCurrantCropBlock.registerRenderLayer();
        FennelCropBlock.registerRenderLayer();
        CalabashCropBlock.registerRenderLayer();

        BaobabFruitBlock.registerRenderLayer();
        BaobabFlowerBlock.registerRenderLayer();
        BaobabBudBlock.registerRenderLayer();
        BaobabStalkBlock.registerRenderLayer();

        OilPalmFruitBunchBlock.registerRenderLayer();
    }
}
