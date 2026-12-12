package com.stal111.valhelsia_structures.common.builtin;

import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.valhelsia.valhelsia_core.api.common.util.ResourceKeyHelper;

public class BuiltInStructurePools {

    public static final ResourceKeyHelper<StructureTemplatePool> HELPER = ValhelsiaStructures.MOD.getRegistryManager().createKeyHelper(Registries.TEMPLATE_POOL);

    public static final ResourceKey<StructureTemplatePool> CASTLES = HELPER.createKey("castles");
    public static final ResourceKey<StructureTemplatePool> CASTLE_RUINS = HELPER.createKey("castle_ruins");
    public static final ResourceKey<StructureTemplatePool> FORGES = HELPER.createKey("forges");
    public static final ResourceKey<StructureTemplatePool> TOWER_RUINS = HELPER.createKey("tower_ruins");
    public static final ResourceKey<StructureTemplatePool> SPAWNER_ROOMS = HELPER.createKey("spawner_rooms");
    public static final ResourceKey<StructureTemplatePool> DEEP_SPAWNER_ROOMS = HELPER.createKey("deep_spawner_rooms");
    public static final ResourceKey<StructureTemplatePool> WITCH_HUTS = HELPER.createKey("witch_huts");
    public static final ResourceKey<StructureTemplatePool> BIG_TREES = HELPER.createKey("big_trees");
    public static final ResourceKey<StructureTemplatePool> DESERT_HOUSES = HELPER.createKey("desert_house/houses");
    public static final ResourceKey<StructureTemplatePool> PLAYER_HOUSES = HELPER.createKey("player_house/houses");
    public static final ResourceKey<StructureTemplatePool> SPAWNER_DUNGEONS = HELPER.createKey("spawner_dungeon/cave_entrances");

}
