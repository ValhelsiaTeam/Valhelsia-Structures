package com.stal111.valhelsia_structures.datagen.tags

import com.stal111.valhelsia_structures.core.init.ModBlocks
import com.stal111.valhelsia_structures.utils.ModTags
import net.minecraft.core.HolderLookup
import net.minecraft.references.BlockItemIds
import net.minecraft.tags.BlockTags
import net.minecraft.tags.ItemTags
import net.neoforged.neoforge.common.Tags
import net.valhelsia.dataforge.DataProviderContext
import net.valhelsia.dataforge.tag.DataForgeItemTagsProvider

class ModItemTagsProvider(context: DataProviderContext.Server) : DataForgeItemTagsProvider(context) {
    override fun addTags(provider: HolderLookup.Provider) {
        copy(ModTags.Blocks.POSTS, ModTags.Items.POSTS)
        copy(ModTags.Blocks.CUT_POSTS, ModTags.Items.CUT_POSTS)
        copy(ModTags.Blocks.NON_FLAMMABLE_POSTS, ModTags.Items.NON_FLAMMABLE_POSTS)
        copy(Tags.BlockItems.GLASS_BLOCKS_COLORLESS.block, Tags.BlockItems.GLASS_BLOCKS_COLORLESS.item)
        copy(Tags.BlockItems.GLASS_PANES.block, Tags.BlockItems.GLASS_PANES.item)
        copy(Tags.BlockItems.GLASS_PANES_COLORLESS.block, Tags.BlockItems.GLASS_PANES_COLORLESS.item)
        copy(ModTags.Blocks.COLORED_JARS, ModTags.Items.COLORED_JARS)
        copy(ModTags.Blocks.JARS, ModTags.Items.JARS)
        copy(ModTags.Blocks.SLEEPING_BAGS, ModTags.Items.SLEEPING_BAGS)

        copy(BlockTags.PIGLIN_REPELLENTS, ItemTags.PIGLIN_REPELLENTS)

        tag(ModTags.Items.JAR_BLACKLISTED).add(BlockItemIds.CACTUS.item, BlockItemIds.CRIMSON_ROOTS.item, BlockItemIds.WARPED_ROOTS.item)
        tag(ItemTags.CAULDRON_CAN_REMOVE_DYE).add(ModBlocks.EXPLORERS_TENT.itemEntry!!.key())
    }
}
