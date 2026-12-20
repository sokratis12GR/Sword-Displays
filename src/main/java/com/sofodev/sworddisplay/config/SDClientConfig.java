package com.sofodev.sworddisplay.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/** Client-only rendering settings. Changes apply immediately, no restart needed. */
public final class SDClientConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    private static final String KEY = "sworddisplay.configuration.client.";

    public static final ModConfigSpec.DoubleValue STANDARD_SCALE;
    public static final ModConfigSpec.DoubleValue WALL_SCALE;
    public static final ModConfigSpec.DoubleValue PLAQUE_WALL_SCALE;
    public static final ModConfigSpec.DoubleValue RACK_SCALE;

    public static final ModConfigSpec.DoubleValue STANDARD_Y_OFFSET;
    public static final ModConfigSpec.DoubleValue WALL_Y_OFFSET;
    public static final ModConfigSpec.DoubleValue RACK_Y_OFFSET;

    public static final ModConfigSpec.DoubleValue SPIN_SPEED;
    public static final ModConfigSpec.BooleanValue BOB;

    public static final ModConfigSpec.IntValue RENDER_DISTANCE;
    public static final ModConfigSpec.BooleanValue RENDER_OFF_SCREEN;

    static {
        BUILDER.translation(KEY + "scale").push("scale");
        STANDARD_SCALE = scale("standard", "Size multiplier for weapons on floor displays and cases (original and plaque).");
        WALL_SCALE = scale("wall", "Size multiplier for weapons on original wall displays.");
        PLAQUE_WALL_SCALE = scale("plaque_wall", "Size multiplier for weapons on plaque wall displays.");
        RACK_SCALE = scale("rack", "Size multiplier for weapons on racks.");
        BUILDER.pop();

        BUILDER.translation(KEY + "offset").push("offset");
        STANDARD_Y_OFFSET = offset("standard", "Vertical offset in pixels (1/16 block) for weapons on floor displays and cases.");
        WALL_Y_OFFSET = offset("wall", "Vertical offset in pixels for weapons on wall displays.");
        RACK_Y_OFFSET = offset("rack", "Vertical offset in pixels for weapons on racks.");
        BUILDER.pop();

        BUILDER.translation(KEY + "animation").push("animation");
        SPIN_SPEED = BUILDER.translation(KEY + "spin_speed")
                .comment("Idle spin speed in degrees per second for single-weapon displays. 0 disables spinning.")
                .defineInRange("spin_speed", 0.0D, 0.0D, 360.0D);
        BOB = BUILDER.translation(KEY + "bob")
                .comment("Weapons on single-weapon displays gently bob up and down.")
                .define("bob", false);
        BUILDER.pop();

        BUILDER.translation(KEY + "performance").push("performance");
        RENDER_DISTANCE = BUILDER.translation(KEY + "render_distance")
                .comment("Maximum distance in blocks at which displayed weapons are rendered.")
                .defineInRange("render_distance", 256, 16, 512);
        RENDER_OFF_SCREEN = BUILDER.translation(KEY + "render_off_screen")
                .comment("Keep rendering displayed weapons when the display block itself is outside the view. Disable to improve performance.")
                .define("render_off_screen", true);
        BUILDER.pop();
    }

    public static final ModConfigSpec SPEC = BUILDER.build();

    private static ModConfigSpec.DoubleValue scale(String name, String comment) {
        return BUILDER.translation(KEY + "scale." + name).comment(comment).defineInRange(name, 1.0D, 0.25D, 2.0D);
    }

    private static ModConfigSpec.DoubleValue offset(String name, String comment) {
        return BUILDER.translation(KEY + "offset." + name).comment(comment).defineInRange(name, 0.0D, -8.0D, 8.0D);
    }

    public static double get(ModConfigSpec.DoubleValue value, double fallback) {
        return SPEC.isLoaded() ? value.get() : fallback;
    }

    public static boolean get(ModConfigSpec.BooleanValue value, boolean fallback) {
        return SPEC.isLoaded() ? value.get() : fallback;
    }

    public static int get(ModConfigSpec.IntValue value, int fallback) {
        return SPEC.isLoaded() ? value.get() : fallback;
    }

    private SDClientConfig() {}
}
