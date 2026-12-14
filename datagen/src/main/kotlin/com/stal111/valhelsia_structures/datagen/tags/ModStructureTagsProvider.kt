package com.stal111.valhelsia_structures.datagen.tags

import com.stal111.valhelsia_structures.builtin.BuiltInStructures
import com.stal111.valhelsia_structures.core.init.ModTags
import net.minecraft.core.HolderLookup
import net.minecraft.tags.StructureTags
import net.valhelsia.dataforge.DataProviderContext
import net.valhelsia.dataforge.tag.DataForgeStructureTagsProvider

class ModStructureTagsProvider(context: DataProviderContext.Server) : DataForgeStructureTagsProvider(context) {
    override fun addTags(provider: HolderLookup.Provider) {
        this.tag(ModTags.Structures.ON_SPAWNER_DUNGEON_MAPS).add(BuiltInStructures.SPAWNER_DUNGEON)
        this.tag(ModTags.Structures.ON_CASTLE_MAPS).add(BuiltInStructures.CASTLE)
        this.tag(StructureTags.CATS_SPAWN_AS_BLACK).add(BuiltInStructures.WITCH_HUT)
    }
}
