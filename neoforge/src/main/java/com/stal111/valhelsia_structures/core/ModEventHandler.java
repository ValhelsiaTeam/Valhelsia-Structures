package com.stal111.valhelsia_structures.core;

import com.stal111.valhelsia_structures.client.event.ScreenEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.event.AddPackFindersEvent;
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
        eventBus.addListener(this::addPackFinders);
    }

    @Override
    public void registerGameEvents(IEventBus eventBus) {
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            eventBus.register(new ScreenEvents());
        }
    }

    private void addPackFinders(AddPackFindersEvent event) {
        if (ValhelsiaStructures.isFurnitureInstalled()) {
            event.addPackFinders(
                    ValhelsiaStructures.identifier("resourcepacks/furnished"),
                    PackType.SERVER_DATA,
                    Component.translatable("pack.valhelsia_structures.furnished.title"),
                    PackSource.BUILT_IN,
                    true,
                    Pack.Position.TOP
            );
        }
    }
}
