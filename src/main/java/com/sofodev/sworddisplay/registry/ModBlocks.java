package com.sofodev.sworddisplay.registry;

import com.sofodev.sworddisplay.blocks.*;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

import static com.sofodev.sworddisplay.SwordDisplay.MODID;
import static com.sofodev.sworddisplay.registry.ModItems.ITEMS;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister<BlockEntityType<?>> TILE_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MODID);

    public static final Map<String, BlockAndItemEntry> BLOCK_AND_ITEM_MAP = new HashMap<>();

    static {
        BLOCK_AND_ITEM_MAP.put("gold", new BlockAndItemEntry(Blocks.GOLD_BLOCK, Items.GOLD_INGOT));
        BLOCK_AND_ITEM_MAP.put("iron", new BlockAndItemEntry(Blocks.IRON_BLOCK, Items.IRON_INGOT));
        BLOCK_AND_ITEM_MAP.put("copper", new BlockAndItemEntry(Blocks.COPPER_BLOCK.weathering().unaffected(), Items.COPPER_INGOT));
        BLOCK_AND_ITEM_MAP.put("diamond", new BlockAndItemEntry(Blocks.DIAMOND_BLOCK, Items.DIAMOND));
        BLOCK_AND_ITEM_MAP.put("emerald", new BlockAndItemEntry(Blocks.EMERALD_BLOCK, Items.EMERALD));
        BLOCK_AND_ITEM_MAP.put("amethyst", new BlockAndItemEntry(Blocks.AMETHYST_BLOCK, Items.AMETHYST_SHARD));
        BLOCK_AND_ITEM_MAP.put("obsidian", new BlockAndItemEntry(Blocks.OBSIDIAN, Items.OBSIDIAN));
        BLOCK_AND_ITEM_MAP.put("stone_bricks", new BlockAndItemEntry(Blocks.STONE_BRICKS, Items.STONE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("end_stone_bricks", new BlockAndItemEntry(Blocks.END_STONE_BRICKS, Items.END_STONE));
        BLOCK_AND_ITEM_MAP.put("netherite", new BlockAndItemEntry(Blocks.NETHERITE_BLOCK, Items.NETHERITE_INGOT));
        BLOCK_AND_ITEM_MAP.put("nether_bricks", new BlockAndItemEntry(Blocks.NETHER_BRICKS, Items.NETHER_BRICK));
        BLOCK_AND_ITEM_MAP.put("purpur", new BlockAndItemEntry(Blocks.PURPUR_BLOCK, Items.PURPUR_BLOCK));
        BLOCK_AND_ITEM_MAP.put("quartz", new BlockAndItemEntry(Blocks.QUARTZ_BLOCK, Items.QUARTZ));
        BLOCK_AND_ITEM_MAP.put("lapis", new BlockAndItemEntry(Blocks.LAPIS_BLOCK, Items.LAPIS_LAZULI));
        BLOCK_AND_ITEM_MAP.put("redstone", new BlockAndItemEntry(Blocks.REDSTONE_BLOCK, Items.REDSTONE));
        BLOCK_AND_ITEM_MAP.put("mangrove", new BlockAndItemEntry(Blocks.MANGROVE_PLANKS, Items.MANGROVE_PLANKS));
        BLOCK_AND_ITEM_MAP.put("cherry", new BlockAndItemEntry(Blocks.CHERRY_PLANKS, Items.CHERRY_PLANKS));
        BLOCK_AND_ITEM_MAP.put("crimson", new BlockAndItemEntry(Blocks.CRIMSON_PLANKS, Items.CRIMSON_PLANKS));
        BLOCK_AND_ITEM_MAP.put("oak", new BlockAndItemEntry(Blocks.OAK_PLANKS, Items.OAK_PLANKS));
        BLOCK_AND_ITEM_MAP.put("birch", new BlockAndItemEntry(Blocks.BIRCH_PLANKS, Items.BIRCH_PLANKS));
        BLOCK_AND_ITEM_MAP.put("spruce", new BlockAndItemEntry(Blocks.SPRUCE_PLANKS, Items.SPRUCE_PLANKS));
        BLOCK_AND_ITEM_MAP.put("acacia", new BlockAndItemEntry(Blocks.ACACIA_PLANKS, Items.ACACIA_PLANKS));
        BLOCK_AND_ITEM_MAP.put("jungle", new BlockAndItemEntry(Blocks.JUNGLE_PLANKS, Items.JUNGLE_PLANKS));
        BLOCK_AND_ITEM_MAP.put("dark_oak", new BlockAndItemEntry(Blocks.DARK_OAK_PLANKS, Items.DARK_OAK_PLANKS));
        BLOCK_AND_ITEM_MAP.put("prismarine", new BlockAndItemEntry(Blocks.PRISMARINE, Items.PRISMARINE));
        BLOCK_AND_ITEM_MAP.put("stone", new BlockAndItemEntry(Blocks.STONE, Items.STONE));

        // Additional wood and bamboo (4)
        BLOCK_AND_ITEM_MAP.put("pale_oak", new BlockAndItemEntry(Blocks.PALE_OAK_PLANKS, Items.PALE_OAK_PLANKS));
        BLOCK_AND_ITEM_MAP.put("bamboo", new BlockAndItemEntry(Blocks.BAMBOO_PLANKS, Items.BAMBOO_PLANKS));
        BLOCK_AND_ITEM_MAP.put("warped", new BlockAndItemEntry(Blocks.WARPED_PLANKS, Items.WARPED_PLANKS));
        BLOCK_AND_ITEM_MAP.put("bamboo_mosaic", new BlockAndItemEntry(Blocks.BAMBOO_MOSAIC, Items.BAMBOO_MOSAIC));

        // Natural stone and rock (24)
        BLOCK_AND_ITEM_MAP.put("cobblestone", new BlockAndItemEntry(Blocks.COBBLESTONE, Items.COBBLESTONE));
        BLOCK_AND_ITEM_MAP.put("mossy_cobblestone", new BlockAndItemEntry(Blocks.MOSSY_COBBLESTONE, Items.MOSSY_COBBLESTONE));
        BLOCK_AND_ITEM_MAP.put("granite", new BlockAndItemEntry(Blocks.GRANITE, Items.GRANITE));
        BLOCK_AND_ITEM_MAP.put("polished_granite", new BlockAndItemEntry(Blocks.POLISHED_GRANITE, Items.POLISHED_GRANITE));
        BLOCK_AND_ITEM_MAP.put("diorite", new BlockAndItemEntry(Blocks.DIORITE, Items.DIORITE));
        BLOCK_AND_ITEM_MAP.put("polished_diorite", new BlockAndItemEntry(Blocks.POLISHED_DIORITE, Items.POLISHED_DIORITE));
        BLOCK_AND_ITEM_MAP.put("andesite", new BlockAndItemEntry(Blocks.ANDESITE, Items.ANDESITE));
        BLOCK_AND_ITEM_MAP.put("polished_andesite", new BlockAndItemEntry(Blocks.POLISHED_ANDESITE, Items.POLISHED_ANDESITE));
        BLOCK_AND_ITEM_MAP.put("deepslate", new BlockAndItemEntry(Blocks.DEEPSLATE, Items.DEEPSLATE));
        BLOCK_AND_ITEM_MAP.put("cobbled_deepslate", new BlockAndItemEntry(Blocks.COBBLED_DEEPSLATE, Items.COBBLED_DEEPSLATE));
        BLOCK_AND_ITEM_MAP.put("polished_deepslate", new BlockAndItemEntry(Blocks.POLISHED_DEEPSLATE, Items.POLISHED_DEEPSLATE));
        BLOCK_AND_ITEM_MAP.put("chiseled_deepslate", new BlockAndItemEntry(Blocks.CHISELED_DEEPSLATE, Items.CHISELED_DEEPSLATE));
        BLOCK_AND_ITEM_MAP.put("deepslate_bricks", new BlockAndItemEntry(Blocks.DEEPSLATE_BRICKS, Items.DEEPSLATE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("cracked_deepslate_bricks", new BlockAndItemEntry(Blocks.CRACKED_DEEPSLATE_BRICKS, Items.CRACKED_DEEPSLATE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("deepslate_tiles", new BlockAndItemEntry(Blocks.DEEPSLATE_TILES, Items.DEEPSLATE_TILES));
        BLOCK_AND_ITEM_MAP.put("cracked_deepslate_tiles", new BlockAndItemEntry(Blocks.CRACKED_DEEPSLATE_TILES, Items.CRACKED_DEEPSLATE_TILES));
        BLOCK_AND_ITEM_MAP.put("tuff", new BlockAndItemEntry(Blocks.TUFF, Items.TUFF));
        BLOCK_AND_ITEM_MAP.put("polished_tuff", new BlockAndItemEntry(Blocks.POLISHED_TUFF, Items.POLISHED_TUFF));
        BLOCK_AND_ITEM_MAP.put("chiseled_tuff", new BlockAndItemEntry(Blocks.CHISELED_TUFF, Items.CHISELED_TUFF));
        BLOCK_AND_ITEM_MAP.put("tuff_bricks", new BlockAndItemEntry(Blocks.TUFF_BRICKS, Items.TUFF_BRICKS));
        BLOCK_AND_ITEM_MAP.put("chiseled_tuff_bricks", new BlockAndItemEntry(Blocks.CHISELED_TUFF_BRICKS, Items.CHISELED_TUFF_BRICKS));
        BLOCK_AND_ITEM_MAP.put("calcite", new BlockAndItemEntry(Blocks.CALCITE, Items.CALCITE));
        BLOCK_AND_ITEM_MAP.put("dripstone_block", new BlockAndItemEntry(Blocks.DRIPSTONE_BLOCK, Items.DRIPSTONE_BLOCK));
        BLOCK_AND_ITEM_MAP.put("smooth_stone", new BlockAndItemEntry(Blocks.SMOOTH_STONE, Items.SMOOTH_STONE));

        // Bricks and masonry (12)
        BLOCK_AND_ITEM_MAP.put("bricks", new BlockAndItemEntry(Blocks.BRICKS, Items.BRICKS));
        BLOCK_AND_ITEM_MAP.put("mossy_stone_bricks", new BlockAndItemEntry(Blocks.MOSSY_STONE_BRICKS, Items.MOSSY_STONE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("cracked_stone_bricks", new BlockAndItemEntry(Blocks.CRACKED_STONE_BRICKS, Items.CRACKED_STONE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("chiseled_stone_bricks", new BlockAndItemEntry(Blocks.CHISELED_STONE_BRICKS, Items.CHISELED_STONE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("mud_bricks", new BlockAndItemEntry(Blocks.MUD_BRICKS, Items.MUD_BRICKS));
        BLOCK_AND_ITEM_MAP.put("packed_mud", new BlockAndItemEntry(Blocks.PACKED_MUD, Items.PACKED_MUD));
        BLOCK_AND_ITEM_MAP.put("resin_bricks", new BlockAndItemEntry(Blocks.RESIN_BRICKS, Items.RESIN_BRICKS));
        BLOCK_AND_ITEM_MAP.put("chiseled_resin_bricks", new BlockAndItemEntry(Blocks.CHISELED_RESIN_BRICKS, Items.CHISELED_RESIN_BRICKS));
        BLOCK_AND_ITEM_MAP.put("red_nether_bricks", new BlockAndItemEntry(Blocks.RED_NETHER_BRICKS, Items.RED_NETHER_BRICKS));
        BLOCK_AND_ITEM_MAP.put("cracked_nether_bricks", new BlockAndItemEntry(Blocks.CRACKED_NETHER_BRICKS, Items.CRACKED_NETHER_BRICKS));
        BLOCK_AND_ITEM_MAP.put("chiseled_nether_bricks", new BlockAndItemEntry(Blocks.CHISELED_NETHER_BRICKS, Items.CHISELED_NETHER_BRICKS));
        BLOCK_AND_ITEM_MAP.put("end_stone", new BlockAndItemEntry(Blocks.END_STONE, Items.END_STONE));

        // Sandstone and quartz (9)
        BLOCK_AND_ITEM_MAP.put("sandstone", new BlockAndItemEntry(Blocks.SANDSTONE, Items.SANDSTONE));
        BLOCK_AND_ITEM_MAP.put("cut_sandstone", new BlockAndItemEntry(Blocks.CUT_SANDSTONE, Items.CUT_SANDSTONE));
        BLOCK_AND_ITEM_MAP.put("chiseled_sandstone", new BlockAndItemEntry(Blocks.CHISELED_SANDSTONE, Items.CHISELED_SANDSTONE));
        BLOCK_AND_ITEM_MAP.put("red_sandstone", new BlockAndItemEntry(Blocks.RED_SANDSTONE, Items.RED_SANDSTONE));
        BLOCK_AND_ITEM_MAP.put("cut_red_sandstone", new BlockAndItemEntry(Blocks.CUT_RED_SANDSTONE, Items.CUT_RED_SANDSTONE));
        BLOCK_AND_ITEM_MAP.put("chiseled_red_sandstone", new BlockAndItemEntry(Blocks.CHISELED_RED_SANDSTONE, Items.CHISELED_RED_SANDSTONE));
        BLOCK_AND_ITEM_MAP.put("chiseled_quartz_block", new BlockAndItemEntry(Blocks.CHISELED_QUARTZ_BLOCK, Items.CHISELED_QUARTZ_BLOCK));
        BLOCK_AND_ITEM_MAP.put("quartz_bricks", new BlockAndItemEntry(Blocks.QUARTZ_BRICKS, Items.QUARTZ_BRICKS));
        BLOCK_AND_ITEM_MAP.put("quartz_pillar", new BlockAndItemEntry(Blocks.QUARTZ_PILLAR, Items.QUARTZ_PILLAR));

        // Natural earth (8)
        BLOCK_AND_ITEM_MAP.put("dirt", new BlockAndItemEntry(Blocks.DIRT, Items.DIRT));
        BLOCK_AND_ITEM_MAP.put("coarse_dirt", new BlockAndItemEntry(Blocks.COARSE_DIRT, Items.COARSE_DIRT));
        BLOCK_AND_ITEM_MAP.put("rooted_dirt", new BlockAndItemEntry(Blocks.ROOTED_DIRT, Items.ROOTED_DIRT));
        BLOCK_AND_ITEM_MAP.put("mud", new BlockAndItemEntry(Blocks.MUD, Items.MUD));
        BLOCK_AND_ITEM_MAP.put("clay", new BlockAndItemEntry(Blocks.CLAY, Items.CLAY));
        BLOCK_AND_ITEM_MAP.put("gravel", new BlockAndItemEntry(Blocks.GRAVEL, Items.GRAVEL));
        BLOCK_AND_ITEM_MAP.put("sand", new BlockAndItemEntry(Blocks.SAND, Items.SAND));
        BLOCK_AND_ITEM_MAP.put("red_sand", new BlockAndItemEntry(Blocks.RED_SAND, Items.RED_SAND));

        // Ores and raw resources (22)
        BLOCK_AND_ITEM_MAP.put("coal_block", new BlockAndItemEntry(Blocks.COAL_BLOCK, Items.COAL_BLOCK));
        BLOCK_AND_ITEM_MAP.put("raw_iron_block", new BlockAndItemEntry(Blocks.RAW_IRON_BLOCK, Items.RAW_IRON_BLOCK));
        BLOCK_AND_ITEM_MAP.put("raw_copper_block", new BlockAndItemEntry(Blocks.RAW_COPPER_BLOCK, Items.RAW_COPPER_BLOCK));
        BLOCK_AND_ITEM_MAP.put("raw_gold_block", new BlockAndItemEntry(Blocks.RAW_GOLD_BLOCK, Items.RAW_GOLD_BLOCK));
        BLOCK_AND_ITEM_MAP.put("coal_ore", new BlockAndItemEntry(Blocks.COAL_ORE, Items.COAL_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_coal_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_COAL_ORE, Items.DEEPSLATE_COAL_ORE));
        BLOCK_AND_ITEM_MAP.put("iron_ore", new BlockAndItemEntry(Blocks.IRON_ORE, Items.IRON_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_iron_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_IRON_ORE, Items.DEEPSLATE_IRON_ORE));
        BLOCK_AND_ITEM_MAP.put("copper_ore", new BlockAndItemEntry(Blocks.COPPER_ORE, Items.COPPER_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_copper_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_COPPER_ORE, Items.DEEPSLATE_COPPER_ORE));
        BLOCK_AND_ITEM_MAP.put("gold_ore", new BlockAndItemEntry(Blocks.GOLD_ORE, Items.GOLD_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_gold_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_GOLD_ORE, Items.DEEPSLATE_GOLD_ORE));
        BLOCK_AND_ITEM_MAP.put("redstone_ore", new BlockAndItemEntry(Blocks.REDSTONE_ORE, Items.REDSTONE_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_redstone_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_REDSTONE_ORE, Items.DEEPSLATE_REDSTONE_ORE));
        BLOCK_AND_ITEM_MAP.put("lapis_ore", new BlockAndItemEntry(Blocks.LAPIS_ORE, Items.LAPIS_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_lapis_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_LAPIS_ORE, Items.DEEPSLATE_LAPIS_ORE));
        BLOCK_AND_ITEM_MAP.put("diamond_ore", new BlockAndItemEntry(Blocks.DIAMOND_ORE, Items.DIAMOND_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_diamond_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_DIAMOND_ORE, Items.DEEPSLATE_DIAMOND_ORE));
        BLOCK_AND_ITEM_MAP.put("emerald_ore", new BlockAndItemEntry(Blocks.EMERALD_ORE, Items.EMERALD_ORE));
        BLOCK_AND_ITEM_MAP.put("deepslate_emerald_ore", new BlockAndItemEntry(Blocks.DEEPSLATE_EMERALD_ORE, Items.DEEPSLATE_EMERALD_ORE));
        BLOCK_AND_ITEM_MAP.put("nether_gold_ore", new BlockAndItemEntry(Blocks.NETHER_GOLD_ORE, Items.NETHER_GOLD_ORE));
        BLOCK_AND_ITEM_MAP.put("nether_quartz_ore", new BlockAndItemEntry(Blocks.NETHER_QUARTZ_ORE, Items.NETHER_QUARTZ_ORE));

        // Copper variants (11)
        BLOCK_AND_ITEM_MAP.put("exposed_copper", new BlockAndItemEntry(Blocks.COPPER_BLOCK.weathering().exposed(), Items.COPPER_BLOCK.weathering().exposed()));
        BLOCK_AND_ITEM_MAP.put("weathered_copper", new BlockAndItemEntry(Blocks.COPPER_BLOCK.weathering().weathered(), Items.COPPER_BLOCK.weathering().weathered()));
        BLOCK_AND_ITEM_MAP.put("oxidized_copper", new BlockAndItemEntry(Blocks.COPPER_BLOCK.weathering().oxidized(), Items.COPPER_BLOCK.weathering().oxidized()));
        BLOCK_AND_ITEM_MAP.put("cut_copper", new BlockAndItemEntry(Blocks.CUT_COPPER.weathering().unaffected(), Items.CUT_COPPER.weathering().unaffected()));
        BLOCK_AND_ITEM_MAP.put("exposed_cut_copper", new BlockAndItemEntry(Blocks.CUT_COPPER.weathering().exposed(), Items.CUT_COPPER.weathering().exposed()));
        BLOCK_AND_ITEM_MAP.put("weathered_cut_copper", new BlockAndItemEntry(Blocks.CUT_COPPER.weathering().weathered(), Items.CUT_COPPER.weathering().weathered()));
        BLOCK_AND_ITEM_MAP.put("oxidized_cut_copper", new BlockAndItemEntry(Blocks.CUT_COPPER.weathering().oxidized(), Items.CUT_COPPER.weathering().oxidized()));
        BLOCK_AND_ITEM_MAP.put("chiseled_copper", new BlockAndItemEntry(Blocks.CHISELED_COPPER.weathering().unaffected(), Items.CHISELED_COPPER.weathering().unaffected()));
        BLOCK_AND_ITEM_MAP.put("exposed_chiseled_copper", new BlockAndItemEntry(Blocks.CHISELED_COPPER.weathering().exposed(), Items.CHISELED_COPPER.weathering().exposed()));
        BLOCK_AND_ITEM_MAP.put("weathered_chiseled_copper", new BlockAndItemEntry(Blocks.CHISELED_COPPER.weathering().weathered(), Items.CHISELED_COPPER.weathering().weathered()));
        BLOCK_AND_ITEM_MAP.put("oxidized_chiseled_copper", new BlockAndItemEntry(Blocks.CHISELED_COPPER.weathering().oxidized(), Items.CHISELED_COPPER.weathering().oxidized()));

        // Nether and End (16)
        BLOCK_AND_ITEM_MAP.put("netherrack", new BlockAndItemEntry(Blocks.NETHERRACK, Items.NETHERRACK));
        BLOCK_AND_ITEM_MAP.put("soul_sand", new BlockAndItemEntry(Blocks.SOUL_SAND, Items.SOUL_SAND));
        BLOCK_AND_ITEM_MAP.put("soul_soil", new BlockAndItemEntry(Blocks.SOUL_SOIL, Items.SOUL_SOIL));
        BLOCK_AND_ITEM_MAP.put("smooth_basalt", new BlockAndItemEntry(Blocks.SMOOTH_BASALT, Items.SMOOTH_BASALT));
        BLOCK_AND_ITEM_MAP.put("blackstone", new BlockAndItemEntry(Blocks.BLACKSTONE, Items.BLACKSTONE));
        BLOCK_AND_ITEM_MAP.put("polished_blackstone", new BlockAndItemEntry(Blocks.POLISHED_BLACKSTONE, Items.POLISHED_BLACKSTONE));
        BLOCK_AND_ITEM_MAP.put("chiseled_polished_blackstone", new BlockAndItemEntry(Blocks.CHISELED_POLISHED_BLACKSTONE, Items.CHISELED_POLISHED_BLACKSTONE));
        BLOCK_AND_ITEM_MAP.put("polished_blackstone_bricks", new BlockAndItemEntry(Blocks.POLISHED_BLACKSTONE_BRICKS, Items.POLISHED_BLACKSTONE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("cracked_polished_blackstone_bricks", new BlockAndItemEntry(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS, Items.CRACKED_POLISHED_BLACKSTONE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("gilded_blackstone", new BlockAndItemEntry(Blocks.GILDED_BLACKSTONE, Items.GILDED_BLACKSTONE));
        BLOCK_AND_ITEM_MAP.put("crimson_nylium", new BlockAndItemEntry(Blocks.CRIMSON_NYLIUM, Items.CRIMSON_NYLIUM));
        BLOCK_AND_ITEM_MAP.put("warped_nylium", new BlockAndItemEntry(Blocks.WARPED_NYLIUM, Items.WARPED_NYLIUM));
        BLOCK_AND_ITEM_MAP.put("nether_wart_block", new BlockAndItemEntry(Blocks.NETHER_WART_BLOCK, Items.NETHER_WART_BLOCK));
        BLOCK_AND_ITEM_MAP.put("warped_wart_block", new BlockAndItemEntry(Blocks.WARPED_WART_BLOCK, Items.WARPED_WART_BLOCK));
        BLOCK_AND_ITEM_MAP.put("shroomlight", new BlockAndItemEntry(Blocks.SHROOMLIGHT, Items.SHROOMLIGHT));
        BLOCK_AND_ITEM_MAP.put("purpur_pillar", new BlockAndItemEntry(Blocks.PURPUR_PILLAR, Items.PURPUR_PILLAR));

        // Ocean and underground (8)
        BLOCK_AND_ITEM_MAP.put("prismarine_bricks", new BlockAndItemEntry(Blocks.PRISMARINE_BRICKS, Items.PRISMARINE_BRICKS));
        BLOCK_AND_ITEM_MAP.put("dark_prismarine", new BlockAndItemEntry(Blocks.DARK_PRISMARINE, Items.DARK_PRISMARINE));
        BLOCK_AND_ITEM_MAP.put("sea_lantern", new BlockAndItemEntry(Blocks.SEA_LANTERN, Items.SEA_LANTERN));
        BLOCK_AND_ITEM_MAP.put("sponge", new BlockAndItemEntry(Blocks.SPONGE, Items.SPONGE));
        BLOCK_AND_ITEM_MAP.put("wet_sponge", new BlockAndItemEntry(Blocks.WET_SPONGE, Items.WET_SPONGE));
        BLOCK_AND_ITEM_MAP.put("moss_block", new BlockAndItemEntry(Blocks.MOSS_BLOCK, Items.MOSS_BLOCK));
        BLOCK_AND_ITEM_MAP.put("pale_moss_block", new BlockAndItemEntry(Blocks.PALE_MOSS_BLOCK, Items.PALE_MOSS_BLOCK));
        BLOCK_AND_ITEM_MAP.put("sculk", new BlockAndItemEntry(Blocks.SCULK, Items.SCULK));

        // Glass and lighting (4)
        BLOCK_AND_ITEM_MAP.put("glass", new BlockAndItemEntry(Blocks.GLASS, Items.GLASS));
        BLOCK_AND_ITEM_MAP.put("tinted_glass", new BlockAndItemEntry(Blocks.TINTED_GLASS, Items.TINTED_GLASS));
        BLOCK_AND_ITEM_MAP.put("glowstone", new BlockAndItemEntry(Blocks.GLOWSTONE, Items.GLOWSTONE));
        BLOCK_AND_ITEM_MAP.put("redstone_lamp", new BlockAndItemEntry(Blocks.REDSTONE_LAMP, Items.REDSTONE_LAMP));

        // Miscellaneous decorative (4)
        BLOCK_AND_ITEM_MAP.put("bookshelf", new BlockAndItemEntry(Blocks.BOOKSHELF, Items.BOOKSHELF));
        BLOCK_AND_ITEM_MAP.put("honeycomb_block", new BlockAndItemEntry(Blocks.HONEYCOMB_BLOCK, Items.HONEYCOMB_BLOCK));
        BLOCK_AND_ITEM_MAP.put("slime_block", new BlockAndItemEntry(Blocks.SLIME_BLOCK, Items.SLIME_BLOCK));
        BLOCK_AND_ITEM_MAP.put("resin_block", new BlockAndItemEntry(Blocks.RESIN_BLOCK, Items.RESIN_BLOCK));

        // Wool (16)
        // Colored families (wool, terracotta, concrete, concrete powder, stained glass, glazed terracotta)
        for (DyeColor color : DyeColor.values()) {
            BLOCK_AND_ITEM_MAP.put(color.getName() + "_wool", new BlockAndItemEntry(Blocks.WOOL.pick(color), Items.WOOL.pick(color)));
            BLOCK_AND_ITEM_MAP.put(color.getName() + "_terracotta", new BlockAndItemEntry(Blocks.DYED_TERRACOTTA.pick(color), Items.DYED_TERRACOTTA.pick(color)));
            BLOCK_AND_ITEM_MAP.put(color.getName() + "_concrete", new BlockAndItemEntry(Blocks.CONCRETE.pick(color), Items.CONCRETE.pick(color)));
            BLOCK_AND_ITEM_MAP.put(color.getName() + "_concrete_powder", new BlockAndItemEntry(Blocks.CONCRETE_POWDER.pick(color), Items.CONCRETE_POWDER.pick(color)));
            BLOCK_AND_ITEM_MAP.put(color.getName() + "_stained_glass", new BlockAndItemEntry(Blocks.STAINED_GLASS.pick(color), Items.STAINED_GLASS.pick(color)));
            BLOCK_AND_ITEM_MAP.put(color.getName() + "_glazed_terracotta", new BlockAndItemEntry(Blocks.GLAZED_TERRACOTTA.pick(color), Items.GLAZED_TERRACOTTA.pick(color)));
        }

        // Terracotta (16)

        // Concrete (16)

        // Concrete powder (16)

        // Stained glass (16)

        // Glazed terracotta (16)
    }


    // List of all registry entries
    public static final List<BlockRegistryEntry> REGISTRY_LIST = new ArrayList<>();
    public static final RegistryHelper registryHelper = new RegistryHelper(REGISTRY_LIST);

    // Original entries are not modified; alternate blocks have independent registry IDs.
    public static final List<StyledBlockEntry> STYLED_ENTRIES = new ArrayList<>();
    public static final List<String> STYLES = List.of("plaque", "rack");

    static {
        registerAll();
    }

    public static void registerAll() {
        BLOCK_AND_ITEM_MAP.forEach((baseName, entry) -> {

            DeferredHolder<Block, Block> display = registerBlockWithItem(
                    baseName + "_sword_display",
                    SwordDisplayBlock::new
            );

            DeferredHolder<Block, Block> swordCase = registerBlockWithItem(
                    baseName + "_sword_case",
                    SwordCaseBlock::new
            );

            DeferredHolder<Block, Block> wallDisplay = registerBlockWithItem(
                    baseName + "_wall_display",
                    SwordWallDisplayBlock::new
            );

            REGISTRY_LIST.add(new BlockRegistryEntry(baseName, new BlockDisplays(display, swordCase, wallDisplay), entry.item(), entry.isWooden()));
            for (String style : STYLES) {
                DeferredHolder<Block, Block> styledDisplay = registerBlockWithItem(baseName + "_sword_display_" + style, style.equals("rack") ? RackDisplayBlock::new : PlaqueDisplayBlock::new);
                DeferredHolder<Block, Block> styledCase = registerBlockWithItem(baseName + "_sword_case_" + style, style.equals("rack") ? RackCaseBlock::new : PlaqueCaseBlock::new);
                DeferredHolder<Block, Block> styledWall = registerBlockWithItem(baseName + "_wall_display_" + style, style.equals("rack") ? RackWallBlock::new : style.equals("plaque") ? PlaqueWallBlock::new : SwordWallDisplayBlock::new);
                STYLED_ENTRIES.add(new StyledBlockEntry(baseName, style, new BlockDisplays(styledDisplay, styledCase, styledWall), entry.item(), entry.isWooden(), new BlockDisplays(display, swordCase, wallDisplay)));
            }
        });
    }

    public static String getBaseName(Block block) {
        String name = BuiltInRegistries.BLOCK.getKey(block).getPath();
        return name.replace("_block", "").replace("_planks", "");
    }

    public static String getBaseNameWithoutDisplay(Block block) {
        return getBaseName(block).replace("_sword_display", "").replace("_sword_case", "");
    }

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SwordDisplayTile>> SWORD_DISPLAY_TYPE = TILE_ENTITIES.register("sword_display",
            () -> new BlockEntityType<>(
                    SwordDisplayTile::new,
                    Stream.concat(REGISTRY_LIST.stream()
                            .flatMap(entry ->
                                    Stream.of(entry.blocks().displayBlock().get(),
                                            entry.blocks().caseBlock().get(),
                                            entry.blocks().wallDisplay().get())),
                            STYLED_ENTRIES.stream().flatMap(entry -> Stream.of(entry.blocks().displayBlock().get(), entry.blocks().caseBlock().get(), entry.blocks().wallDisplay().get())))
                            .toArray(Block[]::new)
            ));


    public static <BLOCK extends Block> DeferredBlock<BLOCK> registerBlockWithItem(
            String name, Function<Block.Properties, BLOCK> blockFactory) {
        DeferredBlock<BLOCK> block = BLOCKS.registerBlock(name, blockFactory, () -> Block.Properties.ofFullCopy(Blocks.STONE));
        ITEMS.registerItem(name, properties -> new SDBlockItem(block.get(), properties.useBlockDescriptionPrefix()));
        return block;
    }


    public record BlockDisplays(DeferredHolder<Block, Block> displayBlock, DeferredHolder<Block, Block> caseBlock,
                                DeferredHolder<Block, Block> wallDisplay){}

    public record BlockRegistryEntry(String key, BlockDisplays blocks,
                                     ItemLike coreMaterial, boolean isWooden) {
    }

    public record StyledBlockEntry(String key, String style, BlockDisplays blocks, ItemLike coreMaterial, boolean isWooden, BlockDisplays originals) {}

    public record BlockAndItemEntry(Block block, Item item) {

        public boolean isWooden() {
            return BuiltInRegistries.BLOCK.getKey(block).getPath().contains("plank");
        }
    }
}
