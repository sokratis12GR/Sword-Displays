# Deeper Configuration!

The config screen now has three sections: **Client**, **World**, and **Common**, with a tooltip for every option.

### Client Settings (apply instantly)
**Weapon Size** - Resize displayed weapons separately for floor displays and cases, wall displays, plaque wall displays, and racks.
**Weapon Height** - Move displayed weapons up or down, pixel by pixel.
**Idle Animation** - Optional slow spin and gentle bobbing for single-weapon displays.
**Performance** - Set the render distance and toggle off-screen rendering.

### World Settings (per world, synced to players)
**Accepted Items** - Choose which items can be displayed: swords, axes, tridents, maces, other weapons, or any item at all. Add your own allowed and denied item IDs.
**Ownership** - Turn off owner-only interaction, or let operators manage anyone's displays.
**Comparator Output** - Turn the durability-based comparator signal on or off.

### Common Settings
**Disabled Materials** - Disable specific materials (e.g. dirt or white_wool) across every display family.

**Note for 26.3:** config files are now named `sworddisplay-local.toml` (Common) and `sworddisplay-synced.toml` (World), following NeoForge's new config types. Settings from the old `-common` and `-server` files need to be copied over manually.

Requires TheDragonLib 1.5.0 or newer.
