package com.stal111.valhelsia_structures.datagen

import com.stal111.valhelsia_structures.core.ValhelsiaStructures
import com.stal111.valhelsia_structures.datagen.loot.ModBlockLoot
import com.stal111.valhelsia_structures.datagen.loot.ModChestLoot
import com.stal111.valhelsia_structures.datagen.model.ModBlockModels
import com.stal111.valhelsia_structures.datagen.model.ModItemModels
import com.stal111.valhelsia_structures.datagen.recipes.ModRecipeProvider
import com.stal111.valhelsia_structures.datagen.tags.ModBiomeTagsProvider
import com.stal111.valhelsia_structures.datagen.tags.ModBlockTagsProvider
import com.stal111.valhelsia_structures.datagen.tags.ModItemTagsProvider
import com.stal111.valhelsia_structures.datagen.tags.ModStructureTagsProvider
import com.stal111.valhelsia_structures.datagen.tags.ModVillagerTradesTagsProvider
import com.stal111.valhelsia_structures.datagen.trades.ModVillagerTrades
import com.stal111.valhelsia_structures.datagen.worldgen.modifier.ModBiomeModifiers
import com.stal111.valhelsia_structures.datagen.worldgen.processors.ModProcessorLists
import com.stal111.valhelsia_structures.datagen.worldgen.structure.ModStructureSets
import com.stal111.valhelsia_structures.datagen.worldgen.structure.ModStructures
import com.stal111.valhelsia_structures.datagen.worldgen.structure.pools.*
import net.minecraft.core.registries.Registries
import net.minecraft.data.loot.LootTableProvider
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets
import net.neoforged.neoforge.registries.NeoForgeRegistries
import net.valhelsia.dataforge.DataCollector
import net.valhelsia.dataforge.DataProviderContext
import net.valhelsia.dataforge.model.DataForgeModelProvider

class ProviderCollector : DataCollector() {
    override fun collectClientProviders(context: DataProviderContext.Client) {
        addClientProvider(ModSoundsProvider(context))
        addClientProvider(
            DataForgeModelProvider(
                context = context,
                blockModelGenerator = { ModBlockModels(it) },
                itemModelGenerator = { ModItemModels(it) })
        )
    }

    override fun collectServerProviders(context: DataProviderContext.Server) {
        addServerProvider(ModBlockTagsProvider(context))
        addServerProvider(ModItemTagsProvider(context))
        addServerProvider(ModBiomeTagsProvider(context))
        addServerProvider(ModStructureTagsProvider(context))
        addServerProvider(ModVillagerTradesTagsProvider(context))
    }

    override fun collectRegistryProviders() {
        val blocks = ValhelsiaStructures.REGISTRY_MANAGER.blockHelper.registryEntries.map { { it.value() } }

        addRecipeProvider(::ModRecipeProvider)

        addLootTableProvider(
            LootTableProvider.SubProviderEntry({ ModBlockLoot(it, blocks) }, LootContextParamSets.BLOCK),
            LootTableProvider.SubProviderEntry(::ModChestLoot, LootContextParamSets.CHEST)
        )

        addRegistryProvider(Registries.PROCESSOR_LIST, ModProcessorLists)
        addRegistryProvider(Registries.STRUCTURE, ModStructures)
        addRegistryProvider(Registries.STRUCTURE_SET, ModStructureSets)
        addRegistryProvider(Registries.VILLAGER_TRADE, ModVillagerTrades)

        addRegistryProvider(
            Registries.TEMPLATE_POOL,
            BigTreePools, DesertHousePools, MobPools, PlayerHousePools, SimpleStructurePools, SpawnerDungeonPools
        )
        addRegistryProvider(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifiers)
    }
}
