package com.stal111.valhelsia_structures.core.init.other;

import com.stal111.valhelsia_structures.core.init.ModBlocks;
import net.valhelsia.valhelsia_core.api.common.helper.BlockTransformHelper;

public class ModBlockTransformers {

    public static void register() {
        ModBlocks.WOODEN_POSTS.forEach((woodType, postBlockBlockRegistryEntry) -> {
            BlockTransformHelper.registerStripping(postBlockBlockRegistryEntry, ModBlocks.STRIPPED_WOODEN_POSTS.get(woodType));
        });
        ModBlocks.CUT_WOODEN_POSTS.forEach((woodType, postBlockBlockRegistryEntry) -> {
            BlockTransformHelper.registerStripping(postBlockBlockRegistryEntry, ModBlocks.CUT_STRIPPED_WOODEN_POSTS.get(woodType));
        });
        ModBlocks.BUNDLED_POSTS.forEach((woodType, postBlockBlockRegistryEntry) -> {
            BlockTransformHelper.registerStripping(postBlockBlockRegistryEntry, ModBlocks.BUNDLED_STRIPPED_POSTS.get(woodType));
        });
    }
}
