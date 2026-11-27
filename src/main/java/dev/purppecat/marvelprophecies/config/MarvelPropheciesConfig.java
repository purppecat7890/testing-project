package dev.purppecat.marvelprophecies.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class MarvelPropheciesConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue LOG_DIRT_BLOCK = BUILDER
            .comment("Whether to log the dirt block on common setup")
            .define("logDirtBlock", true);

    public static final ModConfigSpec SPEC = BUILDER.build();
}
