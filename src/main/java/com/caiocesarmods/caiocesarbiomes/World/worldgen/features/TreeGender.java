package com.caiocesarmods.caiocesarbiomes.World.worldgen.features;

import net.minecraft.util.IStringSerializable;

public enum TreeGender implements IStringSerializable {
    MALE("male"),
    FEMALE("female");

    private final String name;

    TreeGender(String name) {
        this.name = name;
    }

    @Override
    public String getString() {
        return this.name;
    }
}
