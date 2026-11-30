package com.stal111.valhelsia_structures.datagen.loot

import com.stal111.valhelsia_structures.common.builtin.BuiltInLootTables
import net.minecraft.core.Holder
import net.minecraft.core.HolderGetter
import net.minecraft.core.registries.Registries
import net.minecraft.data.loot.LootTableSubProvider
import net.minecraft.world.item.Item
import net.minecraft.world.item.Items
import net.minecraft.world.item.alchemy.Potion
import net.minecraft.world.item.alchemy.Potions
import net.minecraft.world.item.enchantment.Enchantment
import net.minecraft.world.level.storage.loot.LootPool
import net.minecraft.world.level.storage.loot.LootTable
import net.minecraft.world.level.storage.loot.entries.LootItem
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction
import net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction
import net.minecraft.world.level.storage.loot.functions.SetPotionFunction
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders

class ModChestLoot(
    private val output: LootTableSubProvider.Context
) : LootTableSubProvider {

    private val enchantments: HolderGetter<Enchantment> = output.lookup(Registries.ENCHANTMENT)

    override fun run() {
        output.accept(BuiltInLootTables.CASTLE, castleLootTable())
        output.accept(BuiltInLootTables.CASTLE_RUIN, castleRuinLootTable())
        output.accept(BuiltInLootTables.DESERT_HOUSE, desertHouseLootTable())
        output.accept(BuiltInLootTables.FORGE, forgeLootTable())
        output.accept(BuiltInLootTables.KITCHEN, kitchenLootTable())
        output.accept(BuiltInLootTables.MISCELLANEOUS, miscellaneousLootTable())
        output.accept(BuiltInLootTables.PLAYER_HOUSE, playerHouseLootTable())
        output.accept(BuiltInLootTables.SPAWNER_DUNGEON, spawnerDungeonLootTable())
        output.accept(BuiltInLootTables.SPAWNER_DUNGEON_DISPENSER, spawnerDungeonDispenserLootTable())
        output.accept(BuiltInLootTables.TREASURE, treasureLootTable())
        output.accept(BuiltInLootTables.WITCH_HUT, witchHutLootTable())
        output.accept(BuiltInLootTables.JAR_TREASURE, jarTreasureLootTable())
    }

    private fun castleLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 3))
                .add(item(Items.LEAD, 20, 1..2))
                .add(item(Items.SADDLE, 17))
                .add(item(Items.GOLDEN_APPLE, 15))
                .add(item(Items.NAME_TAG, 20))
                .add(item(Items.IRON_HORSE_ARMOR, 12))
                .add(item(Items.GOLDEN_HORSE_ARMOR, 10))
                .add(item(Items.DIAMOND_HORSE_ARMOR, 8))
                .add(enchantedBook(10))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 5))
                .add(item(Items.IRON_INGOT, 12, 4..8))
                .add(item(Items.GOLD_INGOT, 8, 3..6))
                .add(item(Items.DIAMOND, 3, 1..2))
                .add(item(Items.APPLE, 20, 2..3))
                .add(item(Items.BREAD, 20, 2..4))
                .add(item(Items.COOKED_BEEF, 18, 1..3))
                .add(item(Items.RABBIT_STEW, 15, 1..2))
                .add(item(Items.WHEAT, 18, 4..6))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 2))
                .add(item(Items.BONE, count = 1..4))
                .add(item(Items.GUNPOWDER, count = 2..8))
                .add(item(Items.ARROW, count = 4..16))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(LootItem.lootTableItem(Items.COMPASS))
                .add(LootItem.lootTableItem(Items.CLOCK))
                .add(LootItem.lootTableItem(Items.WATER_BUCKET))
                .add(LootItem.lootTableItem(Items.BUCKET))
                .add(LootItem.lootTableItem(Items.CAKE))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(2))
                .add(enchantedItem(Items.IRON_SWORD, 10, 10..15))
                .add(enchantedItem(Items.IRON_PICKAXE, 10, 5..10))
                .add(enchantedItem(Items.IRON_AXE, 10, 5..10))
                .add(enchantedItem(Items.IRON_SHOVEL, 10, 5..10))
                .add(enchantedItem(Items.CROSSBOW, 5, 15..25))
                .add(enchantedItem(Items.IRON_HELMET, 8, 5..10))
                .add(enchantedItem(Items.IRON_CHESTPLATE, 8, 5..10))
                .add(enchantedItem(Items.IRON_LEGGINGS, 8, 5..10))
                .add(enchantedItem(Items.IRON_BOOTS, 8, 5..10))
                .add(enchantedItem(Items.DIAMOND_SWORD, 3, 5..10))
                .add(enchantedItem(Items.DIAMOND_PICKAXE, 3, 5..10))
        )

    private fun castleRuinLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 3))
                .add(item(Items.LEAD, 25))
                .add(item(Items.SADDLE, 20))
                .add(item(Items.GOLDEN_APPLE, 15))
                .add(item(Items.NAME_TAG, 20))
                .add(item(Items.IRON_HORSE_ARMOR, 15))
                .add(item(Items.GOLDEN_HORSE_ARMOR, 10))
                .add(item(Items.DIAMOND_HORSE_ARMOR, 5))
                .add(enchantedBook(10))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(3, 5))
                .add(item(Items.IRON_INGOT, 10, 2..4))
                .add(item(Items.APPLE, 20, 2..3))
                .add(item(Items.BREAD, 20))
                .add(item(Items.RABBIT_STEW, 15))
                .add(item(Items.BUCKET, 10))
                .add(item(Items.COAL, 15, 2..6))
                .add(item(Items.MELON_SEEDS, 10, 2..4))
                .add(item(Items.PUMPKIN_SEEDS, 10, 2..4))
                .add(item(Items.BEETROOT_SEEDS, 10, 2..4))
                .add(item(Items.WHEAT, 15, 4..6))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(2))
                .add(item(Items.BONE, 10, 1..8))
                .add(item(Items.GUNPOWDER, 10, 1..8))
                .add(item(Items.ROTTEN_FLESH, 10, 1..8))
                .add(item(Items.STRING, 10, 1..8))
                .add(item(Items.ARROW, 5, 1..8))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(enchantedItem(Items.IRON_SWORD, 3, 10..15))
                .add(enchantedItem(Items.IRON_AXE, 5, 5..10))
                .add(enchantedItem(Items.IRON_CHESTPLATE, 3, 5..10))
                .add(enchantedItem(Items.CHAINMAIL_HELMET, 4, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_CHESTPLATE, 4, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_LEGGINGS, 4, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_BOOTS, 4, 5..10))
        )

    private fun desertHouseLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 5))
                .add(item(Items.LEAD, 20, 1..2))
                .add(item(Items.SADDLE, 15))
                .add(item(Items.GOLDEN_APPLE, 15))
                .add(item(Items.COOKED_BEEF, 17, 1..2))
                .add(item(Items.COOKED_CHICKEN, 17, 1..2))
                .add(item(Items.MELON_SLICE, 25, 4..10))
                .add(item(Items.LEATHER_HORSE_ARMOR, 12))
                .add(item(Items.GOLDEN_HORSE_ARMOR, 10))
                .add(item(Items.IRON_HORSE_ARMOR, 8))
                .add(enchantedBook(8))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 3))
                .add(item(Items.IRON_INGOT, 10, 2..4))
                .add(item(Items.GOLD_INGOT, 8, 1..3))
                .add(item(Items.EMERALD, 5, 1..3))
                .add(item(Items.DIAMOND, 3))
                .add(item(Items.PAPER, 15, 3..9))
                .add(item(Items.CACTUS, 20, 3..5))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(LootItem.lootTableItem(Items.COMPASS))
                .add(LootItem.lootTableItem(Items.CLOCK))
                .add(LootItem.lootTableItem(Items.BUCKET))
                .add(LootItem.lootTableItem(Items.MAP))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(enchantedItem(Items.CHAINMAIL_HELMET, 10, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_CHESTPLATE, 10, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_LEGGINGS, 10, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_BOOTS, 10, 10..15))
                .add(enchantedItem(Items.IRON_SWORD, 8, 5..10))
                .add(enchantedItem(Items.IRON_PICKAXE, 8, 5..10))
                .add(enchantedItem(Items.IRON_AXE, 8, 5..10))
                .add(enchantedItem(Items.IRON_SHOVEL, 8, 5..10))
        )

    private fun forgeLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 3))
                .add(item(Items.APPLE, 15, 2..4))
                .add(item(Items.POTATO, 15, 2..5))
                .add(item(Items.CARROT, 15, 2..5))
                .add(item(Items.BREAD, 12, 1..3))
                .add(item(Items.COOKED_CHICKEN, 10, 1..2))
                .add(item(Items.COOKED_PORKCHOP, 8, 2..3))
                .add(item(Items.COOKED_BEEF, 8, 2..3))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.SADDLE, 15))
                .add(item(Items.LEATHER_HORSE_ARMOR, 15))
                .add(item(Items.GOLDEN_APPLE, 13))
                .add(item(Items.LAVA_BUCKET, 13))
                .add(item(Items.GOLDEN_HORSE_ARMOR, 12))
                .add(item(Items.IRON_HORSE_ARMOR, 10))
                .add(enchantedBook(8))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 3))
                .setBonusRolls(ContextFloatProviders.between(0.0f, 1.0f))
                .add(item(Items.COAL, 18, 4..12))
                .add(item(Items.RAW_COPPER, 15, 3..12))
                .add(item(Items.RAW_IRON, 13, 3..12))
                .add(item(Items.COPPER_INGOT, 12, 3..9))
                .add(item(Items.RAW_GOLD, 10, 3..9))
                .add(item(Items.IRON_INGOT, 10, 3..9))
                .add(item(Items.GOLD_INGOT, 8, 2..6))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 1))
                .add(enchantedItem(Items.CHAINMAIL_HELMET, 12, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_CHESTPLATE, 12, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_LEGGINGS, 12, 10..15))
                .add(enchantedItem(Items.CHAINMAIL_BOOTS, 12, 10..15))
                .add(enchantedItem(Items.IRON_HELMET, 8, 5..10))
                .add(enchantedItem(Items.IRON_CHESTPLATE, 8, 5..10))
                .add(enchantedItem(Items.IRON_LEGGINGS, 8, 5..10))
                .add(enchantedItem(Items.IRON_BOOTS, 8, 5..10))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 1))
                .add(enchantedItem(Items.IRON_SWORD, 10, 10..15))
                .add(enchantedItem(Items.IRON_PICKAXE, 10, 10..15))
                .add(enchantedItem(Items.IRON_AXE, 10, 10..15))
                .add(enchantedItem(Items.IRON_SHOVEL, 10, 10..15))
        )

    private fun kitchenLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.APPLE, 20, 1..3))
                .add(item(Items.CARROT, 15, 2..4))
                .add(item(Items.POTATO, 15, 2..4))
                .add(item(Items.BEETROOT, 12, 2..4))
                .add(item(Items.EGG, 10, 1..3))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 1))
                .add(item(Items.BREAD, 20, 1..3))
                .add(item(Items.HONEY_BOTTLE, 12, 1..3))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .setBonusRolls(ContextFloatProviders.exactly(2.0f))
                .add(item(Items.MUSHROOM_STEW, 20, 1..2))
                .add(item(Items.BEETROOT_SOUP, 20, 1..2))
                .add(item(Items.RABBIT_STEW, 15, 1..2))
                .add(item(Items.PUMPKIN_PIE, 15, 1..2))
        )

    private fun miscellaneousLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.DIRT, 20, 2..4))
                .add(item(Items.MOSS_BLOCK, 20, 2..4))
                .add(item(Items.GRAVEL, 17, 2..4))
                .add(item(Items.COBBLESTONE, 15, 2..4))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.FEATHER, 20, 2..4))
                .add(item(Items.BONE, 17, 2..5))
                .add(item(Items.SPIDER_EYE, 15, 1..3))
                .add(item(Items.COBWEB, 15, 1..2))
                .add(item(Items.SLIME_BALL, 10))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 1))
                .add(item(Items.FLINT, 20, 2..4))
                .add(item(Items.IRON_NUGGET, 17, 2..5))
                .add(item(Items.GOLD_NUGGET, 15, 2..4))
        )

    private fun playerHouseLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 4))
                .add(item(Items.LEAD, 20, 1..2))
                .add(item(Items.SADDLE, 15))
                .add(item(Items.GOLDEN_APPLE, 15))
                .add(item(Items.APPLE, 20, 3..4))
                .add(item(Items.COOKED_BEEF, 18, 2..3))
                .add(item(Items.COOKED_CHICKEN, 18, 2..3))
                .add(item(Items.BREAD, 20, 2..4))
                .add(item(Items.LEATHER_HORSE_ARMOR, 15))
                .add(item(Items.GOLDEN_HORSE_ARMOR, 10))
                .add(item(Items.IRON_HORSE_ARMOR, 5))
                .add(item(Items.DIAMOND_HORSE_ARMOR, 2))
                .add(enchantedBook(10))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 3))
                .add(item(Items.IRON_INGOT, 10, 2..4))
                .add(item(Items.GOLD_INGOT, 6, 1..3))
                .add(item(Items.DIAMOND, 3))
                .add(item(Items.CHARCOAL, 15, 2..6))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.WHEAT_SEEDS, 20, 4..6))
                .add(item(Items.MELON_SEEDS, 15, 2..6))
                .add(item(Items.PUMPKIN_SEEDS, 15, 2..6))
                .add(item(Items.BEETROOT_SEEDS, 15, 2..6))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(LootItem.lootTableItem(Items.COMPASS))
                .add(LootItem.lootTableItem(Items.CLOCK))
                .add(LootItem.lootTableItem(Items.WATER_BUCKET))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 1))
                .add(item(Items.MUSIC_DISC_CAT, 7))
                .add(item(Items.MUSIC_DISC_BLOCKS, 7))
                .add(item(Items.MUSIC_DISC_CHIRP, 7))
                .add(item(Items.MUSIC_DISC_FAR, 7))
                .add(LootItem.lootTableItem(Items.MUSIC_DISC_MALL))
                .add(item(Items.MUSIC_DISC_MELLOHI, 7))
                .add(item(Items.MUSIC_DISC_STAL, 7))
                .add(item(Items.MUSIC_DISC_STRAD, 7))
                .add(item(Items.MUSIC_DISC_WARD, 7))
                .add(item(Items.MUSIC_DISC_WAIT, 7))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(enchantedItem(Items.IRON_SWORD, 10, 10..15))
                .add(enchantedItem(Items.IRON_PICKAXE, 10, 10..15))
                .add(enchantedItem(Items.IRON_AXE, 10, 10..15))
                .add(enchantedItem(Items.IRON_SHOVEL, 10, 10..15))
                .add(enchantedItem(Items.IRON_HOE, 10, 10..15))
                .add(enchantedItem(Items.FISHING_ROD, 4, 20..25))
                .add(enchantedItem(Items.DIAMOND_HOE, 2, 5..10))
        )

    private fun spawnerDungeonLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 3))
                .add(item(Items.SADDLE, 20))
                .add(item(Items.GOLDEN_APPLE, 15))
                .add(item(Items.NAME_TAG, 20))
                .add(item(Items.GOLDEN_HORSE_ARMOR, 10))
                .add(item(Items.DIAMOND_HORSE_ARMOR, 5))
                .add(enchantedBook(12))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 5))
                .add(item(Items.IRON_INGOT, 10, 2..6))
                .add(item(Items.GOLD_INGOT, 6, 1..4))
                .add(item(Items.DIAMOND, 2, 1..2))
                .add(item(Items.BREAD, 20, 1..2))
                .add(item(Items.APPLE, 20, 1..3))
                .add(item(Items.WHEAT, 20, 1..4))
                .add(item(Items.REDSTONE, 15, 1..4))
                .add(item(Items.COAL, 15, 1..4))
                .add(item(Items.MELON_SEEDS, 10, 2..4))
                .add(item(Items.PUMPKIN_SEEDS, 10, 2..4))
                .add(item(Items.BEETROOT_SEEDS, 10, 2..4))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(item(Items.BUCKET, 20))
                .add(item(Items.SKULL_BANNER_PATTERN, 6))
                .add(item(Items.ENCHANTED_GOLDEN_APPLE, 2))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(2))
                .add(item(Items.BONE, 10, 1..8))
                .add(item(Items.GUNPOWDER, 10, 1..8))
                .add(item(Items.ROTTEN_FLESH, 10, 1..8))
                .add(item(Items.STRING, 10, 1..8))
                .add(item(Items.ARROW, 5, 1..8))
                .add(item(Items.SPIDER_EYE, 5, 1..8))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(enchantedItem(Items.IRON_HELMET, 10, 20..30))
                .add(enchantedItem(Items.IRON_CHESTPLATE, 10, 20..30))
                .add(enchantedItem(Items.IRON_LEGGINGS, 10, 20..30))
                .add(enchantedItem(Items.IRON_BOOTS, 10, 20..30))
                .add(enchantedItem(Items.IRON_SWORD, 20, 20..30))
                .add(enchantedItem(Items.BOW, 20, 20..30))
        )

    private fun spawnerDungeonDispenserLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.ARROW, 20, 2..7))
                .add(
                    item(Items.TIPPED_ARROW, 15, 2..5)
                        .apply(SetPotionFunction.setPotion(Potions.STRONG_HARMING))
                )
        )

    private fun treasureLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(2, 3))
                .add(item(Items.GOLDEN_APPLE, 15))
                .add(item(Items.IRON_INGOT, 17, 3..5))
                .add(item(Items.GOLD_INGOT, 17, 3..6))
                .add(item(Items.DIAMOND, 10, 1..2))
                .add(enchantedBook(12))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 3))
                .add(item(Items.BONE, 20, 3..5))
                .add(item(Items.STRING, 20, 3..5))
                .add(item(Items.GUNPOWDER, 20, 3..5))
                .add(item(Items.IRON_NUGGET, 15, 4..12))
                .add(item(Items.GOLD_NUGGET, 15, 4..12))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(item(Items.ENCHANTED_GOLDEN_APPLE, 2))
                .add(item(Items.TOTEM_OF_UNDYING, 4))
                .add(item(Items.COMPASS, 20))
                .add(item(Items.CLOCK, 20))
        )

    private fun witchHutLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.BEETROOT_SOUP, 20, 1..2))
                .add(item(Items.MUSHROOM_STEW, 18, 1..2))
                .add(item(Items.GOLDEN_APPLE, 15))
                .add(potion(Potions.HEALING, 12))
                .add(potion(Potions.STRENGTH, 12))
                .add(potion(Potions.POISON, 12))
                .add(potion(Potions.INVISIBILITY, 12))
                .add(item(Items.ENCHANTED_GOLDEN_APPLE, 1))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.GLASS_BOTTLE, 20, 2..4))
                .add(item(Items.SUGAR, 18, 2..6))
                .add(item(Items.REDSTONE, 15, 1..4))
                .add(item(Items.GLOWSTONE_DUST, 15, 1..2))
                .add(item(Items.GUNPOWDER, 13, 1..2))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(1, 2))
                .add(item(Items.COBWEB, 20, 1..2))
                .add(item(Items.BONE, 20, 1..4))
                .add(item(Items.SPIDER_EYE, 18, 1..2))
                .add(item(Items.BROWN_MUSHROOM, 18, 1..4))
                .add(item(Items.RED_MUSHROOM, 18, 1..3))
        )
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 2))
                .add(item(Items.GLISTERING_MELON_SLICE, 20, 1..3))
                .add(item(Items.FERMENTED_SPIDER_EYE, 20))
                .add(item(Items.BLAZE_POWDER, 15, 1..3))
                .add(item(Items.MAGMA_CREAM, 12, 1..2))
                .add(item(Items.GHAST_TEAR, 6))
        )

    private fun jarTreasureLootTable(): LootTable.Builder = LootTable.lootTable()
        .withPool(
            LootPool.lootPool()
                .setRolls(ContextIntProviders.between(0, 1))
                .add(item(Items.BONE, 20, 2..4))
                .add(item(Items.COBWEB, 20, 2..4))
                .add(item(Items.IRON_NUGGET, 20, 4..12))
                .add(item(Items.IRON_INGOT, 18, 1..3))
                .add(item(Items.GOLD_NUGGET, 18, 4..12))
                .add(item(Items.GOLD_INGOT, 15, 1..3))
                .add(enchantedBook(12))
                .add(item(Items.EMERALD, 8, 1..2))
                .add(item(Items.DIAMOND, 5, 1..2))
        )

    private fun item(
        item: Item,
        weight: Int? = null,
        count: IntRange? = null
    ): UniformContainerBase.Builder<*> {
        val builder = LootItem.lootTableItem(item)
        if (weight != null) builder.setWeight(weight)
        if (count != null) builder.apply(
            SetItemCountFunction.setCount(
                ContextIntProviders.between(
                    count.first,
                    count.last
                )
            )
        )
        return builder
    }

    private fun enchantedBook(weight: Int): UniformContainerBase.Builder<*> = LootItem.lootTableItem(Items.BOOK)
        .setWeight(weight)
        .apply(EnchantRandomlyFunction.randomApplicableEnchantment(enchantments))

    private fun enchantedItem(
        item: Item,
        weight: Int,
        levels: IntRange
    ): UniformContainerBase.Builder<*> = LootItem.lootTableItem(item)
        .setWeight(weight)
        .apply(
            EnchantWithLevelsFunction.enchantWithLevels(
                enchantments,
                ContextIntProviders.between(levels.first, levels.last)
            )
        )

    private fun potion(potion: Holder<Potion>, weight: Int): UniformContainerBase.Builder<*> =
        LootItem.lootTableItem(Items.POTION)
            .setWeight(weight)
            .apply(SetPotionFunction.setPotion(potion))
}
