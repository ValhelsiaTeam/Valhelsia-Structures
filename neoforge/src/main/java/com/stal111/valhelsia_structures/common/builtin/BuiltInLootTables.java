package com.stal111.valhelsia_structures.common.builtin;

import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.valhelsia.valhelsia_core.api.common.util.ResourceKeyHelper;

public class BuiltInLootTables {

    public static final ResourceKeyHelper<LootTable> HELPER = ValhelsiaStructures.MOD.getRegistryManager().createKeyHelper(Registries.LOOT_TABLE);
    private static final ResourceKeyHelper<LootTable> CHEST_HELPER = HELPER.inFolder("chests");

    public static final ResourceKey<LootTable> CASTLE = CHEST_HELPER.createKey("castle");
    public static final ResourceKey<LootTable> CASTLE_RUIN = CHEST_HELPER.createKey("castle_ruin");
    public static final ResourceKey<LootTable> DESERT_HOUSE = CHEST_HELPER.createKey("desert_house");
    public static final ResourceKey<LootTable> FORGE = CHEST_HELPER.createKey("forge");
    public static final ResourceKey<LootTable> KITCHEN = CHEST_HELPER.createKey("kitchen");
    public static final ResourceKey<LootTable> MISCELLANEOUS = CHEST_HELPER.createKey("miscellaneous");
    public static final ResourceKey<LootTable> PLAYER_HOUSE = CHEST_HELPER.createKey("player_house");
    public static final ResourceKey<LootTable> SPAWNER_DUNGEON = CHEST_HELPER.createKey("spawner_dungeon");
    public static final ResourceKey<LootTable> SPAWNER_DUNGEON_DISPENSER = CHEST_HELPER.createKey("spawner_dungeon_dispenser");
    public static final ResourceKey<LootTable> TREASURE = CHEST_HELPER.createKey("treasure");
    public static final ResourceKey<LootTable> WITCH_HUT = CHEST_HELPER.createKey("witch_hut");
    public static final ResourceKey<LootTable> JAR_TREASURE = HELPER.createKey("treasure/jar_treasure");
}
