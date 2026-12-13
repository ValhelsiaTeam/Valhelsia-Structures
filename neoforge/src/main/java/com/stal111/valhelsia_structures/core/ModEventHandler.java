package com.stal111.valhelsia_structures.core;

import com.stal111.valhelsia_structures.client.event.ScreenEvents;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;
import net.valhelsia.valhelsia_core.core.neoforge.ValhelsiaNeoForgeEventHandler;

/**
 * @author Valhelsia Team
 * @since 2023-01-12
 */
public class ModEventHandler extends ValhelsiaNeoForgeEventHandler {

    public ModEventHandler(IEventBus modEventBus) {
        super(modEventBus);
    }

    @Override
    public void registerModEvents(IEventBus eventBus) {
    }

    @Override
    public void registerGameEvents(IEventBus eventBus) {
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            eventBus.register(new ScreenEvents());
        }
    }
}
