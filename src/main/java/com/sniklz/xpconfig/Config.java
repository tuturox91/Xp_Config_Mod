package com.sniklz.xpconfig;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.DoubleValue MOB_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Mobs")
            .defineInRange("mobXpMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue MINING_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Mining Ore")
            .defineInRange("miningXpMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue SMELTING_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Smelting, Blasting, Cooking")
            .defineInRange("smeltingXpMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue FISHING_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Fishing")
            .defineInRange("fishingXpMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue TRADING_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Trading with villager or wandering traders")
            .defineInRange("tradingXpMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue BOTTLE_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from XP Bottle")
            .defineInRange("xpBottleMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue ADVANCEMENTS_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Advancements")
            .defineInRange("advancementsXPMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue GRINDSTONE_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Grindstone")
            .defineInRange("grindstoneXpMultiplier", 1.0, 0.1, 10000.0);

    public static final ModConfigSpec.DoubleValue BREEDING_XP_MULTIPLIER = BUILDER
            .comment("Multiplier for XP dropped from Animals Breeding")
            .defineInRange("breedingXpMultiplier", 1.0, 0.1, 10000.0);

    static final ModConfigSpec SPEC = BUILDER.build();


}
