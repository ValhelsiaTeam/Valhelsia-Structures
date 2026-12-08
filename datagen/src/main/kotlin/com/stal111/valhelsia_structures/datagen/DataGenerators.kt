package com.stal111.valhelsia_structures.datagen

import com.stal111.valhelsia_structures.core.ValhelsiaStructures
import com.stal111.valhelsia_structures.datagen.worldgen.structure.pools.FurnishedStructurePools
import net.minecraft.core.RegistrySetBuilder
import net.minecraft.core.registries.Registries
import net.minecraft.data.PackOutput
import net.minecraft.data.metadata.PackMetadataGenerator
import net.minecraft.network.chat.Component
import net.neoforged.bus.api.IEventBus
import net.neoforged.fml.common.Mod
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider
import net.neoforged.neoforge.data.event.GatherDataEvent
import net.valhelsia.dataforge.DataForge

@Mod(ValhelsiaStructures.MOD_ID)
class DataGenerators(eventBus: IEventBus) {

    init {
        DataForge.setup(ProviderCollector(), eventBus)
        eventBus.addListener(this::gatherFurnishedPack)
    }

    private fun gatherFurnishedPack(event: GatherDataEvent.Client) {
        val packOutput = PackOutput(event.generator.packOutput.outputFolder.resolve("resourcepacks/furnished"))
        val packGenerator = event.getPackGenerator(packOutput)

        packGenerator.addProvider(
            PackMetadataGenerator.forFeaturePack(
                packOutput,
                Component.translatable("pack.valhelsia_structures.furnished.description")
            )
        )
        packGenerator.addProvider(
            DatapackBuiltinEntriesProvider.forWorldLayer(
                packOutput,
                "Furnished Structure Pools",
                event.worldLookupProvider,
                RegistrySetBuilder().add(Registries.TEMPLATE_POOL, FurnishedStructurePools::bootstrap),
                setOf(ValhelsiaStructures.MOD_ID)
            )
        )
    }
}
