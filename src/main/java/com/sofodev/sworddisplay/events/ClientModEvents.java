package com.sofodev.sworddisplay.events;

import com.sofodev.sworddisplay.blocks.TESRSwordDisplay;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

import static com.sofodev.sworddisplay.SwordDisplay.MODID;
import static com.sofodev.sworddisplay.registry.ModBlocks.SWORD_DISPLAY_TYPE;

/** Client-only registrations. Only reference this class from client-side code paths. */
public final class ClientModEvents {
    public static final DependentDeferredRegister.BlockEntityRenderers BE_RENDERERS =
            DependentDeferredRegister.createBlockEntityRenderers(MODID);

    static {
        BE_RENDERERS.registerRenderer(SWORD_DISPLAY_TYPE, TESRSwordDisplay::new);
    }

    private ClientModEvents() {
    }

    public static void register(IEventBus modEventBus) {
        BE_RENDERERS.register(modEventBus);
    }
}
