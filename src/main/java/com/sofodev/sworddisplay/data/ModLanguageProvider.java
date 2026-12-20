package com.sofodev.sworddisplay.data;

import com.sofodev.sworddisplay.SwordDisplay;
import com.sofodev.sworddisplay.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;

import static com.sofodev.sworddisplay.registry.ModBlocks.registryHelper;

public class ModLanguageProvider extends LanguageProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, SwordDisplay.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        // Creative tabs
        add("tabs.sworddisplay.core", "Sword Displays");
        add("tabs.sworddisplay.plaques", "Weapon Plaques");
        add("tabs.sworddisplay.racks", "Weapon Racks");

        // Configuration screen
        String config = "sworddisplay.configuration.";
        add(config + "title", "Sword Displays Configuration");
        add(config + "section.sworddisplay.common.toml", "Common Settings");
        add(config + "section.sworddisplay.common.toml.title", "Sword Displays Common Settings");
        addConfigFamily("original", "Original Displays");
        addConfigFamily("plaque", "Weapon Plaques");
        addConfigFamily("rack", "Weapon Racks");
        add(config + "materials", "Materials");
        add(config + "materials.button", "Configure Materials");
        add(config + "materials.tooltip", "Disable specific materials across every display family.");
        add(config + "materials.disabled", "Disabled Materials");
        add(config + "materials.disabled.tooltip", "Materials to disable everywhere, e.g. dirt or white_wool. Use the material part of the block ID (restart required).");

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
        addOption(server + "allowed_items", "Always Allowed Items", "Extra item IDs that can always be displayed, e.g. minecraft:stick.");
        addOption(server + "denied_items", "Denied Items", "Item IDs that can never be displayed. Takes priority over every other option.");
        addCategory(server + "interaction", "Interaction", "Ownership and redstone behaviour.");
        addOption(server + "owner_only", "Owner Only", "Only the player who placed a weapon can remove or rotate it.");
        addOption(server + "ops_bypass_ownership", "Operators Bypass Ownership", "Operators can remove and rotate weapons owned by other players.");
        addOption(server + "comparator_output", "Comparator Output", "Displays output a comparator signal based on the displayed weapon's durability.");

        List<ModBlocks.BlockRegistryEntry> entries = registryHelper.getRegistryList(); // assuming getter exists
        for (ModBlocks.BlockRegistryEntry entry : entries) {
            DeferredHolder<Block, Block> caseBlock = entry.blocks().caseBlock();
            DeferredHolder<Block, Block> displayBlock = entry.blocks().displayBlock();
            DeferredHolder<Block, Block> wallBlock = entry.blocks().wallDisplay();
            add(caseBlock.get(), toTitleCase(entry.key()) + " Sword Case");
            add(displayBlock.get(), toTitleCase(entry.key()) + " Sword Display");
            add(wallBlock.get(), toTitleCase(entry.key()) + " Wall Display");
        }

        for (ModBlocks.StyledBlockEntry entry : ModBlocks.STYLED_ENTRIES) {
            String stylePrefix = toTitleCase(entry.style());
            DeferredHolder<Block, Block> caseBlock = entry.blocks().caseBlock();
            DeferredHolder<Block, Block> displayBlock = entry.blocks().displayBlock();
            DeferredHolder<Block, Block> wallBlock = entry.blocks().wallDisplay();
            add(caseBlock.get(), stylePrefix + " " + toTitleCase(entry.key()) + " Sword Case");
            add(displayBlock.get(), stylePrefix + " " + toTitleCase(entry.key()) + " Sword Display");
            add(wallBlock.get(), stylePrefix + " " + toTitleCase(entry.key()) + " Wall Display");
        }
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

    private void addConfigFamily(String family, String name) {
        String key = "sworddisplay.configuration." + family;
        add(key, name);
        add(key + ".button", "Configure " + name);
        add(key + ".tooltip", "Settings for " + name + ".");
        add(key + ".enabled", "Enable All " + name);
        add(key + ".enabled.tooltip", "Enable all " + name + ". Overrides the individual options below (restart required).");
        addConfigType(key, "display", "Sword Displays", name);
        addConfigType(key, "case", "Sword Cases", name);
        addConfigType(key, "wall", "Wall Displays", name);
    }

    private void addConfigType(String familyKey, String type, String typeName, String familyName) {
        add(familyKey + "." + type, typeName);
        add(familyKey + "." + type + ".tooltip", "Enable " + typeName + " for " + familyName + " (restart required).");
    }

    private static String toTitleCase(String input) {
        String[] parts = input.split("_");
        StringBuilder result = new StringBuilder();
        for (String part : parts) {
            if (!part.isEmpty()) {
                result.append(Character.toUpperCase(part.charAt(0)))
                        .append(part.substring(1))
                        .append(" ");
            }
        }
        return result.toString().trim();
    }
}