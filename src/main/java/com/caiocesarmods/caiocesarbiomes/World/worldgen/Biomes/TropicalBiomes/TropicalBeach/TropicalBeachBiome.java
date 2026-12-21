package com.caiocesarmods.caiocesarbiomes.World.worldgen.Biomes.TropicalBiomes.TropicalBeach;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import com.caiocesarmods.caiocesarbiomes.Util.ModSoundEvents;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.features.ModDefaultBiomeFeatures;
import net.minecraft.client.audio.BackgroundMusicTracks;
import net.minecraft.entity.EntityClassification;
import net.minecraft.entity.EntityType;
import net.minecraft.util.SoundEvents;
import net.minecraft.world.biome.*;
import net.minecraft.world.gen.feature.structure.StructureFeatures;
import net.minecraft.world.gen.surfacebuilders.ConfiguredSurfaceBuilder;
import net.minecraft.world.gen.surfacebuilders.ConfiguredSurfaceBuilders;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Supplier;

public class TropicalBeachBiome {
    public static final DeferredRegister<Biome> BIOMES
            = DeferredRegister.create(ForgeRegistries.BIOMES, CaioCesarBiomesMod.MOD_ID);

    private static ConfiguredSurfaceBuilder<?> DefaultSurfaceBuilder;
    public static final RegistryObject<Biome> TROPICAL_BEACH = BIOMES.register("tropical_beach",
            () -> makeTropicalBiomeBeach(() -> ConfiguredSurfaceBuilders.DESERT, 0.0F, 0.025F, false));

    public static final RegistryObject<Biome> TROPICAL_SAVANNA_BEACH = BIOMES.register("dry_tropical_beach",
            () -> makeTropicalBiomeBeach(() -> ConfiguredSurfaceBuilders.DESERT, 0.0F, 0.025F, true));

    private static Biome makeTropicalBiomeBeach(final Supplier<ConfiguredSurfaceBuilder<?>> surfaceBuilder,
                                                float depth, float scale, boolean isDryVariant) {

        MobSpawnInfo.Builder mobspawninfo$builder = new MobSpawnInfo.Builder();
        mobspawninfo$builder.withSpawner(EntityClassification.CREATURE, new MobSpawnInfo.Spawners(EntityType.TURTLE, 5, 2, 5));
        mobspawninfo$builder.withSpawner(EntityClassification.CREATURE, new MobSpawnInfo.Spawners(EntityType.PARROT, 10, 5, 7));
        DefaultBiomeFeatures.withBatsAndHostiles(mobspawninfo$builder);

        BiomeGenerationSettings.Builder biomegenerationsettings$builder =
                (new BiomeGenerationSettings.Builder()).withSurfaceBuilder(surfaceBuilder);

        biomegenerationsettings$builder.withStructure(StructureFeatures.BURIED_TREASURE);
        biomegenerationsettings$builder.withStructure(StructureFeatures.SHIPWRECK_BEACHED);
        biomegenerationsettings$builder.withStructure(StructureFeatures.RUINED_PORTAL_OCEAN);

        DefaultBiomeFeatures.withCavesAndCanyons(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withLavaAndWaterLakes(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withMonsterRoom(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withCommonOverworldBlocks(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withOverworldOres(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withDisks(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withWarmFlowers(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withBadlandsGrass(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withNormalMushroomGeneration(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withSugarCaneAndPumpkins(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withLavaAndWaterSprings(biomegenerationsettings$builder);
        DefaultBiomeFeatures.withMelonPatchesAndVines(biomegenerationsettings$builder);

        ModDefaultBiomeFeatures.withTropicalPlants(biomegenerationsettings$builder);
        ModDefaultBiomeFeatures.withTropicalBeachTrees(biomegenerationsettings$builder);
        ModDefaultBiomeFeatures.withTropicalTallPlants(biomegenerationsettings$builder);
        ModDefaultBiomeFeatures.withIpomaeaPesCaprae(biomegenerationsettings$builder);
        ModDefaultBiomeFeatures.withCoconutTrees(biomegenerationsettings$builder);

        if (isDryVariant) {
            ModDefaultBiomeFeatures.withPlumeriaTrees(biomegenerationsettings$builder);
            ModDefaultBiomeFeatures.withCasuarinaTrees(biomegenerationsettings$builder);
            ModDefaultBiomeFeatures.withIndianCoralTrees(biomegenerationsettings$builder);
        }

        return (new Biome.Builder()).precipitation(isDryVariant ? Biome.RainType.NONE : Biome.RainType.RAIN)
                .category(Biome.Category.BEACH).depth(depth).scale(scale)
                .temperature(1.0F).downfall(isDryVariant ? 0.0F : 0.9F)
                .setEffects((new BiomeAmbience.Builder()).setWaterColor(4159204).setWaterFogColor(4159204).withSkyColor(8103167)
                        .withFoliageColor(isDryVariant ? 7441937 : 4110351)
                        .withGrassColor(isDryVariant ? 12564309 : 5877296)
                        .setFogColor(13028309).setAmbientSound(ModSoundEvents.BEACH_AMBIENCE.get())
                        .setMusic(BackgroundMusicTracks.getDefaultBackgroundMusicSelector(SoundEvents.MUSIC_CREATIVE)).build())
                .withMobSpawnSettings(mobspawninfo$builder.build()).withGenerationSettings(biomegenerationsettings$builder.build()).build();
    }

    public static void register(IEventBus eventBus) {
        BIOMES.register(eventBus);
    }
}
