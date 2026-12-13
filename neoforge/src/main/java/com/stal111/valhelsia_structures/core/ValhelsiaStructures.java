package com.stal111.valhelsia_structures.core;

import com.mojang.logging.LogUtils;
import com.stal111.valhelsia_structures.client.ClientSetup;
import com.stal111.valhelsia_structures.client.ModClientRegistryCollector;
import com.stal111.valhelsia_structures.common.CommonSetup;
import com.stal111.valhelsia_structures.core.config.ModConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.valhelsia.valhelsia_core.ValhelsiaCore;
import net.valhelsia.valhelsia_core.core.ModDefinition;
import org.slf4j.Logger;

/**
 * @author Valhelsia Team
 */

@Mod(ValhelsiaStructures.MOD_ID)
public class ValhelsiaStructures {

    public static final String MOD_ID = "valhelsia_structures";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final ModDefinition MOD = ModDefinition.of(MOD_ID);

    public ValhelsiaStructures(IEventBus eventBus, ModContainer modContainer) {
        MOD.configure()
                .addRegistryCollector(ModRegistries::new)
                .addClientRegistryCollector(() -> ModClientRegistryCollector::new)
                .addEventHandler(new ModEventHandler(eventBus))
                .addCommonSetup(CommonSetup::new)
                .addClientSetup(() -> ClientSetup::new)
                .addBuiltinPack(ValhelsiaStructures.identifier("resourcepacks/furnished"), PackType.SERVER_DATA, Component.translatable("pack.valhelsia_structures.furnished.title"), true, ValhelsiaStructures::isFurnitureInstalled)
                .register();

        // Config
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.CLIENT, ModConfig.CLIENT_SPEC);
    }

    public static boolean isFurnitureInstalled() {
        return ValhelsiaCore.INSTANCE.getPlatform().isModLoaded("valhelsia_furniture");
    }

    public static Identifier identifier(String path) {
        return Identifier.fromNamespaceAndPath(ValhelsiaStructures.MOD_ID, path);
    }
}
