package com.stal111.valhelsia_structures.common.builtin;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;

public class BuiltInLootTables {

    public static final ResourceKeyHelper<LootTable> HELPER = ResourceKeyHelper.create(Registries.LOOT_TABLE);

    public static final ResourceKey<LootTable> CASTLE = HELPER.createKey("chests/castle");
    public static final ResourceKey<LootTable> CASTLE_RUIN = HELPER.createKey("chests/castle_ruin");
    public static final ResourceKey<LootTable> DESERT_HOUSE = HELPER.createKey("chests/desert_house");
    public static final ResourceKey<LootTable> FORGE = HELPER.createKey("chests/forge");
    public static final ResourceKey<LootTable> KITCHEN = HELPER.createKey("chests/kitchen");
    public static final ResourceKey<LootTable> MISCELLANEOUS = HELPER.createKey("chests/miscellaneous");
    public static final ResourceKey<LootTable> PLAYER_HOUSE = HELPER.createKey("chests/player_house");
    public static final ResourceKey<LootTable> SPAWNER_DUNGEON = HELPER.createKey("chests/spawner_dungeon");
    public static final ResourceKey<LootTable> SPAWNER_DUNGEON_DISPENSER = HELPER.createKey("chests/spawner_dungeon_dispenser");
    public static final ResourceKey<LootTable> TREASURE = HELPER.createKey("chests/treasure");
    public static final ResourceKey<LootTable> WITCH_HUT = HELPER.createKey("chests/witch_hut");
    public static final ResourceKey<LootTable> JAR_TREASURE = HELPER.createKey("treasure/jar_treasure");
}
