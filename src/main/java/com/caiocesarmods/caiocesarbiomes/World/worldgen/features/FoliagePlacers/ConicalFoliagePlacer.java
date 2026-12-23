package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.FoliagePlacers;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.MutableBoundingBox;
import net.minecraft.world.gen.IWorldGenerationReader;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.feature.FeatureSpread;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.foliageplacer.FoliagePlacer;
import net.minecraft.world.gen.foliageplacer.FoliagePlacerType;

import java.util.Random;
import java.util.Set;

public class ConicalFoliagePlacer extends FoliagePlacer {
    public static final Codec<ConicalFoliagePlacer> CODEC = RecordCodecBuilder.create(instance ->
            func_242830_b(instance)
                            .and(Codec.FLOAT.fieldOf("exponent")
                                    .orElse(1.2F)
                                    .forGetter(fp -> fp.exponent))
                            .apply(instance, ConicalFoliagePlacer::new));

    private final float exponent;

    public ConicalFoliagePlacer(FeatureSpread radius, FeatureSpread offset, float exponent) {
        super(radius, offset);
        this.exponent = exponent;
    }

    @Override
    protected FoliagePlacerType<?> getPlacerType() {return ModFoliagePlacer.CONICAL_FOLIAGE_PLACER.get();}

    @Override
    protected void func_230372_a_(IWorldGenerationReader world,
                                 Random random,
                                 BaseTreeFeatureConfig config,
                                 int trunkHeight,
                                 Foliage foliage,
                                 int foliageHeight,
                                 int maxRadius,
                                 Set<BlockPos> leaves,
                                 int offset,
                                 MutableBoundingBox box) {

        BlockPos center = foliage.func_236763_a_();

        for (int layer = 0; layer < foliageHeight; layer++) {

            float progress = foliageHeight <= 1
                    ? 1F
                    : (float) layer / (float) (foliageHeight - 1);

            float radius =
                    maxRadius *
                            (float)Math.pow(1.0F - progress, exponent);

            // Small natural variation
            radius += (random.nextFloat() - 0.5F) * 0.25F;

            placeCircularLayer(
                    world,
                    random,
                    config,
                    center.up(offset - layer),
                    radius,
                    leaves,
                    box);
        }
    }

    private void placeCircularLayer(IWorldGenerationReader world,
                                    Random random,
                                    BaseTreeFeatureConfig config,
                                    BlockPos center,
                                    float radius,
                                    Set<BlockPos> leaves,
                                    MutableBoundingBox box) {

        int r = MathHelper.ceil(radius);

        float radiusSq = radius * radius;

        for (int x = -r; x <= r; x++) {
            for (int z = -r; z <= r; z++) {

                float distSq = x * x + z * z;

                if (distSq <= radiusSq) {

                    BlockPos pos = center.add(x, 0, z);

                    // Slight drooping edge
                    if (distSq > radiusSq * 0.75F &&
                            random.nextInt(5) == 0) {
                        pos = pos.down();
                    }

                    placeLeaf(world,
                            random,
                            config,
                            pos,
                            leaves,
                            box);
                }
            }
        }
    }

    @Override
    public int func_230374_a_(Random random,
                             int trunkHeight,
                             BaseTreeFeatureConfig config) {
        return trunkHeight;
    }

    @Override
    protected boolean func_230373_a_(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        return false;
    }

    private void placeLeaf(
            IWorldGenerationReader world,
            Random random,
            BaseTreeFeatureConfig config,
            BlockPos pos,
            Set<BlockPos> leaves,
            MutableBoundingBox box) {

        if (TreeFeature.isReplaceableAt(world, pos)) {

            BlockState state = config.leavesProvider
                    .getBlockState(random, pos);

            if (state.hasProperty(LeavesBlock.PERSISTENT)) {
                state = state.with(LeavesBlock.PERSISTENT, false);
            }

            if (state.hasProperty(LeavesBlock.DISTANCE)) {
                state = state.with(LeavesBlock.DISTANCE, 1);
            }

            world.setBlockState(pos, state, 19);

            leaves.add(pos);
            box.expandTo(new MutableBoundingBox(pos, pos));
        }
    }
}
