package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.FoliagePlacers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MutableBoundingBox;
import net.minecraft.world.gen.IWorldGenerationReader;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.feature.FeatureSpread;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.foliageplacer.FoliagePlacer;
import net.minecraft.world.gen.foliageplacer.FoliagePlacerType;

import java.util.Random;
import java.util.Set;

public class BeechFoliagePlacer extends FoliagePlacer {
    public BeechFoliagePlacer(FeatureSpread radius, FeatureSpread offset) {super(radius, offset);}

    public static final Codec<BeechFoliagePlacer> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    FeatureSpread.CODEC.fieldOf("radius")
                            .forGetter(fp -> fp.radius),
                    FeatureSpread.CODEC.fieldOf("offset")
                            .forGetter(fp -> fp.offset)
            ).apply(instance, BeechFoliagePlacer::new)
    );

    @Override
    protected FoliagePlacerType<?> getPlacerType() {
        return ModFoliagePlacer.BEECH_FOLIAGE_PLACER.get();
    }

    @Override
    protected void func_230372_a_(IWorldGenerationReader world,
                                  Random rand,
                                  BaseTreeFeatureConfig config,
                                  int trunkHeight,
                                  Foliage foliage,
                                  int foliageHeight,
                                  int radius,
                                  Set<BlockPos> leaves,
                                  int offset,
                                  MutableBoundingBox box) {

        BlockPos center = foliage.func_236763_a_();
        boolean giant = foliage.func_236765_c_();

        int r = radius + 2 + rand.nextInt(2);

        // altura do "ovo"
        for (int y = -3; y <= 2; y++) {

            float yr = Math.abs(y) / 3.0F;

            // diminui o raio nas extremidades
            int layerRadius = (int)(r * (1.0F - yr * 0.45F));

            for (int x = -layerRadius; x <= layerRadius; x++) {
                for (int z = -layerRadius; z <= layerRadius; z++) {

                    double dist =
                            (x * x) / (double)(layerRadius * layerRadius) +
                                    (z * z) / (double)(layerRadius * layerRadius);

                    if (dist <= 1.0D + rand.nextDouble() * 0.15D) {

                        this.func_236753_a_(
                                world,
                                rand,
                                config,
                                center.add(x, y, z),
                                0,
                                leaves,
                                y,
                                giant,
                                box
                        );
                    }
                }
            }
        }
    }

    @Override
    public int func_230374_a_(Random rand, int trunkHeight, BaseTreeFeatureConfig config) {
        return 2;
    }

    @Override
    protected boolean func_230373_a_(Random rand,
                                     int x,
                                     int y,
                                     int z,
                                     int radius,
                                     boolean giantTrunk) {
        return false;
    }
}
