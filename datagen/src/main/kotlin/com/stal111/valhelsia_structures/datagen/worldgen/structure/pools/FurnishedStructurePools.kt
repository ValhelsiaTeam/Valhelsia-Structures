package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import com.stal111.valhelsia_structures.common.builtin.BuiltInProcessorLists
import com.stal111.valhelsia_structures.common.builtin.BuiltInStructurePools
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.valhelsia.dataforge.RegistryDataProvider

object FurnishedStructurePools : RegistryDataProvider<StructureTemplatePool> {

    override fun bootstrap(context: BootstrapContext<StructureTemplatePool>) = context.templatePools {
        pool(BuiltInStructurePools.CASTLES, folder = "furnished") {
            element("castle")
        }
        pool(BuiltInStructurePools.FORGES, folder = "furnished/forge") {
            elements("forge_1", "forge_2")
        }
        pool(BuiltInStructurePools.WITCH_HUTS, folder = "furnished/witch_hut") {
            elements("witch_hut_1", "witch_hut_2")
            processors(BuiltInProcessorLists.WITCH_HUT)
        }
        pool(BuiltInStructurePools.DESERT_HOUSES, folder = "furnished/desert_house") {
            element("desert_house")
        }
        pool(BuiltInStructurePools.PLAYER_HOUSES, folder = "furnished/player_house") {
            elements("house_1", "house_2")
        }
    }
}
