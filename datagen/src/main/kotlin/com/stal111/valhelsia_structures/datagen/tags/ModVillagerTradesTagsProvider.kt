package com.stal111.valhelsia_structures.datagen.tags

import com.stal111.valhelsia_structures.common.builtin.BuiltInVillagerTrades
import com.stal111.valhelsia_structures.core.ValhelsiaStructures
import net.minecraft.core.HolderLookup
import net.minecraft.data.tags.VillagerTradesTagsProvider
import net.minecraft.tags.VillagerTradeTags
import net.valhelsia.dataforge.DataProviderContext

class ModVillagerTradesTagsProvider(context: DataProviderContext.Server) : VillagerTradesTagsProvider(
    context.packOutput,
    context.lookupProvider,
    ValhelsiaStructures.MOD_ID
) {
    override fun addTags(registries: HolderLookup.Provider) {
        tag(VillagerTradeTags.CARTOGRAPHER_LEVEL_2).add(BuiltInVillagerTrades.CARTOGRAPHER_2_EMERALD_AND_COMPASS_SPAWNER_DUNGEON_MAP)
        tag(VillagerTradeTags.CARTOGRAPHER_LEVEL_3).add(BuiltInVillagerTrades.CARTOGRAPHER_3_EMERALD_AND_COMPASS_CASTLE_MAP)
    }
}