package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import com.stal111.valhelsia_structures.common.builtin.BuiltInProcessorLists
import com.stal111.valhelsia_structures.common.builtin.BuiltInStructurePools
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.valhelsia.dataforge.RegistryDataProvider

object SpawnerDungeonPools : RegistryDataProvider<StructureTemplatePool> {

    override fun bootstrap(context: BootstrapContext<StructureTemplatePool>) =
        context.templatePools(defaultProcessors = BuiltInProcessorLists.SPAWNER_DUNGEON) {
            pool(
                BuiltInStructurePools.SPAWNER_DUNGEONS,
                folder = "spawner_dungeon/cave_entrance",
                terrainAdjustment = TerrainAdjustment.BEARD_THIN
            ) {
                elements("large", "small_1", "small_2", "small_3")
            }
            pool("spawner_dungeon/cave_entrance/large_bottom", folder = "spawner_dungeon/cave_entrance") {
                element("large_bottom")
            }
            pool("spawner_dungeon/cave_entrance/small_1_bottom", folder = "spawner_dungeon/cave_entrance") {
                element("small_1_bottom")
            }
            pool("spawner_dungeon/cave_entrance/small_2_bottom", folder = "spawner_dungeon/cave_entrance") {
                element("small_2_bottom")
            }
            pool("spawner_dungeon/cave_entrance/small_3_bottom", folder = "spawner_dungeon/cave_entrance") {
                element("small_3_bottom")
            }
            pool("spawner_dungeon/caves", folder = "spawner_dungeon/cave") {
                elements("cave_1", "cave_2")
            }
            pool("spawner_dungeon/entrances", folder = "spawner_dungeon/entrance") {
                elements("entrance_1", "entrance_2")
            }
            pool("spawner_dungeon/main_rooms", folder = "spawner_dungeon/main_room") {
                elements("main_room_1", "main_room_2", "main_room_3")
            }
            pool("spawner_dungeon/side_rooms", folder = "spawner_dungeon/side_room") {
                elements("side_room_1", "side_room_2", "side_room_3", "side_room_4")
            }
            pool("spawner_dungeon/spawner_rooms", folder = "spawner_dungeon/spawner_room") {
                elements("zombie_spawner_room", "skeleton_spawner_room", "spider_spawner_room")
            }
            pool("spawner_dungeon/stairs", folder = "spawner_dungeon/stairs") {
                elements("stairs_1", "stairs_2", "stairs_3", "stairs_4", "stairs_5", "stairs_6")
            }
            pool("spawner_dungeon/passages", folder = "spawner_dungeon/passage") {
                elements("passage_1", "passage_2", "passage_3", "passage_4", "passage_5", "passage_6")
            }
        }
}
