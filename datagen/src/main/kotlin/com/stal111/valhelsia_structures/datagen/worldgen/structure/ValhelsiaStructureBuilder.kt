package com.stal111.valhelsia_structures.datagen.worldgen.structure

import com.stal111.valhelsia_structures.common.world.structures.ValhelsiaJigsawStructure
import com.stal111.valhelsia_structures.common.world.structures.ValhelsiaStructureSettings
import com.stal111.valhelsia_structures.common.world.structures.height.StructureHeightProvider
import net.minecraft.core.HolderSet
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.resources.ResourceKey
import net.minecraft.tags.TagKey
import net.minecraft.world.entity.MobCategory
import net.minecraft.world.level.biome.Biome
import net.minecraft.world.level.levelgen.GenerationStep
import net.minecraft.world.level.levelgen.Heightmap
import net.minecraft.world.level.levelgen.structure.Structure
import net.minecraft.world.level.levelgen.structure.StructureSpawnOverride
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings
import java.util.Optional

@DslMarker
annotation class ValhelsiaJigsawStructureDsl

@ValhelsiaJigsawStructureDsl
class ValhelsiaStructureBuilder(
    private val context: BootstrapContext<Structure>,
    private val biomeHolderSet: HolderSet<Biome>,
    private val step: GenerationStep.Decoration,
    private val terrainAdjustment: TerrainAdjustment,
    private val startPool: ResourceKey<StructureTemplatePool>
) {
    private val spawnOverrides = mutableMapOf<MobCategory, StructureSpawnOverride>()
    private var maxDepth: Int = 7
    private var projectStartToHeightmap: Heightmap.Types? = Heightmap.Types.WORLD_SURFACE_WG
    private var heightProvider: StructureHeightProvider? = null
    private var maxDistanceFromCenter: JigsawStructure.MaxDistance = JigsawStructure.MaxDistance(80)
    private var customMargin: Int? = null
    private var individualTerrainAdjustment: Boolean = false
    private var liquidSettings: LiquidSettings = LiquidSettings.APPLY_WATERLOGGING
    private var flatnessDelta: Int? = null
    private var canGenerateOnWater: Boolean = false
    private var biomeCondition: HolderSet<Biome>? = null

    fun addSpawnOverride(category: MobCategory, override: StructureSpawnOverride) = apply {
        spawnOverrides[category] = override
    }

    fun maxDepth(maxDepth: Int) = apply {
        this.maxDepth = maxDepth
    }

    fun startHeight(heightProvider: StructureHeightProvider) = apply {
        this.projectStartToHeightmap = null
        this.heightProvider = heightProvider
    }

    fun heightmap(projectStartToHeightmap: Heightmap.Types) = apply {
        this.projectStartToHeightmap = projectStartToHeightmap
        this.heightProvider = null
    }

    fun individualTerrainAdjustment() = apply {
        this.individualTerrainAdjustment = true
    }

    fun margin(customMargin: Int) = apply {
        this.customMargin = customMargin
    }

    fun ignoreWaterLogging() = apply {
        this.liquidSettings = LiquidSettings.IGNORE_WATERLOGGING
    }

    fun flatnessDelta(flatnessDelta: Int?) = apply {
        this.flatnessDelta = flatnessDelta
    }

    fun canGenerateOnWater() = apply {
        this.canGenerateOnWater = true
    }

    fun biomeCondition(biomeCondition: HolderSet<Biome>) = apply {
        this.biomeCondition = biomeCondition
    }

    fun biomeCondition(biomeCondition: TagKey<Biome>) = apply {
        this.biomeCondition = context.lookup(Registries.BIOME).getOrThrow(biomeCondition)
    }

    fun build(): ValhelsiaJigsawStructure {
        val settings = Structure.StructureSettings(biomeHolderSet, spawnOverrides, step, terrainAdjustment)
        return ValhelsiaJigsawStructure(
            settings,
            ValhelsiaStructureSettings(
                Optional.ofNullable(customMargin),
                individualTerrainAdjustment,
                liquidSettings,
                Optional.ofNullable(flatnessDelta),
                canGenerateOnWater,
                Optional.ofNullable(biomeCondition)
            ),
            context.lookup(Registries.TEMPLATE_POOL).getOrThrow(startPool),
            maxDepth,
            heightProvider,
            projectStartToHeightmap,
            maxDistanceFromCenter
        )
    }
}