package com.stal111.valhelsia_structures.datagen.worldgen.structure

import com.stal111.valhelsia_structures.common.builtin.BuiltInStructureSets
import com.stal111.valhelsia_structures.common.builtin.BuiltInStructures
import net.minecraft.core.Vec3i
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.structure.Structure
import net.minecraft.world.level.levelgen.structure.StructureSet
import net.minecraft.world.level.levelgen.structure.placement.AbstractSpreadingStructurePlacement
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadStructurePlacement
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement
import net.valhelsia.dataforge.RegistryDataProvider
import java.util.Optional

object ModStructureSets : RegistryDataProvider<StructureSet> {
    override fun bootstrap(context: BootstrapContext<StructureSet>): Unit = context.run {
        val structures = lookup(Registries.STRUCTURE)

        register(
            BuiltInStructureSets.SURFACE_STRUCTURES,
            StructureSet(
                listOf(
                    StructureSet.entry(structures.getOrThrow(BuiltInStructures.CASTLE), 2),
                    StructureSet.entry(structures.getOrThrow(BuiltInStructures.CASTLE_RUIN), 3),
                    StructureSet.entry(structures.getOrThrow(BuiltInStructures.BIG_TREE), 5),
                    StructureSet.entry(structures.getOrThrow(BuiltInStructures.FORGE), 6),
                    StructureSet.entry(structures.getOrThrow(BuiltInStructures.PLAYER_HOUSE), 6),
                    StructureSet.entry(structures.getOrThrow(BuiltInStructures.TOWER_RUIN), 9)
                ),
                placement(15, 7, 16987356)
            )
        )
        register(
            BuiltInStructureSets.DESERT_HOUSES,
            BuiltInStructures.DESERT_HOUSE,
            placement(28, 7, 572792859, 0.7F)
        )
        register(
            BuiltInStructureSets.SPAWNER_DUNGEONS,
            BuiltInStructures.SPAWNER_DUNGEON,
            placement(28, 7, 23498567, 0.7F)
        )
        register(
            BuiltInStructureSets.WITCH_HUTS,
            BuiltInStructures.WITCH_HUT,
            placement(23, 6, 70882951, 0.85F)
        )
        register(
            BuiltInStructureSets.SPAWNER_ROOMS,
            BuiltInStructures.SPAWNER_ROOM,
            placement(3, 2, 820846813, 0.9F)
        )
        register(
            BuiltInStructureSets.DEEP_SPAWNER_ROOMS,
            BuiltInStructures.DEEP_SPAWNER_ROOM,
            placement(3, 2, 601654390)
        )
    }

    private fun BootstrapContext<StructureSet>.register(
        key: ResourceKey<StructureSet>,
        structure: ResourceKey<Structure>,
        placement: StructurePlacement
    ) = register(key, StructureSet(this.lookup(Registries.STRUCTURE).getOrThrow(structure), placement))

    private fun placement(
        spacing: Int,
        separation: Int,
        salt: Int,
        frequency: Float = 1.0F
    ) = RandomSpreadStructurePlacement(
        Vec3i.ZERO,
        AbstractSpreadingStructurePlacement.FrequencyReductionMethod.DEFAULT,
        frequency,
        salt,
        Optional.empty(),
        spacing,
        separation,
        RandomSpreadType.LINEAR
    )
}
