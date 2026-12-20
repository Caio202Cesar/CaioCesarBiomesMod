package com.caiocesarmods.caiocesarbiomes.World.worldgen.Biomes;

import com.caiocesarmods.caiocesarbiomes.World.worldgen.Util.BiomeRelationship;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.Util.BiomeRelationshipRegistry;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.Util.MatchMode;
import com.caiocesarmods.caiocesarbiomes.World.worldgen.Util.RelationshipType;
import net.minecraft.world.biome.Biomes;

import static com.caiocesarmods.caiocesarbiomes.World.worldgen.Util.MatchMode.ANY;

public class ModBiomeRelationships {
    public static void register() {

        //Obs.: All beach, edge and oasis must have the particular river registred.

        ///Mediterranean
        //Beaches
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.MEDITERRANEAN_SCRUBLAND_BEACH,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.CONIFEROUS_MEDITERRANEAN_BEACH,
                ModBiomes.MEDITERRANEAN_SAVANNA_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.CORK_OAK_BEACH,
                ModBiomes.MEDITERRANEAN_SAVANNA_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.OLIVE_GROVE_BEACH,
                ModBiomes.MEDITERRANEAN_SAVANNA_RIVER);

        //Oak Woodland
        BiomeRelationshipRegistry.register(
                ModBiomes.MEDITERRANEAN_OAK_WOODLAND,
                ModBiomes.MEDITERRANEAN_OAK_SPARSE_WOODLAND,
                RelationshipType.EDGE,
                4,
                7,
                6,
                0,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.MEDITERRANEAN_OAK_WOODLAND,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.MEDITERRANEAN_OAK_WOODLAND,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.MEDITERRANEAN_OAK_SPARSE_WOODLAND,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.MEDITERRANEAN_OAK_SPARSE_WOODLAND,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_RIVER);

