package com.sofodev.sworddisplay.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import com.sofodev.sworddisplay.blocks.*;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class SDConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ORIGINAL_ENABLED;
    public static final ModConfigSpec.BooleanValue ORIGINAL_DISPLAY;
    public static final ModConfigSpec.BooleanValue ORIGINAL_CASE;
    public static final ModConfigSpec.BooleanValue ORIGINAL_WALL;

    public static final ModConfigSpec.BooleanValue PLAQUE_ENABLED;
    public static final ModConfigSpec.BooleanValue PLAQUE_DISPLAY;
    public static final ModConfigSpec.BooleanValue PLAQUE_CASE;
    public static final ModConfigSpec.BooleanValue PLAQUE_WALL;

    public static final ModConfigSpec.BooleanValue RACK_ENABLED;
    public static final ModConfigSpec.BooleanValue RACK_DISPLAY;
    public static final ModConfigSpec.BooleanValue RACK_CASE;
    public static final ModConfigSpec.BooleanValue RACK_WALL;

    public static final ModConfigSpec.ConfigValue<List<? extends String>> DISABLED_MATERIALS;

    private static final String[] DISPLAY_SUFFIXES = {"_sword_display", "_sword_case", "_wall_display"};
    private static final Map<Block, String> MATERIAL_CACHE = new ConcurrentHashMap<>();
    private static List<? extends String> cachedDisabledSource;
    private static Set<String> cachedDisabled = Set.of();

    static {
        BUILDER.translation("sworddisplay.configuration.original").push("original");
        ORIGINAL_ENABLED = familyEnabled("original");
        ORIGINAL_DISPLAY = enabled("original", "display");
        ORIGINAL_CASE = enabled("original", "case");
        ORIGINAL_WALL = enabled("original", "wall");
        BUILDER.pop();

        BUILDER.translation("sworddisplay.configuration.plaque").push("plaque");
        PLAQUE_ENABLED = familyEnabled("plaque");
        PLAQUE_DISPLAY = enabled("plaque", "display");
        PLAQUE_CASE = enabled("plaque", "case");
        PLAQUE_WALL = enabled("plaque", "wall");
        BUILDER.pop();

        BUILDER.translation("sworddisplay.configuration.rack").push("rack");
        RACK_ENABLED = familyEnabled("rack");
        RACK_DISPLAY = enabled("rack", "display");
        RACK_CASE = enabled("rack", "case");
        RACK_WALL = enabled("rack", "wall");
        BUILDER.pop();

        BUILDER.translation("sworddisplay.configuration.materials").push("materials");
        DISABLED_MATERIALS = BUILDER.translation("sworddisplay.configuration.materials.disabled")
                .comment("Materials to disable across every display family, e.g. [\"dirt\", \"white_wool\"]. Use the material part of the block ID (restart required).")
                .defineListAllowEmpty("disabled", List.of(), () -> "", o -> o instanceof String);
        BUILDER.pop();
    }

    public static final ModConfigSpec SPEC = BUILDER.build();

    private static ModConfigSpec.BooleanValue familyEnabled(String family) {
        return BUILDER.translation("sworddisplay.configuration." + family + ".enabled")
                .comment("Enable all " + family + " blocks and items. Overrides the individual options below (restart required).")
                .define("enabled", true);
    }

    private static ModConfigSpec.BooleanValue enabled(String family, String type) {
        return BUILDER.translation("sworddisplay.configuration." + family + "." + type)
                .comment("Enable " + family + " " + type + " blocks and items (restart required).")
                .define(type, true);
    }

    public static boolean isEnabled(Block block) {
        if (!SPEC.isLoaded()) return true;
        if (isMaterialDisabled(block)) return false;
        return isTypeEnabled(block);
    }

    private static boolean isMaterialDisabled(Block block) {
        List<? extends String> source = DISABLED_MATERIALS.get();
        if (source.isEmpty()) return false;
        if (source != cachedDisabledSource) {
            Set<String> set = new HashSet<>();
            for (String s : source) set.add(s.trim().toLowerCase(Locale.ROOT));
            cachedDisabled = set;
            cachedDisabledSource = source;
        }
        return cachedDisabled.contains(MATERIAL_CACHE.computeIfAbsent(block, SDConfig::materialOf));
    }

    /** Extracts the material from IDs like "stone_bricks_sword_display_rack". */
    private static String materialOf(Block block) {
        String path = BuiltInRegistries.BLOCK.getKey(block).getPath();
        for (String suffix : DISPLAY_SUFFIXES) {
            int i = path.indexOf(suffix);
            if (i > 0) return path.substring(0, i);
        }
        return path;
    }

    private static boolean isTypeEnabled(Block block) {
        if (block instanceof RackWallBlock) return RACK_ENABLED.get() && RACK_WALL.get();
        if (block instanceof RackCaseBlock) return RACK_ENABLED.get() && RACK_CASE.get();
        if (block instanceof RackDisplayBlock) return RACK_ENABLED.get() && RACK_DISPLAY.get();
        if (block instanceof PlaqueWallBlock) return PLAQUE_ENABLED.get() && PLAQUE_WALL.get();
        if (block instanceof PlaqueCaseBlock) return PLAQUE_ENABLED.get() && PLAQUE_CASE.get();
        if (block instanceof PlaqueDisplayBlock) return PLAQUE_ENABLED.get() && PLAQUE_DISPLAY.get();
        if (block instanceof SwordWallDisplayBlock) return ORIGINAL_ENABLED.get() && ORIGINAL_WALL.get();
        if (block instanceof SwordCaseBlock) return ORIGINAL_ENABLED.get() && ORIGINAL_CASE.get();
        if (block instanceof SwordDisplayBlock) return ORIGINAL_ENABLED.get() && ORIGINAL_DISPLAY.get();
        return true;
    }

    private SDConfig() {}
}
