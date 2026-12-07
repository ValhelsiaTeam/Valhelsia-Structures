package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import com.stal111.valhelsia_structures.common.builtin.BuiltInProcessorLists
import com.stal111.valhelsia_structures.common.builtin.BuiltInStructurePools
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.valhelsia.dataforge.RegistryDataProvider

object SimpleStructurePools : RegistryDataProvider<StructureTemplatePool> {

    override fun bootstrap(context: BootstrapContext<StructureTemplatePool>) = context.templatePools {
        pool(BuiltInStructurePools.CASTLES) { element("castle") }
        pool(BuiltInStructurePools.CASTLE_RUINS, folder = "ruins") { element("castle_ruin") }
        pool(BuiltInStructurePools.FORGES, folder = "forge") {
            elements("forge_1", "forge_2")
        }
        pool(BuiltInStructurePools.TOWER_RUINS, folder = "ruins") {
            elements("tower_ruin_1", "tower_ruin_2", "tower_ruin_3")
        }
        pool(BuiltInStructurePools.SPAWNER_ROOMS, folder = "spawner_room") {
            elements("spawner_room_1", "spawner_room_2")
            processors(BuiltInProcessorLists.SPAWNER_ROOM)
        }
        pool(BuiltInStructurePools.DEEP_SPAWNER_ROOMS, folder = "deep_spawner_room") {
            element("deep_spawner_room_1")
            processors(BuiltInProcessorLists.DEEP_SPAWNER_ROOM)
        }
        pool(BuiltInStructurePools.WITCH_HUTS, folder = "witch_hut") {
            elements("witch_hut_1", "witch_hut_2")
            processors(BuiltInProcessorLists.WITCH_HUT)
        }
    }
}
