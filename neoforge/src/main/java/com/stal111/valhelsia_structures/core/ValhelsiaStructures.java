package com.stal111.valhelsia_structures.core;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.stal111.valhelsia_structures.client.ClientSetup;
import com.stal111.valhelsia_structures.client.ModClientRegistryCollector;
import com.stal111.valhelsia_structures.common.CommonSetup;
import com.stal111.valhelsia_structures.common.world.structures.height.StructureHeightProvider;
import com.stal111.valhelsia_structures.core.config.ModConfig;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import net.neoforged.neoforge.registries.RegistryBuilder;
import net.valhelsia.valhelsia_core.ValhelsiaCore;
import net.valhelsia.valhelsia_core.core.ModDefinition;
import org.slf4j.Logger;

/**
 * Valhelsia Structures Main <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.core.ValhelsiaStructures
 *
 * @author Valhelsia Team
 * @since 2019-10-31
 */

@Mod(ValhelsiaStructures.MOD_ID)
public class ValhelsiaStructures {

    public static final String MOD_ID = "valhelsia_structures";

    public static final Logger LOGGER = LogUtils.getLogger();

    public static final ResourceKey<Registry<MapCodec<? extends StructureHeightProvider>>> STRUCTURE_HEIGHT_PROVIDER = ResourceKey.createRegistryKey(ValhelsiaStructures.identifier("worldgen/structure_height_provider"));
    public static final Registry<MapCodec<? extends StructureHeightProvider>> STRUCTURE_HEIGHT_PROVIDER_REGISTRY = new RegistryBuilder<>(STRUCTURE_HEIGHT_PROVIDER).create();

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

        // Event Listeners
        eventBus.addListener(NewRegistryEvent.class, event -> event.register(STRUCTURE_HEIGHT_PROVIDER_REGISTRY));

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
