package com.stal111.valhelsia_structures.core.init.world;

import com.mojang.serialization.MapCodec;
import com.stal111.valhelsia_structures.common.world.structures.height.*;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.valhelsia.valhelsia_core.api.common.registry.RegistryEntry;
import net.valhelsia.valhelsia_core.api.common.registry.helper.RegistryHelper;

/**
 * @author Valhelsia Team
 * @since 2022-10-28
 */
public class ModStructureHeightProviderTypes {

    public static final RegistryHelper<StructureHeightProviderType<?>> HELPER = ValhelsiaStructures.MOD.getRegistryManager().getHelper(ValhelsiaStructures.STRUCTURE_HEIGHT_PROVIDER_TYPES);

    public static final RegistryEntry<StructureHeightProviderType<?>, StructureHeightProviderType<DefaultHeightProvider>> DEFAULT_HEIGHT = register("default_height", DefaultHeightProvider.CODEC);
    public static final RegistryEntry<StructureHeightProviderType<?>, StructureHeightProviderType<BelowSurfaceHeightProvider>> BELOW_SURFACE_HEIGHT = register("below_surface_height", BelowSurfaceHeightProvider.CODEC);
    public static final RegistryEntry<StructureHeightProviderType<?>, StructureHeightProviderType<UniformHeightProvider>> UNIFORM_HEIGHT = register("uniform_height", UniformHeightProvider.CODEC);
    public static final RegistryEntry<StructureHeightProviderType<?>, StructureHeightProviderType<AirPocketHeightProvider>> AIR_POCKET_HEIGHT = register("air_pocket_height", AirPocketHeightProvider.CODEC);
    public static final RegistryEntry<StructureHeightProviderType<?>, StructureHeightProviderType<SurfaceHeightProvider>> SURFACE_HEIGHT = register("surface_height", SurfaceHeightProvider.CODEC);

    private static <P extends StructureHeightProvider> RegistryEntry<StructureHeightProviderType<?>, StructureHeightProviderType<P>> register(String name, MapCodec<P> codec) {
        return HELPER.register(name, () -> () -> codec);
    }
}
