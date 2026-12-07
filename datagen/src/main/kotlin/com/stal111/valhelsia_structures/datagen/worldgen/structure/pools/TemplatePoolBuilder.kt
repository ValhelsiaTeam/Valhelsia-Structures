package com.stal111.valhelsia_structures.datagen.worldgen.structure.pools

import com.mojang.datafixers.util.Either
import com.mojang.datafixers.util.Pair as MojangPair
import com.stal111.valhelsia_structures.common.builtin.BuiltInStructurePools
import com.stal111.valhelsia_structures.common.world.structures.pools.ValhelsiaPoolElementWrapper
import com.stal111.valhelsia_structures.common.world.structures.pools.ValhelsiaSinglePoolElement
import com.stal111.valhelsia_structures.core.ValhelsiaStructures
import com.stal111.valhelsia_structures.utils.StartPoolKeySet
import net.minecraft.core.HolderGetter
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.data.worldgen.Pools
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList
import java.util.Optional
import java.util.function.Function

private val EMPTY_PROCESSOR_LIST: ResourceKey<StructureProcessorList> =
    ResourceKey.create(Registries.PROCESSOR_LIST, Identifier.withDefaultNamespace("empty"))

@DslMarker
annotation class TemplatePoolDsl

fun BootstrapContext<StructureTemplatePool>.templatePools(
    defaultFolder: String? = null,
    defaultProcessors: ResourceKey<StructureProcessorList> = EMPTY_PROCESSOR_LIST,
    block: TemplatePoolScope.() -> Unit
) {
    TemplatePoolScope(this, defaultFolder, defaultProcessors).apply(block)
}

@TemplatePoolDsl
class TemplatePoolScope(
    private val context: BootstrapContext<StructureTemplatePool>,
    private val defaultFolder: String?,
    private val defaultProcessors: ResourceKey<StructureProcessorList>
) {
    private val poolLookup: HolderGetter<StructureTemplatePool> = context.lookup(Registries.TEMPLATE_POOL)
    private val processorLookup: HolderGetter<StructureProcessorList> = context.lookup(Registries.PROCESSOR_LIST)

    fun pool(
        key: ResourceKey<StructureTemplatePool>,
        folder: String? = defaultFolder,
        terrainAdjustment: TerrainAdjustment? = null,
        block: TemplatePoolBuilder.() -> Unit
    ) {
        val pool = TemplatePoolBuilder(folder, terrainAdjustment, poolLookup, processorLookup, defaultProcessors)
            .apply(block)
            .build()
        context.register(key, pool)
    }

    fun pool(
        name: String,
        folder: String? = defaultFolder,
        terrainAdjustment: TerrainAdjustment? = null,
        block: TemplatePoolBuilder.() -> Unit
    ) {
        pool(BuiltInStructurePools.HELPER.createKey(name), folder, terrainAdjustment, block)
    }

    fun pool(
        keySet: StartPoolKeySet,
        folder: String? = defaultFolder,
        terrainAdjustment: TerrainAdjustment? = null,
        block: TemplatePoolBuilder.() -> Unit
    ) {
        keySet.forEachKey { key, furnished ->
            val resolvedFolder = when {
                furnished && folder != null -> "${StartPoolKeySet.FURNISHED_PREFIX}/$folder"
                furnished -> StartPoolKeySet.FURNISHED_PREFIX
                else -> folder
            }
            pool(key, resolvedFolder, terrainAdjustment, block)
        }
    }
}

@TemplatePoolDsl
class TemplatePoolBuilder(
    private val folder: String?,
    private val terrainAdjustment: TerrainAdjustment?,
    private val poolLookup: HolderGetter<StructureTemplatePool>,
    private val processorLookup: HolderGetter<StructureProcessorList>,
    defaultProcessors: ResourceKey<StructureProcessorList>
) {
    private val elements = mutableListOf<Pair<String, Int>>()
    private var processors: ResourceKey<StructureProcessorList> = defaultProcessors
    private var fallback: ResourceKey<StructureTemplatePool> = Pools.EMPTY
    private var projection: StructureTemplatePool.Projection = StructureTemplatePool.Projection.RIGID

    fun element(name: String, weight: Int = 1) {
        elements += name to weight
    }

    fun elements(vararg names: String) {
        names.forEach { element(it) }
    }

    fun processors(processors: ResourceKey<StructureProcessorList>) {
        this.processors = processors
    }

    fun fallback(fallback: ResourceKey<StructureTemplatePool>) {
        this.fallback = fallback
    }

    fun projection(projection: StructureTemplatePool.Projection) {
        this.projection = projection
    }

    fun build(): StructureTemplatePool {
        val processorHolder = processorLookup.getOrThrow(processors)
        val useCustomSingleElement = processors != EMPTY_PROCESSOR_LIST
        val poolElements: List<MojangPair<Function<StructureTemplatePool.Projection, out StructurePoolElement>, Int>> =
            elements.map { (name, weight) ->
                val id = ValhelsiaStructures.identifier(if (folder != null) "$folder/$name" else name)
                val factory = Function<StructureTemplatePool.Projection, StructurePoolElement> { proj ->
                    val single: StructurePoolElement = if (useCustomSingleElement) {
                        ValhelsiaSinglePoolElement(Either.left(id), processorHolder, proj, Optional.empty())
                    } else {
                        StructurePoolElement.single(id.toString(), processorHolder).apply(proj)
                    }
                    if (terrainAdjustment != null) ValhelsiaPoolElementWrapper(single, terrainAdjustment) else single
                }
                MojangPair.of(factory, weight)
            }
        return StructureTemplatePool(poolLookup.getOrThrow(fallback), poolElements, projection)
    }
}
