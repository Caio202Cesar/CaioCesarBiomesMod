package com.caiocesarmods.caiocesarbiomes.World.worldgen.features;

import java.util.Random;

public class TreeGenderHelper {
    public static TreeGender getRandomGender(Random random) {
        return random.nextBoolean()
                ? TreeGender.MALE : TreeGender.FEMALE;
    }
}
