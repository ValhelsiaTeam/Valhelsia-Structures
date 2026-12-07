package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import com.stal111.valhelsia_structures.common.builtin.BuiltInStructurePools
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.valhelsia.dataforge.RegistryDataProvider

object PlayerHousePools : RegistryDataProvider<StructureTemplatePool> {

    override fun bootstrap(context: BootstrapContext<StructureTemplatePool>) =
        context.templatePools(defaultFolder = "player_house") {
            pool(BuiltInStructurePools.PLAYER_HOUSES) {
                elements("house_1", "house_2")
            }
            pool("player_house/feature_plate") {
                elements("feature_plate_1", "feature_plate_2")
            }
            pool("player_house/farms") {
                elements("feature_farm_1", "feature_farm_2", "feature_farm_3", "feature_bee", "feature_chicken")
            }
            pool("player_house/portals_and_farms") {
                elements(
                    "feature_farm_1", "feature_farm_2", "feature_farm_3",
                    "feature_bee", "feature_chicken",
                    "feature_portal_1", "feature_portal_2", "feature_portal_3"
                )
            }
        }
}
