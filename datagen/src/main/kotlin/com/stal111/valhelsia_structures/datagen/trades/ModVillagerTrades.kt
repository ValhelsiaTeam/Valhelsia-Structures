package com.stal111.valhelsia_structures.datagen.trades

import com.stal111.valhelsia_structures.common.builtin.BuiltInVillagerTrades
import com.stal111.valhelsia_structures.core.init.ModItems
import com.stal111.valhelsia_structures.utils.ModTags
import net.minecraft.core.Holder
import net.minecraft.core.registries.Registries
import net.minecraft.data.worldgen.BootstrapContext
import net.minecraft.world.item.ItemStackTemplate
import net.minecraft.world.item.Items
import net.minecraft.world.item.trading.TradeCost
import net.minecraft.world.item.trading.VillagerTrade
import net.minecraft.world.item.trading.VillagerTrades.anyValidMap
import net.minecraft.world.item.trading.VillagerTrades.discardItemIfItsNot
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes
import net.minecraft.world.level.storage.loot.functions.ExplorationMapFunction
import net.valhelsia.dataforge.RegistryDataProvider

object ModVillagerTrades : RegistryDataProvider<VillagerTrade> {

    override fun bootstrap(context: BootstrapContext<VillagerTrade>) {
        val structures = context.lookup(Registries.STRUCTURE)

        context.register(
            BuiltInVillagerTrades.CARTOGRAPHER_2_EMERALD_AND_COMPASS_SPAWNER_DUNGEON_MAP,
            VillagerTrade.builder(
                TradeCost(Items.EMERALD, 10),
                TradeCost(Items.COMPASS, 1),
                ItemStackTemplate(ModItems.SPAWNER_DUNGEON_MAP),
                12,
                6,
                0.2f
            ).addModifiers(
                Holder.direct(
                    ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(ModTags.Structures.ON_SPAWNER_DUNGEON_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(100)
                        .setSkipKnownStructures(true)
                        .build()
                ),
                discardItemIfItsNot(anyValidMap())
            ).build()
        )

        context.register(
            BuiltInVillagerTrades.CARTOGRAPHER_3_EMERALD_AND_COMPASS_CASTLE_MAP,
            VillagerTrade.builder(
                TradeCost(Items.EMERALD, 12),
                TradeCost(Items.COMPASS, 1),
                ItemStackTemplate(ModItems.SPAWNER_DUNGEON_MAP),
                12,
                10,
                0.2f
            ).addModifiers(
                Holder.direct(
                    ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(ModTags.Structures.ON_CASTLE_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(100)
                        .setSkipKnownStructures(true)
                        .build()
                ),
                discardItemIfItsNot(anyValidMap())
            ).build()
        )
    }
}