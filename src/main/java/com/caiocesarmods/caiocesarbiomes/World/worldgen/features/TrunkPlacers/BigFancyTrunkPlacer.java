package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.TrunkPlacers;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.RotatedPillarBlock;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.MutableBoundingBox;
import net.minecraft.world.gen.IWorldGenerationReader;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.feature.TreeFeature;
import net.minecraft.world.gen.foliageplacer.FoliagePlacer;
import net.minecraft.world.gen.trunkplacer.AbstractTrunkPlacer;
import net.minecraft.world.gen.trunkplacer.TrunkPlacerType;

import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

public class BigFancyTrunkPlacer extends AbstractTrunkPlacer {
    public static final Codec<BigFancyTrunkPlacer> CODEC =
            RecordCodecBuilder.create(instance ->
                    getAbstractTrunkCodec(instance).apply(instance, BigFancyTrunkPlacer::new)
            );

    public BigFancyTrunkPlacer(int p_i232054_1_, int p_i232054_2_, int p_i232054_3_) {
        super(p_i232054_1_, p_i232054_2_, p_i232054_3_);
    }

    protected TrunkPlacerType<?> getPlacerType() {
        return ModTrunkPlacers.BIG_FANCY_TRUNK;
    }

    private static final BlockPos[] TRUNK_OFFSETS = new BlockPos[]{
            BlockPos.ZERO,
            new BlockPos(1, 0, 0),
            new BlockPos(0, 0, 1),
            new BlockPos(1, 0, 1)
    };

    private BlockPos getNearestTrunkPos(BlockPos trunkBase, int y, BlockPos target) {
        BlockPos best = new BlockPos(trunkBase.getX(), y, trunkBase.getZ());
        double bestDist = Double.MAX_VALUE;

        for (BlockPos offset : TRUNK_OFFSETS) {
            BlockPos candidate = new BlockPos(
                    trunkBase.getX() + offset.getX(),
                    y,
                    trunkBase.getZ() + offset.getZ()
            );

            double dist = candidate.distanceSq(target);

            if (dist < bestDist) {
                bestDist = dist;
                best = candidate;
            }
        }

        return best;
    }

    public List<FoliagePlacer.Foliage> getFoliages(IWorldGenerationReader reader, Random rand, int treeHeight, BlockPos p_230382_4_,
                                                   Set<BlockPos> p_230382_5_, MutableBoundingBox p_230382_6_,
                                                   BaseTreeFeatureConfig p_230382_7_) {
        int i = 5;
        int j = treeHeight + 2;
        int k = MathHelper.floor((double)j * 0.618D);
        if (!p_230382_7_.forcePlacement) {
            func_236909_a_(reader, p_230382_4_.down());
        }

        double d0 = 1.0D;
        int l = Math.min(1, MathHelper.floor(1.382D + Math.pow(1.0D * (double)j / 13.0D, 2.0D)));
        int i1 = p_230382_4_.getY() + k;
        int j1 = j - 5;
        List<BigFancyTrunkPlacer.Foliage> list = Lists.newArrayList();
        BlockPos top = new BlockPos(
                p_230382_4_.getX() + 1,
                p_230382_4_.getY() + j1,
                p_230382_4_.getZ() + 1
        );

        list.add(new BigFancyTrunkPlacer.Foliage(top, i1));

        for(; j1 >= 0; --j1) {
            float f = this.func_236890_b_(j, j1);
            if (!(f < 0.0F)) {
                for(int k1 = 0; k1 < l; ++k1) {
                    double d1 = 1.0D;
                    double d2 = 1.0D * (double)f * ((double)rand.nextFloat() + 0.328D);
                    double d3 = (double)(rand.nextFloat() * 2.0F) * Math.PI;
                    double centerX = p_230382_4_.getX() + 0.5D;
                    double centerZ = p_230382_4_.getZ() + 0.5D;

                    double x = centerX + d2 * Math.sin(d3);
                    double z = centerZ + d2 * Math.cos(d3);

                    BlockPos blockpos = new BlockPos(
                            x,
                            p_230382_4_.getY() + j1 - 1,
                            z
                    );
                    BlockPos blockpos1 = blockpos.up(5);
                    if (this.func_236887_a_(reader, rand, blockpos, blockpos1, false, p_230382_5_, p_230382_6_, p_230382_7_)) {
                        double dx = centerX - (blockpos.getX() + 0.5D);
                        double dz = centerZ - (blockpos.getZ() + 0.5D);

                        double d6 = blockpos.getY() - Math.sqrt(dx * dx + dz * dz) * 0.381D;
                        int j2 = d6 > (double)i1 ? i1 : (int)d6;
                        BlockPos blockpos2 = this.getNearestTrunkPos(
                                p_230382_4_,
                                j2,
                                blockpos
                        );
                        if (this.func_236887_a_(reader, rand, blockpos2, blockpos, false, p_230382_5_, p_230382_6_, p_230382_7_)) {
                            list.add(new BigFancyTrunkPlacer.Foliage(blockpos, blockpos2.getY()));
                        }
                    }
                }
            }
        }

        for (BlockPos offset : TRUNK_OFFSETS) {
            this.func_236887_a_(
                    reader,
                    rand,
                    p_230382_4_.add(offset),
                    p_230382_4_.add(offset).up(k),
                    true,
                    p_230382_5_,
                    p_230382_6_,
                    p_230382_7_);
        }

        this.func_236886_a_(reader, rand, j, p_230382_4_, list, p_230382_5_, p_230382_6_, p_230382_7_);
        List<FoliagePlacer.Foliage> list1 = Lists.newArrayList();

        for(BigFancyTrunkPlacer.Foliage fancytrunkplacer$foliage : list) {
            if (this.func_236885_a_(j, fancytrunkplacer$foliage.func_236894_a_() - p_230382_4_.getY())) {
                list1.add(fancytrunkplacer$foliage.field_236892_a_);
            }
        }

        return list1;
    }

