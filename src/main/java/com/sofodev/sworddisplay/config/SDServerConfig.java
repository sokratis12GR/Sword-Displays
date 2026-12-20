package com.sofodev.sworddisplay.config;

import com.sofodev.sworddisplay.blocks.SwordDisplayBlock;
import com.sofodev.sworddisplay.blocks.SwordDisplayTile;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.Permissions;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;

/** Per-world gameplay settings. Stored in the world's serverconfig folder and synced to clients. */
public final class SDServerConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    private static final String KEY = "sworddisplay.configuration.server.";

    public static final ModConfigSpec.BooleanValue ACCEPT_SWORDS;
    public static final ModConfigSpec.BooleanValue ACCEPT_AXES;
    public static final ModConfigSpec.BooleanValue ACCEPT_TRIDENTS;
    public static final ModConfigSpec.BooleanValue ACCEPT_MACES;
    public static final ModConfigSpec.BooleanValue ACCEPT_OTHER_WEAPONS;
    public static final ModConfigSpec.BooleanValue ACCEPT_ANY_ITEM;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> ALLOWED_ITEMS;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> DENIED_ITEMS;

    public static final ModConfigSpec.BooleanValue OWNER_ONLY;
    public static final ModConfigSpec.BooleanValue OPS_BYPASS_OWNERSHIP;
    public static final ModConfigSpec.BooleanValue COMPARATOR_OUTPUT;

    static {
        BUILDER.translation(KEY + "accepted_items").push("accepted_items");
        ACCEPT_SWORDS = bool("swords", true, "Allow swords (#minecraft:swords and #sworddisplay:swords) on displays.");
        ACCEPT_AXES = bool("axes", true, "Allow axes (#minecraft:axes) on displays.");
        ACCEPT_TRIDENTS = bool("tridents", true, "Allow tridents (#minecraft:enchantable/trident) on displays.");
        ACCEPT_MACES = bool("maces", true, "Allow maces (#minecraft:enchantable/mace) on displays.");
        ACCEPT_OTHER_WEAPONS = bool("other_weapons", true, "Allow any other item in #minecraft:enchantable/weapon on displays.");
        ACCEPT_ANY_ITEM = bool("any_item", false, "Allow any item at all on displays. The denied list still applies.");
        ALLOWED_ITEMS = BUILDER.translation(KEY + "allowed_items")
                .comment("Extra item IDs that can always be displayed, e.g. \"minecraft:stick\".")
                .defineListAllowEmpty("allowed_items", List.of(), () -> "", SDServerConfig::isItemId);
        DENIED_ITEMS = BUILDER.translation(KEY + "denied_items")
                .comment("Item IDs that can never be displayed. Takes priority over every other option.")
                .defineListAllowEmpty("denied_items", List.of(), () -> "", SDServerConfig::isItemId);
        BUILDER.pop();

        BUILDER.translation(KEY + "interaction").push("interaction");
        OWNER_ONLY = bool("owner_only", true, "Only the player who placed a weapon can remove or rotate it.");
        OPS_BYPASS_OWNERSHIP = bool("ops_bypass_ownership", false, "Operators can remove and rotate weapons owned by other players.");
        COMPARATOR_OUTPUT = bool("comparator_output", true, "Displays output a comparator signal based on the displayed weapon's durability.");
        BUILDER.pop();
    }

    public static final ModConfigSpec SPEC = BUILDER.build();

    private static ModConfigSpec.BooleanValue bool(String name, boolean def, String comment) {
        return BUILDER.translation(KEY + name).comment(comment).define(name, def);
    }

    private static boolean isItemId(Object o) {
        return o instanceof String s && Identifier.tryParse(s) != null;
    }

    private static boolean listContains(List<? extends String> list, String id) {
        for (String entry : list) if (entry.trim().equals(id)) return true;
        return false;
    }

    /** Whether the given stack may be put on a display. */
    public static boolean canDisplay(ItemStack stack) {
        if (stack.isEmpty()) return false;
        if (!SPEC.isLoaded()) {
            return stack.is(SwordDisplayBlock.SWORDS) || stack.is(ItemTags.SWORDS) || stack.is(ItemTags.WEAPON_ENCHANTABLE) || stack.is(ItemTags.AXES);
        }
        String id = BuiltInRegistries.ITEM.getKey(stack.getItem()).toString();
        if (listContains(DENIED_ITEMS.get(), id)) return false;
        if (ACCEPT_ANY_ITEM.get() || listContains(ALLOWED_ITEMS.get(), id)) return true;
        if (ACCEPT_SWORDS.get() && (stack.is(ItemTags.SWORDS) || stack.is(SwordDisplayBlock.SWORDS))) return true;
        if (ACCEPT_AXES.get() && stack.is(ItemTags.AXES)) return true;
        if (ACCEPT_TRIDENTS.get() && stack.is(ItemTags.TRIDENT_ENCHANTABLE)) return true;
        if (ACCEPT_MACES.get() && stack.is(ItemTags.MACE_ENCHANTABLE)) return true;
        return ACCEPT_OTHER_WEAPONS.get() && stack.is(ItemTags.WEAPON_ENCHANTABLE);
    }

    /** Whether the player may remove or rotate weapons on this display. */
    public static boolean canModify(SwordDisplayTile tile, Player player) {
        if (tile.getOwner() != null && tile.getOwner().equals(player.getUUID())) return true;
        if (!SPEC.isLoaded()) return false;
        if (!OWNER_ONLY.get()) return true;
        return OPS_BYPASS_OWNERSHIP.get() && player.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER);
    }

    public static boolean comparatorOutput() {
        return !SPEC.isLoaded() || COMPARATOR_OUTPUT.get();
    }

    private SDServerConfig() {}
}