        //Mediterranean Scrubland
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.MEDITERRANEAN_SCRUBLAND,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.MEDITERRANEAN_SCRUBLAND,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_RIVER);

        //Oleander Gardens
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.OLEANDER_GARDENS,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.OLEANDER_GARDENS,
                ModBiomes.MEDITERRANEAN_SCRUBLAND_RIVER);

        //Coniferous (Zone 9)
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.MEDITERRANEAN_PINE_FOREST,
                ModBiomes.CONIFEROUS_MEDITERRANEAN_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.MEDITERRANEAN_PINE_FOREST,
                ModBiomes.MEDITERRANEAN_SAVANNA_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.MEDITERRANEAN_CONIFEROUS_SAVANNA,
                ModBiomes.CONIFEROUS_MEDITERRANEAN_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.MEDITERRANEAN_CONIFEROUS_SAVANNA,
                ModBiomes.MEDITERRANEAN_SAVANNA_RIVER);

        //Zone 9
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.CORK_OAK_SAVANNA,
                ModBiomes.CORK_OAK_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.CORK_OAK_SAVANNA,
                ModBiomes.MEDITERRANEAN_SAVANNA_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.OLIVE_GROVE,
                ModBiomes.OLIVE_GROVE_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.OLIVE_GROVE,
                ModBiomes.MEDITERRANEAN_SAVANNA_RIVER);

        ///Tropical
        //Mangrove beach - "indochina and bangladesh mangroves"
        //Bamboo marsh
        BiomeRelationshipRegistry.register(
                Biomes.BAMBOO_JUNGLE,
                ModBiomes.TROPICAL_BAMBOO_MARSH,
                RelationshipType.SUB_BIOME,
                3,
                0,
                1,
                2,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.TROPICAL_BAMBOO_MARSH,
                ModBiomes.TROPICAL_BAMBOO_MARSH_RIVER); //This is different from the bamboo jungle river.
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.TROPICAL_BAMBOO_MARSH,
                ModBiomes.BAMBOO_TROPICAL_WET_BEACH);

        //Tropical Beaches
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.TROPICAL_SAVANNA_BEACH,
                ModBiomes.SAVANNA_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.TROPICAL_WET_BEACH,
                ModBiomes.JUNGLE_RIVER); //Tropical Mangrove River
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.BAMBOO_TROPICAL_WET_BEACH,
                ModBiomes.TROPICAL_BAMBOO_MARSH_RIVER);

        //Tropical Seasonal Forest
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.TROPICAL_SEASONAL_FOREST,
                ModBiomes.TROPICAL_SAVANNA_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.TROPICAL_SEASONAL_FOREST,
                ModBiomes.SAVANNA_RIVER);

        //Savanna
        BiomeRelationshipRegistry.registerBeach(
                Biomes.SAVANNA,
                ModBiomes.TROPICAL_SAVANNA_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.SAVANNA,
                ModBiomes.SAVANNA_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                Biomes.SAVANNA_PLATEAU,
                ModBiomes.TROPICAL_SAVANNA_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.SAVANNA_PLATEAU,
                ModBiomes.SAVANNA_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                Biomes.SHATTERED_SAVANNA,
                ModBiomes.TROPICAL_SAVANNA_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.SHATTERED_SAVANNA,
                ModBiomes.SAVANNA_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                Biomes.SHATTERED_SAVANNA_PLATEAU,
                ModBiomes.TROPICAL_SAVANNA_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.SHATTERED_SAVANNA_PLATEAU,
                ModBiomes.SAVANNA_RIVER);

        //Jungle
        BiomeRelationshipRegistry.registerBeach(
                Biomes.JUNGLE,
                ModBiomes.TROPICAL_WET_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.JUNGLE,
                ModBiomes.JUNGLE_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                Biomes.JUNGLE_EDGE,
                ModBiomes.TROPICAL_SAVANNA_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.JUNGLE_EDGE,
                ModBiomes.JUNGLE_EDGE_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                Biomes.JUNGLE_HILLS,
                ModBiomes.TROPICAL_WET_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.JUNGLE_HILLS,
                ModBiomes.JUNGLE_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                Biomes.MODIFIED_JUNGLE,
                ModBiomes.TROPICAL_WET_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.MODIFIED_JUNGLE,
                ModBiomes.JUNGLE_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                Biomes.MODIFIED_JUNGLE_EDGE,
                ModBiomes.TROPICAL_SAVANNA_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.MODIFIED_JUNGLE_EDGE,
                ModBiomes.JUNGLE_EDGE_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                Biomes.BAMBOO_JUNGLE,
                ModBiomes.BAMBOO_TROPICAL_WET_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.BAMBOO_JUNGLE,
                ModBiomes.TROPICAL_BAMBOO_MARSH_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                Biomes.BAMBOO_JUNGLE_HILLS,
                ModBiomes.BAMBOO_TROPICAL_WET_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.BAMBOO_JUNGLE_HILLS,
                ModBiomes.TROPICAL_BAMBOO_MARSH_RIVER);

        //Montane Cloud Jungle
        BiomeRelationshipRegistry.register(
                ModBiomes.MONTANE_CLOUD_JUNGLE,
                ModBiomes.JUNGLE_HIGHLAND,
                RelationshipType.EDGE,
                2,
                25,
                6,
                0,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerBeach(ModBiomes.MONTANE_CLOUD_JUNGLE, ModBiomes.TROPICAL_WET_BEACH);
        BiomeRelationshipRegistry.registerRiver(ModBiomes.MONTANE_CLOUD_JUNGLE, ModBiomes.JUNGLE_RIVER);

        //MCJ Foothills
        BiomeRelationshipRegistry.register(
                ModBiomes.JUNGLE_HIGHLAND,
                Biomes.JUNGLE,
                RelationshipType.EDGE,
                2,
                25,
                6,
                0,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerBeach(ModBiomes.JUNGLE_HIGHLAND, ModBiomes.TROPICAL_WET_BEACH);
        BiomeRelationshipRegistry.registerRiver(ModBiomes.JUNGLE_HIGHLAND, ModBiomes.JUNGLE_RIVER);

        //Ficus jungle
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.FICUS_JUNGLE,
                ModBiomes.TROPICAL_WET_BEACH);

        //Tropical islands
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.TROPICAL_PINE_ISLAND,
                ModBiomes.TROPICAL_WET_BEACH);

        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.TROPICAL_ISLAND,
                ModBiomes.TROPICAL_WET_BEACH);

        ///Subtropical
        //Laurel Forest
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.HOT_LAUREL_FOREST,
                ModBiomes.HOT_LAUREL_FOREST_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.HOT_LAUREL_FOREST,
                ModBiomes.HOT_LAUREL_FOREST_RIVER);

        //Laurel jungle
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.LAUREL_JUNGLE,
                ModBiomes.LAUREL_JUNGLE_SUBTROPICAL_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.LAUREL_JUNGLE,
                ModBiomes.LAUREL_JUNGLE_SUBTROPICAL_RIVER);

        BiomeRelationshipRegistry.register(
                ModBiomes.LAUREL_JUNGLE,
                ModBiomes.BAMBOO_SUBTROPICAL_LAUREL_JUNGLE,
                RelationshipType.RARE,
                15,
                15,
                2,
                3,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.BAMBOO_SUBTROPICAL_LAUREL_JUNGLE,
                ModBiomes.LAUREL_JUNGLE_SUBTROPICAL_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.BAMBOO_SUBTROPICAL_LAUREL_JUNGLE,
                ModBiomes.LAUREL_JUNGLE_SUBTROPICAL_RIVER);

        BiomeRelationshipRegistry.register(
                ModBiomes.SUBTROPICAL_EXTREME_HILLS,
                ModBiomes.LAUREL_JUNGLE,
                RelationshipType.EDGE,
                4,
                15,
                6,
                0,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.SUBTROPICAL_EXTREME_HILLS,
                ModBiomes.LAUREL_JUNGLE_SUBTROPICAL_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SUBTROPICAL_EXTREME_HILLS,
                ModBiomes.LAUREL_JUNGLE_SUBTROPICAL_RIVER);
        BiomeRelationshipRegistry.register(
                ModBiomes.SUBTROPICAL_EXTREME_HILLS,
                ModBiomes.BAMBOO_SUBTROPICAL_EXTREME_HILLS,
                RelationshipType.SUB_BIOME,
                3,
                0,
                1,
                2,
                false,
                false,
                null);

        //Evergreen oak forest
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.SUBTROPICAL_EVERGREEN_OAK_FOREST,
                ModBiomes.SUBTROPICAL_EVERGREEN_OAK_FOREST_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SUBTROPICAL_EVERGREEN_OAK_FOREST,
                ModBiomes.SUBTROPICAL_EVERGREEN_OAK_FOREST_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SUBTROPICAL_EVERGREEN_OAK_FOREST_BEACH,
                ModBiomes.SUBTROPICAL_EVERGREEN_OAK_FOREST_RIVER);

        //Humid subtropical pine forest
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.SUBTROPICAL_PINE_FOREST,
                ModBiomes.SUBTROPICAL_PINE_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SUBTROPICAL_PINE_FOREST,
                ModBiomes.SUBTROPICAL_PINE_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SUBTROPICAL_PINE_BEACH,
                ModBiomes.SUBTROPICAL_PINE_RIVER);

        //Eucalyptus Plains
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.EUCALYPTUS_PLAINS,
                ModBiomes.EUCALYPTUS_PLAINS_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.EUCALYPTUS_PLAINS,
                ModBiomes.EUCALYPTUS_PLAINS_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.EUCALYPTUS_PLAINS_BEACH,
                ModBiomes.EUCALYPTUS_PLAINS_RIVER);

        //Chilean Temperate Biomes
        BiomeRelationshipRegistry.register(
                ModBiomes.PEWEN_CONIFEROUS_GROVE,
                ModBiomes.VALDIVIAN_TEMPERATE_RAINFOREST,
                RelationshipType.EDGE,
                4,
                15,
                6,
                0,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.PEWEN_CONIFEROUS_GROVE,
                ModBiomes.VALDIVIAN_TEMPERATE_RAINFOREST_BEACH);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.VALDIVIAN_TEMPERATE_RAINFOREST,
                ModBiomes.VALDIVIAN_TEMPERATE_RAINFOREST_BEACH);

        /// Deserts
        //Temperate Desert
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.TEMPERATE_DESERT,
                ModBiomes.TEMPERATE_DESERT_RIVER);
        BiomeRelationshipRegistry.register(
                ModBiomes.TEMPERATE_DESERT,
                ModBiomes.TEMPERATE_DESERT_OASIS,
                RelationshipType.RARE,
                15,
                15,
                2,
                3,
                false,
                false,
                null);
        //Subtropical Coastal Desert
        BiomeRelationshipRegistry.register(
                ModBiomes.COASTAL_SUBTROPICAL_DESERT,
                ModBiomes.FOG_OASIS,
                RelationshipType.RARE,
                15,
                15,
                2,
                3,
                false,
                false,
                null);
        //Subtropical (vanilla) Desert
        BiomeRelationshipRegistry.registerRiver(
                Biomes.DESERT,
                ModBiomes.SUBTROPICAL_DESERT_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.DESERT_HILLS,
                ModBiomes.SUBTROPICAL_DESERT_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.DESERT_LAKES,
                ModBiomes.SUBTROPICAL_DESERT_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                Biomes.DESERT,
                ModBiomes.SUBTROPICAL_DESERT_BEACH);
        BiomeRelationshipRegistry.registerBeach(
                Biomes.DESERT_HILLS,
                ModBiomes.SUBTROPICAL_DESERT_BEACH);
        BiomeRelationshipRegistry.registerBeach(
                Biomes.DESERT_LAKES,
                ModBiomes.SUBTROPICAL_DESERT_BEACH);
        BiomeRelationshipRegistry.register(
                Biomes.DESERT,
                ModBiomes.SUBTROPICAL_DESERT_OASIS,
                RelationshipType.RARE,
                15,
                15,
                2,
                3,
                false,
                false,
                null);
        BiomeRelationshipRegistry.register(
                Biomes.DESERT_HILLS,
                ModBiomes.SUBTROPICAL_DESERT_OASIS,
                RelationshipType.RARE,
                15,
                15,
                2,
                3,
                false,
                false,
                null);

        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SUBTROPICAL_DESERT_BEACH,
                ModBiomes.SUBTROPICAL_DESERT_RIVER);

        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.SUBTROPICAL_DESERT_OASIS,
                ModBiomes.SUBTROPICAL_DESERT_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SUBTROPICAL_DESERT_OASIS,
                ModBiomes.SUBTROPICAL_DESERT_RIVER);

        /// Badlands
        BiomeRelationshipRegistry.registerRiver(
                Biomes.BADLANDS,
                ModBiomes.BADLANDS_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.BADLANDS_PLATEAU,
                ModBiomes.BADLANDS_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.ERODED_BADLANDS,
                ModBiomes.BADLANDS_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.MODIFIED_BADLANDS_PLATEAU,
                ModBiomes.BADLANDS_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.WOODED_BADLANDS_PLATEAU,
                ModBiomes.BADLANDS_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                Biomes.MODIFIED_WOODED_BADLANDS_PLATEAU,
                ModBiomes.BADLANDS_RIVER);

        /// Moutain
        BiomeRelationshipRegistry.register(
                Biomes.MOUNTAINS,
                Biomes.WOODED_HILLS,
                RelationshipType.EDGE,
                2,
                25,
                6,
                0,
                false,
                false,
                null);

        /// Tundra
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.TUSSOCK_TUNDRA,
                ModBiomes.TUSSOCK_TUNDRA_BEACH);

        /// Brazillian Biomes
        BiomeRelationshipRegistry.register(
                ModBiomes.AMAZON_RAINFOREST,
                ModBiomes.AMAZON_RAINFOREST_EDGE,
                RelationshipType.EDGE,
                4,
                15,
                6,
                0,
                false,
                false,
                null);
       BiomeRelationshipRegistry.registerRiver(
                ModBiomes.AMAZON_RAINFOREST,
                ModBiomes.AMAZON_VARZEA_FOREST);

        //Restinga
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.DUNAS_RESTINGA,
                ModBiomes.RESTINGA_BEACH);

        //Atlantic Forest
        BiomeRelationshipRegistry.register(
                ModBiomes.SERRA_DO_MAR_FOREST,
                ModBiomes.ATLANTIC_FOREST,
                RelationshipType.EDGE,
                4,
                15,
                6,
                0,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SERRA_DO_MAR_FOREST,
                ModBiomes.ATLANTIC_FOREST_RIVER);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.SERRA_DO_MAR_FOREST,
                ModBiomes.ATLANTIC_FOREST_BEACH);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.ATLANTIC_FOREST,
                ModBiomes.ATLANTIC_FOREST_BEACH);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.ATLANTIC_FOREST,
                ModBiomes.ATLANTIC_FOREST_RIVER);

        //Araucaria Forest
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.ARAUCARIA_PLATEAU,
                ModBiomes.SERRA_DO_MAR_COASTAL_FOREST);

        //Pampas
        BiomeRelationshipRegistry.register(
                ModBiomes.PAMPAS_COASTAL_FIELDS,
                ModBiomes.BUTIA_PAMPAS,
                RelationshipType.SUB_BIOME,
                4,
                15,
                10,
                3,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.PAMPAS_COASTAL_FIELDS,
                ModBiomes.PAMPAS_COASTAL_FIELDS_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.PAMPAS_COASTAL_FIELDS,
                ModBiomes.PAMPAS_COASTAL_FIELDS_BEACH);

        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.BUTIA_PAMPAS,
                ModBiomes.PAMPAS_COASTAL_FIELDS_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.BUTIA_PAMPAS,
                ModBiomes.PAMPAS_COASTAL_FIELDS_BEACH);

        BiomeRelationshipRegistry.register(
                ModBiomes.PAMPAS,
                ModBiomes.COXILHAS,
                RelationshipType.SUB_BIOME,
                4,
                15,
                10,
                3,
                false,
                false,
                null);
        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.PAMPAS,
                ModBiomes.PAMPAS_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.PAMPAS,
                ModBiomes.PAMPAS_BEACH);

        BiomeRelationshipRegistry.registerRiver(
                ModBiomes.COXILHAS,
                ModBiomes.PAMPAS_RIVER);
        BiomeRelationshipRegistry.registerBeach(
                ModBiomes.COXILHAS,
                ModBiomes.PAMPAS_BEACH);

        //Cocal Forest
        new BiomeRelationship(
                ModBiomes.CERRADO,
                ModBiomes.COCAL_FOREST,
                RelationshipType.TRANSITIONAL_EDGE,
                1,
                0,
                0,
                2,
                false,
                false,
                MatchMode.ALL,
                ModBiomes.AMAZON_RAINFOREST_EDGE,
                ModBiomes.CAATINGA
        );

        new BiomeRelationship(
                ModBiomes.AMAZON_RAINFOREST_EDGE,
                ModBiomes.COCAL_FOREST,
                RelationshipType.TRANSITIONAL_EDGE,
                1,
                0,
                0,
                1,
                false,
                false,
                ANY,
                ModBiomes.CAATINGA
        );

        /*
        new BiomeRelationship(
                ModBiomes.ARAUCARIA_PLATEAU,
                ModBiomes.GOATBEARD_GRASS_FIELDS,
                RelationshipType.TRANSITIONAL_EDGE,
                1,
                0,
                0,
                1,
                false,
                false,
                ANY,
                ModBiomes.PAMPAS
        );*/
    }
}
