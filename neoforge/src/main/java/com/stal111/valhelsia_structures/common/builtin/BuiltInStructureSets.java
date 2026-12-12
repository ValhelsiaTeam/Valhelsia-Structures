package com.stal111.valhelsia_structures.common.builtin;

import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.StructureSet;
import net.valhelsia.valhelsia_core.api.common.util.ResourceKeyHelper;

public class BuiltInStructureSets {

    public static final ResourceKeyHelper<StructureSet> HELPER = ValhelsiaStructures.MOD.getRegistryManager().createKeyHelper(Registries.STRUCTURE_SET);

    public static final ResourceKey<StructureSet> SURFACE_STRUCTURES = HELPER.createKey("surface_structures");
    public static final ResourceKey<StructureSet> DESERT_HOUSES = HELPER.createKey("desert_houses");
    public static final ResourceKey<StructureSet> SPAWNER_DUNGEONS = HELPER.createKey("spawner_dungeons");
    public static final ResourceKey<StructureSet> WITCH_HUTS = HELPER.createKey("witch_huts");
    public static final ResourceKey<StructureSet> SPAWNER_ROOMS = HELPER.createKey("spawner_rooms");
    public static final ResourceKey<StructureSet> DEEP_SPAWNER_ROOMS = HELPER.createKey("deep_spawner_rooms");
}
