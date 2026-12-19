package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.TrunkPlacers;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.Direction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.MutableBoundingBox;
import net.minecraft.world.gen.IWorldGenerationReader;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.foliageplacer.FoliagePlacer;
import net.minecraft.world.gen.trunkplacer.AbstractTrunkPlacer;
import net.minecraft.world.gen.trunkplacer.TrunkPlacerType;

import java.util.List;
import java.util.Random;
import java.util.Set;

public class GiantLiveOakTrunkPlacer extends AbstractTrunkPlacer {
    public static final Codec<GiantLiveOakTrunkPlacer> CODEC =
            RecordCodecBuilder.create(instance ->
                    getAbstractTrunkCodec(instance)
                            .and(Codec.intRange(6, 10)
                                    .fieldOf("branch_count")
                                    .forGetter(tp -> tp.branchCount))
                            .and(Codec.intRange(5, 10)
                                    .fieldOf("branch_length")
                                    .forGetter(tp -> tp.branchLength))
                            .and(Codec.intRange(2, 5)
                                    .fieldOf("secondary_branch_length")
                                    .forGetter(tp -> tp.secondaryBranchLength))
                            .apply(instance, GiantLiveOakTrunkPlacer::new));

    private final int branchCount;
    private final int branchLength;
    private final int secondaryBranchLength;

    public GiantLiveOakTrunkPlacer(int baseHeight,
                                   int heightRandA,
                                   int heightRandB,
                                   int branchCount,
                                   int branchLength,
                                   int secondaryBranchLength) {

        super(baseHeight, heightRandA, heightRandB);

        this.branchCount = branchCount;
        this.branchLength = branchLength;
        this.secondaryBranchLength = secondaryBranchLength;
    }

    @Override
    protected TrunkPlacerType<?> getPlacerType() {
        return ModTrunkPlacers.GIANT_LIVE_OAK;
    }

    @Override
    public List<FoliagePlacer.Foliage> getFoliages(
            IWorldGenerationReader reader,
            Random rand,
            int treeHeight,
            BlockPos pos,
            Set<BlockPos> logs,
            MutableBoundingBox box,
            BaseTreeFeatureConfig config) {

        List<FoliagePlacer.Foliage> foliages = Lists.newArrayList();

        func_236909_a_(reader, pos.down());

        //----------------------------------------
        // 2x2 trunk
        //----------------------------------------

        int trunkTop = treeHeight;

        for (int y = 0; y < trunkTop; y++) {

            BlockPos p = pos.up(y);

            placeLog(reader, rand, p, logs, box, config);
            placeLog(reader, rand, p.east(), logs, box, config);
            placeLog(reader, rand, p.south(), logs, box, config);
            placeLog(reader, rand, p.east().south(), logs, box, config);
        }

        //----------------------------------------
        // Main branches
        //----------------------------------------

        int firstBranch = Math.max(4, (int)(treeHeight * 0.40F));
        int lastBranch  = Math.max(firstBranch + 2, (int)(treeHeight * 0.75F));

        double startAngle = rand.nextDouble() * Math.PI * 2.0D;

        for (int i = 0; i < branchCount; i++) {

            int y = firstBranch;

            if (lastBranch > firstBranch) {
                y += rand.nextInt(lastBranch - firstBranch + 1);
            }

            double angle =
                    startAngle +
                            (Math.PI * 2D * i) / branchCount;

            angle += (rand.nextDouble() - 0.5D) * Math.toRadians(20);

            BlockPos start = pos
                    .up(y)
                    .add(1, 0, 1);

            generateBranch(
                    reader,
                    rand,
                    start,
                    angle,
                    branchLength,
                    logs,
                    box,
                    config,
                    foliages);
        }

        return foliages;
    }

