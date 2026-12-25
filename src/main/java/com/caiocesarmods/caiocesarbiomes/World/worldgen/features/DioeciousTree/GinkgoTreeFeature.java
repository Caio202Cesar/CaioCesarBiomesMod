package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.DioeciousTree;

import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.TreeGender;
import com.caiocesarmods.caiocesarbiomes.block.TreeClasses.Deciduous;
import com.caiocesarmods.caiocesarbiomes.block.custom.leaves.GinkgoLeaves;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.ISeedReader;
import net.minecraft.world.gen.ChunkGenerator;
import net.minecraft.world.gen.blockstateprovider.SimpleBlockStateProvider;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.feature.Feature;

import java.util.Random;

public class GinkgoTreeFeature extends Feature<BaseTreeFeatureConfig> {
    public GinkgoTreeFeature() {
        super(BaseTreeFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(ISeedReader reader, ChunkGenerator generator, Random rand, BlockPos pos, BaseTreeFeatureConfig config) {
        TreeGender gender = rand.nextBoolean() ? TreeGender.FEMALE : TreeGender.MALE;

        BlockState leaves = Deciduous.GINKGO_LEAVES.get()
                .getDefaultState().with(GinkgoLeaves.GENDER, gender);

        BaseTreeFeatureConfig genderConfig =
                new BaseTreeFeatureConfig.Builder(
                        config.trunkProvider,
                        new SimpleBlockStateProvider(leaves),
                        config.foliagePlacer,
                        config.trunkPlacer,
                        config.minimumSize
                )
                        .setIgnoreVines()
                        .setHeightmap(config.heightmap)
                        .build();

        return Feature.TREE.generate(
                reader,
                generator,
                rand,
                pos,
                genderConfig
        );
    }
}
