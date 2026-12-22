package com.sofodev.sworddisplay;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import com.sofodev.sworddisplay.client.ClientConfigScreen;
import com.sofodev.sworddisplay.config.SDClientConfig;
import com.sofodev.sworddisplay.config.SDConfig;
import com.sofodev.sworddisplay.config.SDServerConfig;
import net.neoforged.fml.common.Mod;
import com.sofodev.sworddisplay.data.client.SDClientData;
import com.sofodev.sworddisplay.data.server.SDServerData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import static com.sofodev.sworddisplay.registry.ModBlocks.BLOCKS;
import static com.sofodev.sworddisplay.registry.ModBlocks.TILE_ENTITIES;
import static com.sofodev.sworddisplay.registry.ModCreativeTabs.CREATIVE_MODE_TABS;
import static com.sofodev.sworddisplay.registry.ModItems.ITEMS;

@Mod(SwordDisplay.MODID)
public class SwordDisplay {
    public static final String MODID = "sworddisplay";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public SwordDisplay(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.LOCAL, SDConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.SYNCED, SDServerConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.CLIENT, SDClientConfig.SPEC);
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            ClientConfigScreen.register(modContainer);
            com.sofodev.sworddisplay.events.ClientModEvents.register(modEventBus);
        }
        modEventBus.addListener(SDClientData::gatherData);
        modEventBus.addListener(SDServerData::gatherData);
        modEventBus.addListener(SDServerData::gatherRegistries);
        modEventBus.addListener(com.sofodev.sworddisplay.network.HorizontalRotatePayload::register);
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        TILE_ENTITIES.register(modEventBus);
    }
}