    private void generateBranch(
            IWorldGenerationReader reader,
            Random rand,
            BlockPos start,
            double angle,
            int length,
            Set<BlockPos> logs,
            MutableBoundingBox box,
            BaseTreeFeatureConfig config,
            List<FoliagePlacer.Foliage> foliages) {

        double x = start.getX() + 0.5D;
        double y = start.getY();
        double z = start.getZ() + 0.5D;

        double dx = Math.cos(angle);
        double dz = Math.sin(angle);

        BlockPos lastPos = start;

        for (int step = 0; step < length; step++) {

            //--------------------------------------
            // Gentle upward slope
            //--------------------------------------

            x += dx;
            z += dz;

            if (step < length * 0.45F) {

                if (rand.nextFloat() < 0.35F)
                    y++;

            } else {

                if (rand.nextFloat() < 0.10F)
                    y++;

                if (rand.nextFloat() < 0.05F)
                    y--;
            }

            //--------------------------------------
            // Slight curvature
            //--------------------------------------

            angle += (rand.nextDouble() - 0.5D) * Math.toRadians(8);

            dx = Math.cos(angle);
            dz = Math.sin(angle);

            lastPos = new BlockPos(
                    MathHelper.floor(x),
                    MathHelper.floor(y),
                    MathHelper.floor(z));

            placeLog(reader, rand, lastPos, logs, box, config);

            //--------------------------------------
            // Thick branch base
            //--------------------------------------

            if (step < 3) {

                if (Math.abs(dx) > Math.abs(dz)) {

                    placeLog(reader, rand,
                            lastPos.south(),
                            logs,
                            box,
                            config);

                } else {

                    placeLog(reader, rand,
                            lastPos.east(),
                            logs,
                            box,
                            config);
                }
            }

            //--------------------------------------
            // Secondary branches
            //--------------------------------------

            if (step > 2 &&
                    step < length - 2 &&
                    rand.nextFloat() < 0.28F) {

                double branchAngle =
                        angle +
                                (rand.nextBoolean()
                                        ? Math.toRadians(35)
                                        : -Math.toRadians(35));

                generateSecondaryBranch(
                        reader,
                        rand,
                        lastPos,
                        branchAngle,
                        secondaryBranchLength + rand.nextInt(2),
                        logs,
                        box,
                        config,
                        foliages);
            }
        }

        //--------------------------------------
        // Terminal foliage
        //--------------------------------------

        foliages.add(new FoliagePlacer.Foliage(
                lastPos,
                0,
                false));
    }

    private void generateSecondaryBranch(
            IWorldGenerationReader reader,
            Random rand,
            BlockPos start,
            double angle,
            int length,
            Set<BlockPos> logs,
            MutableBoundingBox box,
            BaseTreeFeatureConfig config,
            List<FoliagePlacer.Foliage> foliages) {

        double x = start.getX() + 0.5D;
        double y = start.getY();
        double z = start.getZ() + 0.5D;

        double dx = Math.cos(angle);
        double dz = Math.sin(angle);

        BlockPos lastPos = start;

        for (int step = 0; step < length; step++) {

            x += dx;
            z += dz;

            // Pequena inclinação para cima
            if (rand.nextFloat() < 0.25F) {
                y++;
            }

            // Curvatura suave
            angle += (rand.nextDouble() - 0.5D) * Math.toRadians(12);

            dx = Math.cos(angle);
            dz = Math.sin(angle);

            lastPos = new BlockPos(
                    MathHelper.floor(x),
                    MathHelper.floor(y),
                    MathHelper.floor(z));

            placeLog(
                    reader,
                    rand,
                    lastPos,
                    logs,
                    box,
                    config);

            // Pequenos raminhos perto da ponta
            if (step >= length - 2 && rand.nextFloat() < 0.60F) {

                Direction side;

                if (Math.abs(dx) > Math.abs(dz)) {
                    side = rand.nextBoolean()
                            ? Direction.NORTH
                            : Direction.SOUTH;
                } else {
                    side = rand.nextBoolean()
                            ? Direction.EAST
                            : Direction.WEST;
                }

                BlockPos twig = lastPos.offset(side);

                placeLog(
                        reader,
                        rand,
                        twig,
                        logs,
                        box,
                        config);

                foliages.add(new FoliagePlacer.Foliage(
                        twig,
                        0,
                        false));
            }
        }

        // Tufo principal
        foliages.add(new FoliagePlacer.Foliage(
                lastPos,
                0,
                false));

        // Alguns tufos adicionais para sobreposição
        if (rand.nextBoolean()) {
            foliages.add(new FoliagePlacer.Foliage(
                    lastPos.up(),
                    0,
                    false));
        }

        if (rand.nextFloat() < 0.5F) {
            foliages.add(new FoliagePlacer.Foliage(
                    lastPos.north(),
                    0,
                    false));
        }

        if (rand.nextFloat() < 0.5F) {
            foliages.add(new FoliagePlacer.Foliage(
                    lastPos.east(),
                    0,
                    false));
        }
    }

    private void placeLog(IWorldGenerationReader reader,
                          Random rand,
                          BlockPos pos,
                          Set<BlockPos> logs,
                          MutableBoundingBox box,
                          BaseTreeFeatureConfig config) {

        func_236911_a_(
                reader,
                rand,
                pos,
                logs,
                box,
                config);
    }
}
