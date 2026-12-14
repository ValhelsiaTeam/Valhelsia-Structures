package com.stal111.valhelsia_structures.datagen.tags

import com.stal111.valhelsia_structures.core.init.ModBlocks
import com.stal111.valhelsia_structures.core.init.ModTags
import net.minecraft.core.HolderLookup
import net.minecraft.references.BlockItemIds
import net.minecraft.tags.BlockTags
import net.minecraft.tags.ItemTags
import net.neoforged.neoforge.common.Tags
import net.valhelsia.dataforge.DataProviderContext
import net.valhelsia.dataforge.tag.DataForgeItemTagsProvider

class ModItemTagsProvider(context: DataProviderContext.Server) : DataForgeItemTagsProvider(context) {
    override fun addTags(provider: HolderLookup.Provider) {
        copy(ModTags.BlockItems.POSTS)
        copy(ModTags.BlockItems.CUT_POSTS)
        copy(ModTags.BlockItems.NON_FLAMMABLE_POSTS)
        copy(Tags.BlockItems.GLASS_BLOCKS)
        copy(Tags.BlockItems.GLASS_BLOCKS_COLORLESS)
        copy(Tags.BlockItems.GLASS_PANES)
        copy(Tags.BlockItems.GLASS_PANES_COLORLESS)
        copy(ModTags.BlockItems.COLORED_JARS)
        copy(ModTags.BlockItems.JARS)
        copy(ModTags.BlockItems.SLEEPING_BAGS)

        copy(BlockTags.PIGLIN_REPELLENTS, ItemTags.PIGLIN_REPELLENTS)

        tag(ModTags.Items.JAR_BLACKLISTED).add(BlockItemIds.CACTUS.item, BlockItemIds.CRIMSON_ROOTS.item, BlockItemIds.WARPED_ROOTS.item)
        tag(ItemTags.CAULDRON_CAN_REMOVE_DYE).add(ModBlocks.EXPLORERS_TENT.itemEntry!!.key())
    }
}
