package com.stal111.valhelsia_structures.datagen.model

import com.stal111.valhelsia_structures.core.init.ModItems
import net.minecraft.client.data.models.ItemModelGenerators
import net.minecraft.client.data.models.model.ModelTemplates
import net.minecraft.world.item.Items
import net.valhelsia.dataforge.model.ItemModelGenerator

class ModItemModels(private val defaultGenerators: ItemModelGenerators) : ItemModelGenerator(defaultGenerators) {
    override fun generate() {
        defaultGenerators.generateFlatItem(
            ModItems.SPAWNER_DUNGEON_MAP.get(),
            Items.FILLED_MAP,
            ModelTemplates.FLAT_ITEM
        )

        defaultGenerators.generateFlatItem(
            ModItems.CASTLE_MAP.get(),
            Items.FILLED_MAP,
            ModelTemplates.FLAT_ITEM
        )
    }
}