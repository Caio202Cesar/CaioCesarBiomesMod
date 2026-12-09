package com.caiocesarmods.caiocesarbiomes.World.worldgen.Biomes;

import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.world.biome.*;
import net.minecraft.world.gen.feature.structure.StructureFeatures;
import net.minecraft.world.gen.surfacebuilders.ConfiguredSurfaceBuilders;

public class BeachBiomeMaker {
    public static Biome makeModGenericBeachBiome(float depth, float scale, float temperature, float downfall,
                                              int waterColor, int waterFogColor, int fogColor, int skyColor,
                                              boolean isColdBiome, boolean isStoneVariant) {
        MobSpawnInfo.Builder mobspawninfo$builder = new MobSpawnInfo.Builder();

        if (!isStoneVariant && !isColdBiome) {
            mobspawninfo$builder.withSpawner(EntityClassification.CREATURE, new MobSpawnInfo.Spawners(EntityType.TURTLE, 5, 2, 5));
        }

        DefaultBiomeFeatures.withBatsAndHostiles(mobspawninfo$builder);
        BiomeGenerationSettings.Builder biomegenerationsettings$builder = (new BiomeGenerationSettings.Builder()).withSurfaceBuilder(isStoneVariant ? ConfiguredSurfaceBuilders.STONE : ConfiguredSurfaceBuilders.DESERT);
        if (isStoneVariant) {
            DefaultBiomeFeatures.withStrongholdAndMineshaft(biomegenerationsettings$builder);
        } else {
            biomegenerationsettings$builder.withStructure(StructureFeatures.MINESHAFT);
            biomegenerationsettings$builder.withStructure(StructureFeatures.BURIED_TREASURE);
            biomegenerationsettings$builder.withStructure(StructureFeatures.SHIPWRECK_BEACHED);
        }

        biomegenerationsettings$builder.withStructure(isStoneVariant ? StructureFeatures.RUINED_PORTAL_MOUNTAIN : StructureFeatures.RUINED_PORTAL);
        DefaultBiomeFeatures.withCavesAndCanyons(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withLavaAndWaterLakes(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withMonsterRoom(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withCommonOverworldBlocks(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withOverworldOres(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withDisks(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withBadlandsGrass(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withNormalMushroomGeneration(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withLavaAndWaterSprings(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withFrozenTopLayer(biomegenerationsettings$builder);
        return (new Biome.Builder()).precipitation(isColdBiome ? Biome.RainType.SNOW : Biome.RainType.RAIN)
                .category(isStoneVariant ? Biome.Category.NONE : Biome.Category.BEACH)
                .depth(depth).scale(scale).temperature(temperature).downfall(downfall)
                .setEffects((new BiomeAmbience.Builder()).setWaterColor(waterColor)
                        .setWaterFogColor(waterFogColor).setFogColor(fogColor)
                        .withSkyColor(skyColor).setMoodSound(MoodSoundAmbience.DEFAULT_CAVE).build())
                .withMobSpawnSettings(mobspawninfo$builder.build()).withGenerationSettings(biomegenerationsettings$builder.build()).build();
    }
}
