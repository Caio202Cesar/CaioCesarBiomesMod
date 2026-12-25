package com.caiocesarmods.caiocesarbiomes.World.worldgen.features.DioeciousTree;

import com.caiocesarmods.caiocesarbiomes.World.worldgen.features.TreeGender;
import net.minecraft.state.EnumProperty;

public class TreeProperties {

    public static final EnumProperty<TreeGender> GENDER =
            EnumProperty.create("gender", TreeGender.class);
}
