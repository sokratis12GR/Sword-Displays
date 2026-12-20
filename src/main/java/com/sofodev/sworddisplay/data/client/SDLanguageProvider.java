package com.sofodev.sworddisplay.data.client;

import com.sofodev.sworddisplay.SwordDisplay;
import com.sofodev.sworddisplay.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.Arrays;
import java.util.stream.Collectors;

public final class SDLanguageProvider extends LanguageProvider {
    public SDLanguageProvider(PackOutput output) {
        super(output, SwordDisplay.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        for (ModBlocks.BlockRegistryEntry entry : ModBlocks.REGISTRY_LIST) {
            add(entry.blocks().displayBlock().get(), title(entry.key()) + " Sword Display");
            add(entry.blocks().caseBlock().get(), title(entry.key()) + " Sword Case");
            add(entry.blocks().wallDisplay().get(), title(entry.key()) + " Wall Display");
        }

        for (ModBlocks.StyledBlockEntry entry : ModBlocks.STYLED_ENTRIES) {
            String styleName = switch (entry.style()) {
                case "plaque" -> "Plaque";
                case "rack" -> "Rack";
                default -> title(entry.style());
            };
            String name = styleName + " " + title(entry.key());
            add(entry.blocks().displayBlock().get(), name + " Sword Display");
            add(entry.blocks().caseBlock().get(), name + " Sword Case");
            add(entry.blocks().wallDisplay().get(), name + " Wall Display");
        }
        add("tabs.sworddisplay.core", "Sword Displays");
        add("tabs.sworddisplay.plaques", "Weapon Plaques");
        add("tabs.sworddisplay.racks", "Weapon Racks");

        addConfigFamily("original", "Original", "original");
        addConfigFamily("plaque", "Plaques", "plaque");
        addConfigFamily("rack", "Racks", "rack");

        String config = "sworddisplay.configuration.";
        add(config + "title", "Sword Displays Configuration");
        add(config + "section.sworddisplay.common.toml", "Common Settings");
        add(config + "section.sworddisplay.common.toml.title", "Sword Displays Common Settings");
        addCategory(config + "materials", "Materials", "Disable specific materials across every display family.");
        addListOption(config + "materials.disabled", "Disabled Materials", "Materials to disable everywhere, e.g. dirt or white_wool. Use the material part of the block ID (restart required).");

        // Client config
        add(config + "section.sworddisplay.client.toml", "Client Settings");
        add(config + "section.sworddisplay.client.toml.title", "Sword Displays Client Settings");
        String client = config + "client.";
        addCategory(client + "scale", "Weapon Size", "Resize displayed weapons per display style. Applies instantly.");
        addOption(client + "scale.standard", "Floor Displays & Cases", "Size multiplier for weapons on floor displays and cases (original and plaque).");
        addOption(client + "scale.wall", "Wall Displays", "Size multiplier for weapons on original wall displays.");
        addOption(client + "scale.plaque_wall", "Plaque Wall Displays", "Size multiplier for weapons on plaque wall displays.");
        addOption(client + "scale.rack", "Weapon Racks", "Size multiplier for weapons on racks.");
        addCategory(client + "offset", "Weapon Height", "Move displayed weapons up or down, in pixels (1/16 block). Applies instantly.");
        addOption(client + "offset.standard", "Floor Displays & Cases", "Vertical offset in pixels for weapons on floor displays and cases.");
        addOption(client + "offset.wall", "Wall Displays", "Vertical offset in pixels for weapons on wall displays.");
        addOption(client + "offset.rack", "Weapon Racks", "Vertical offset in pixels for weapons on racks.");
        addCategory(client + "animation", "Animation", "Optional idle animations for single-weapon displays.");
        addOption(client + "spin_speed", "Spin Speed", "Idle spin speed in degrees per second. 0 disables spinning.");
        addOption(client + "bob", "Bobbing", "Weapons gently bob up and down.");
        addCategory(client + "performance", "Performance", "Rendering distance and culling options.");
        addOption(client + "render_distance", "Render Distance", "Maximum distance in blocks at which displayed weapons are rendered.");
        addOption(client + "render_off_screen", "Render Off-Screen", "Keep rendering weapons when the display block is outside the view. Disable to improve performance.");

        // Server config
        add(config + "section.sworddisplay.server.toml", "World Settings");
        add(config + "section.sworddisplay.server.toml.title", "Sword Displays World Settings");
        String server = config + "server.";
        addCategory(server + "accepted_items", "Accepted Items", "Choose which items can be placed on displays.");
        addOption(server + "swords", "Swords", "Allow swords on displays.");
        addOption(server + "axes", "Axes", "Allow axes on displays.");
        addOption(server + "tridents", "Tridents", "Allow tridents on displays.");
        addOption(server + "maces", "Maces", "Allow maces on displays.");
        addOption(server + "other_weapons", "Other Weapons", "Allow any other weapon-enchantable item on displays.");
        addOption(server + "any_item", "Any Item", "Allow any item at all on displays. The denied list still applies.");
        addListOption(server + "allowed_items", "Always Allowed Items", "Extra item IDs that can always be displayed, e.g. minecraft:stick.");
        addListOption(server + "denied_items", "Denied Items", "Item IDs that can never be displayed. Takes priority over every other option.");
        addCategory(server + "interaction", "Interaction", "Ownership and redstone behaviour.");
        addOption(server + "owner_only", "Owner Only", "Only the player who placed a weapon can remove or rotate it.");
        addOption(server + "ops_bypass_ownership", "Operators Bypass Ownership", "Operators can remove and rotate weapons owned by other players.");
        addOption(server + "comparator_output", "Comparator Output", "Displays output a comparator signal based on the displayed weapon's durability.");
    }

    private void addCategory(String key, String name, String tooltip) {
        add(key, name);
        add(key + ".button", "Configure " + name);
        add(key + ".tooltip", tooltip);
    }

    private void addOption(String key, String name, String tooltip) {
        add(key, name);
        add(key + ".tooltip", tooltip);
    }

    private void addListOption(String key, String name, String tooltip) {
        addOption(key, name, tooltip);
        add(key + ".button", "Edit " + name);
    }

    private void addConfigFamily(String family, String label, String adjective) {
        add("sworddisplay.configuration." + family, label);
        add("sworddisplay.configuration." + family + ".enabled", "Enable All " + label);
        add("sworddisplay.configuration." + family + ".enabled.tooltip",
                "Enable all " + adjective + " blocks and items. Overrides the individual options below (restart required).");
        add("sworddisplay.configuration." + family + ".display", "Enable Displays");
        add("sworddisplay.configuration." + family + ".display.tooltip",
                "Enable " + adjective + " display blocks and items (restart required).");
        add("sworddisplay.configuration." + family + ".case", "Enable Cases");
        add("sworddisplay.configuration." + family + ".case.tooltip",
                "Enable " + adjective + " case blocks and items (restart required).");
        add("sworddisplay.configuration." + family + ".wall", "Enable Wall Displays");
        add("sworddisplay.configuration." + family + ".wall.tooltip",
                "Enable " + adjective + " wall display blocks and items (restart required).");
    }

    private static String title(String key) {
        return Arrays.stream(key.split("_"))
                .map(part -> Character.toUpperCase(part.charAt(0)) + part.substring(1))
                .collect(Collectors.joining(" "));
    }
}