    private boolean func_236887_a_(IWorldGenerationReader p_236887_1_, Random p_236887_2_, BlockPos p_236887_3_, BlockPos p_236887_4_, boolean p_236887_5_, Set<BlockPos> p_236887_6_, MutableBoundingBox p_236887_7_, BaseTreeFeatureConfig p_236887_8_) {
        if (!p_236887_5_ && Objects.equals(p_236887_3_, p_236887_4_)) {
            return true;
        } else {
            BlockPos blockpos = p_236887_4_.add(-p_236887_3_.getX(), -p_236887_3_.getY(), -p_236887_3_.getZ());
            int i = this.func_236888_a_(blockpos);
            float f = (float)blockpos.getX() / (float)i;
            float f1 = (float)blockpos.getY() / (float)i;
            float f2 = (float)blockpos.getZ() / (float)i;

            for(int j = 0; j <= i; ++j) {
                BlockPos blockpos1 = p_236887_3_.add((double)(0.5F + (float)j * f), (double)(0.5F + (float)j * f1), (double)(0.5F + (float)j * f2));
                if (p_236887_5_) {
                    func_236913_a_(p_236887_1_, blockpos1, p_236887_8_.trunkProvider.getBlockState(p_236887_2_, blockpos1).with(RotatedPillarBlock.AXIS, this.func_236889_a_(p_236887_3_, blockpos1)), p_236887_7_);
                    p_236887_6_.add(blockpos1.toImmutable());
                } else if (!TreeFeature.isLogsAt(p_236887_1_, blockpos1)) {
                    return false;
                }
            }

            return true;
        }
    }

    private int func_236888_a_(BlockPos p_236888_1_) {
        int i = MathHelper.abs(p_236888_1_.getX());
        int j = MathHelper.abs(p_236888_1_.getY());
        int k = MathHelper.abs(p_236888_1_.getZ());
        return Math.max(i, Math.max(j, k));
    }

    private Direction.Axis func_236889_a_(BlockPos p_236889_1_, BlockPos p_236889_2_) {
        Direction.Axis direction$axis = Direction.Axis.Y;
        int i = Math.abs(p_236889_2_.getX() - p_236889_1_.getX());
        int j = Math.abs(p_236889_2_.getZ() - p_236889_1_.getZ());
        int k = Math.max(i, j);
        if (k > 0) {
            if (i == k) {
                direction$axis = Direction.Axis.X;
            } else {
                direction$axis = Direction.Axis.Z;
            }
        }

        return direction$axis;
    }

