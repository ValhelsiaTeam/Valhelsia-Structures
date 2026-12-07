package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.valhelsia.dataforge.RegistryDataProvider

object MobPools : RegistryDataProvider<StructureTemplatePool> {

    override fun bootstrap(context: BootstrapContext<StructureTemplatePool>) =
        context.templatePools(defaultFolder = "mobs") {
            // Entities
            pool("mobs/bee", folder = "mobs/bee") { element("bee_1") }
            pool("mobs/bees", folder = "mobs/bee") { elements("bee_1", "bee_2") }
            pool("mobs/skeleton") { element("skeleton") }
            pool("mobs/pillager_with_axe_1") { element("pillager_with_axe_1") }
            pool("mobs/pillager_with_crossbow_1") { element("pillager_with_crossbow_1") }
            pool("mobs/pillager_with_sword_1") { element("pillager_with_sword_1") }
            pool("mobs/witch_with_cat") { element("witch_with_cat") }
            pool("mobs/horse") { element("horse") }
            pool("mobs/villagers", folder = "mobs/villagers") {
                elements(
                    "villager",
                    "villager_khytwel",
                    "villager_vaelzan",
                    "villager_stal",
                    "villager_cynthal",
                    "villager_kanadet"
                )
            }
            pool("mobs/chickens", folder = "mobs/chickens") {
                elements(
                    "chicken_1",
                    "chicken_2",
                    "chicken_3"
                )
            }

            // Spawners
            pool("mobs/spawners/zombie_or_skeleton_or_spider", folder = "mobs/spawners") {
                elements(
                    "zombie",
                    "skeleton",
                    "spider"
                )
            }
            pool("mobs/spawners/zombie", folder = "mobs/spawners") {
                element("zombie")
            }
            pool("mobs/spawners/skeleton", folder = "mobs/spawners") {
                element("skeleton")
            }
            pool("mobs/spawners/spider", folder = "mobs/spawners") {
                element("spider")
            }

            // Special Spawners
            pool("mobs/special_spawners/zombie_or_skeleton_or_spider", folder = "mobs/special_spawners") {
                elements("zombie", "skeleton", "spider")
            }
            pool("mobs/special_spawners/drowned", folder = "mobs/special_spawners") {
                element("drowned")
            }
        }
}
