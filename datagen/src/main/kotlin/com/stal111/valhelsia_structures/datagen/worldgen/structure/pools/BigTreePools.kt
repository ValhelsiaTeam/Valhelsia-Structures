package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import com.stal111.valhelsia_structures.common.builtin.BuiltInStructurePools
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.valhelsia.dataforge.RegistryDataProvider

object BigTreePools : RegistryDataProvider<StructureTemplatePool> {

    override fun bootstrap(context: BootstrapContext<StructureTemplatePool>) =
        context.templatePools(defaultFolder = "vegetations") {
            pool(BuiltInStructurePools.BIG_TREES) { element("big_tree") }
            pool("vegetations/big_tree/underside") { element("big_tree_underside") }
        }
}
