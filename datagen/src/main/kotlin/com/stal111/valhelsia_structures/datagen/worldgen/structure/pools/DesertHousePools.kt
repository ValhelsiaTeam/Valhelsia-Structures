package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import com.stal111.valhelsia_structures.common.builtin.BuiltInStructurePools
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.valhelsia.dataforge.RegistryDataProvider

object DesertHousePools : RegistryDataProvider<StructureTemplatePool> {

    override fun bootstrap(context: BootstrapContext<StructureTemplatePool>) =
        context.templatePools(defaultFolder = "desert_house") {
            pool(BuiltInStructurePools.DESERT_HOUSES) { element("desert_house") }
            pool("desert_house/oasis_plate") { element("oasis_plate") }
            pool("desert_house/well_or_oasis_plate") { element("well_or_oasis_plate") }
            pool("desert_house/oasis") { elements("feature_oasis_1", "feature_oasis_2") }
            pool("desert_house/wells_and_oasis") {
                elements(
                    "feature_oasis_1",
                    "feature_oasis_2",
                    "feature_well_1",
                    "feature_well_2"
                )
            }
        }
}
