package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.DioeciousTree;

import com.caiocesarmods.caiocesarbiomes.CaioCesarBiomesMod;
import net.minecraft.world.gen.feature.BaseTreeFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModFeature {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(
                    ForgeRegistries.FEATURES,
                    CaioCesarBiomesMod.MOD_ID
            );

    // Instância disponível imediatamente
    public static final DioeciousTreeFeature DIOECIOUS_TREE_INSTANCE =
            new DioeciousTreeFeature();

    // Registro da mesma instância no Forge
    public static final RegistryObject<Feature<BaseTreeFeatureConfig>>
            DIOECIOUS_TREE =
            FEATURES.register(
                    "dioecious_tree",
                    () -> DIOECIOUS_TREE_INSTANCE
            );

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}