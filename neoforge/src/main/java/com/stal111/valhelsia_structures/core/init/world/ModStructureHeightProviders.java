package com.stal111.valhelsia_structures.core.init.world;

import com.mojang.serialization.MapCodec;
import com.stal111.valhelsia_structures.common.world.structures.height.*;
import com.stal111.valhelsia_structures.core.ModRegistries;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.valhelsia.valhelsia_core.api.common.registry.RegistryEntry;
import net.valhelsia.valhelsia_core.api.common.registry.helper.RegistryHelper;

/**
 * @author Valhelsia Team
 * @since 2022-10-28
 */
public class ModStructureHeightProviders {

    public static final RegistryHelper<MapCodec<? extends StructureHeightProvider>> HELPER = ValhelsiaStructures.MOD.getRegistryManager().getHelper(ModRegistries.STRUCTURE_HEIGHT_PROVIDER);

    public static final RegistryEntry<MapCodec<? extends StructureHeightProvider>, MapCodec<DefaultHeightProvider>> DEFAULT_HEIGHT = register("default_height", DefaultHeightProvider.CODEC);
    public static final RegistryEntry<MapCodec<? extends StructureHeightProvider>, MapCodec<BelowSurfaceHeightProvider>> BELOW_SURFACE_HEIGHT = register("below_surface_height", BelowSurfaceHeightProvider.CODEC);
    public static final RegistryEntry<MapCodec<? extends StructureHeightProvider>, MapCodec<UniformHeightProvider>> UNIFORM_HEIGHT = register("uniform_height", UniformHeightProvider.CODEC);
    public static final RegistryEntry<MapCodec<? extends StructureHeightProvider>, MapCodec<AirPocketHeightProvider>> AIR_POCKET_HEIGHT = register("air_pocket_height", AirPocketHeightProvider.CODEC);
    public static final RegistryEntry<MapCodec<? extends StructureHeightProvider>, MapCodec<SurfaceHeightProvider>> SURFACE_HEIGHT = register("surface_height", SurfaceHeightProvider.CODEC);

    private static <P extends StructureHeightProvider> RegistryEntry<MapCodec<? extends StructureHeightProvider>, MapCodec<P>> register(String name, MapCodec<P> codec) {
        return HELPER.register(name, () -> codec);
    }
}
