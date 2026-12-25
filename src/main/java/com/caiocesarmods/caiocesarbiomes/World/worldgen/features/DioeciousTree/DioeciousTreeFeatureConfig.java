package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.DioeciousTree;

import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.TreeGender;
import net.minecraft.world.gen.blockstateprovider.BlockStateProvider;
import net.minecraft.state.EnumProperty;
import net.minecraft.world.gen.Heightmap;
import net.minecraft.world.gen.feature.AbstractFeatureSizeType;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.foliageplacer.FoliagePlacer;
import net.minecraft.world.gen.treedecorator.TreeDecorator;
import net.minecraft.world.gen.trunkplacer.AbstractTrunkPlacer;

import java.util.List;

public class DioeciousTreeFeatureConfig extends BaseTreeFeatureConfig {

    public final EnumProperty<TreeGender> genderProperty;

    public DioeciousTreeFeatureConfig(
            BlockStateProvider trunkProvider,
            BlockStateProvider leavesProvider,
            FoliagePlacer foliagePlacer,
            AbstractTrunkPlacer trunkPlacer,
            AbstractFeatureSizeType minimumSize,
            List<TreeDecorator> decorators,
            int maxWaterDepth,
            EnumProperty<TreeGender> genderProperty,
            boolean ignoreVines,
            Heightmap.Type heightmap
    ) {
        super(
                trunkProvider,
                leavesProvider,
                foliagePlacer,
                trunkPlacer,
                minimumSize,
                decorators,
                maxWaterDepth,
                ignoreVines,
                heightmap
        );

        this.genderProperty = genderProperty;
    }
}