    private boolean func_236885_a_(int p_236885_1_, int p_236885_2_) {
        return (double)p_236885_2_ >= (double)p_236885_1_ * 0.2D;
    }

    private void func_236886_a_(IWorldGenerationReader p_236886_1_, Random p_236886_2_, int p_236886_3_, BlockPos p_236886_4_,
                                List<BigFancyTrunkPlacer.Foliage> p_236886_5_, Set<BlockPos> p_236886_6_, MutableBoundingBox p_236886_7_,
                                BaseTreeFeatureConfig p_236886_8_) {
        for(BigFancyTrunkPlacer.Foliage fancytrunkplacer$foliage : p_236886_5_) {
            int i = fancytrunkplacer$foliage.func_236894_a_();
            BlockPos blockpos = this.getNearestTrunkPos(
                    p_236886_4_,
                    i,
                    fancytrunkplacer$foliage.field_236892_a_.func_236763_a_());
            if (!blockpos.equals(fancytrunkplacer$foliage.field_236892_a_.func_236763_a_()) && this.func_236885_a_(p_236886_3_, i - p_236886_4_.getY())) {
                this.placeBranch(
                        p_236886_1_,
                        p_236886_2_,
                        blockpos,
                        fancytrunkplacer$foliage.field_236892_a_.func_236763_a_(),
                        p_236886_6_,
                        p_236886_7_,
                        p_236886_8_);
            }
        }
    }

    private int getBranchThickness(BlockPos start, BlockPos end) {
        double length = Math.sqrt(start.distanceSq(end));

        if (length <= 3.0D) {
            return 2;
        } else if (length <= 6.0D) {
            return 1; // 2 logs wide (1×2 or 2×1)
        } else {
            return 0; // single log
        }
    }

    private float func_236890_b_(int p_236890_1_, int p_236890_2_) {
        if ((float)p_236890_2_ < (float)p_236890_1_ * 0.3F) {
            return -1.0F;
        } else {
            float f = (float)p_236890_1_ / 2.0F;
            float f1 = f - (float)p_236890_2_;
            float f2 = MathHelper.sqrt(f * f - f1 * f1);
            if (f1 == 0.0F) {
                f2 = f;
            } else if (Math.abs(f1) >= f) {
                return 0.0F;
            }

            return f2 * 0.5F;
        }
    }

    private void placeBranch(IWorldGenerationReader reader,
                             Random rand,
                             BlockPos start,
                             BlockPos end,
                             Set<BlockPos> logs,
                             MutableBoundingBox box,
                             BaseTreeFeatureConfig config) {

        int thickness = getBranchThickness(start, end);

        if (thickness == 0) {
            this.func_236887_a_(reader, rand, start, end, true, logs, box, config);
            return;
        }

        if (thickness == 1) {
            Direction.Axis axis = this.func_236889_a_(start, end);

            if (axis == Direction.Axis.X) {
                this.func_236887_a_(reader, rand, start, end, true, logs, box, config);
                this.func_236887_a_(reader, rand, start.south(), end.south(), true, logs, box, config);
            } else {
                this.func_236887_a_(reader, rand, start, end, true, logs, box, config);
                this.func_236887_a_(reader, rand, start.east(), end.east(), true, logs, box, config);
            }

            return;
        }

        for (BlockPos offset : TRUNK_OFFSETS) {
            this.func_236887_a_(
                    reader,
                    rand,
                    start.add(offset),
                    end.add(offset),
                    true,
                    logs,
                    box,
                    config
            );
        }
    }

    static class Foliage {
        private final FoliagePlacer.Foliage field_236892_a_;
        private final int field_236893_b_;

        public Foliage(BlockPos p_i232055_1_, int p_i232055_2_) {
            this.field_236892_a_ = new FoliagePlacer.Foliage(p_i232055_1_, 0, false);
            this.field_236893_b_ = p_i232055_2_;
        }

        public int func_236894_a_() {
            return this.field_236893_b_;
        }
    }
}