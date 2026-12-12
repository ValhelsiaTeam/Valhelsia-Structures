package com.stal111.valhelsia_structures.common.builtin;

import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.trading.VillagerTrade;
import net.valhelsia.valhelsia_core.api.common.util.ResourceKeyHelper;

public class BuiltInVillagerTrades {

    public static final ResourceKeyHelper<VillagerTrade> HELPER = ValhelsiaStructures.MOD.getRegistryManager().createKeyHelper(Registries.VILLAGER_TRADE);

    public static final ResourceKey<VillagerTrade> CARTOGRAPHER_2_EMERALD_AND_COMPASS_SPAWNER_DUNGEON_MAP = HELPER.createKey("cartographer/2/emerald_and_compass_spawner_dungeon_map");
    public static final ResourceKey<VillagerTrade> CARTOGRAPHER_3_EMERALD_AND_COMPASS_CASTLE_MAP = HELPER.createKey("cartographer/3/emerald_and_compass_castle_map");
}
