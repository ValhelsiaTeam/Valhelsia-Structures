package com.stal111.valhelsia_structures.client;

import com.stal111.valhelsia_structures.client.model.ModModelLayers;
import com.stal111.valhelsia_structures.client.model.block.DungeonDoorModel;
import com.stal111.valhelsia_structures.client.renderer.blockentity.ExplorersTentRenderer;
import com.stal111.valhelsia_structures.client.renderer.blockentity.GiantFernRenderer;
import com.stal111.valhelsia_structures.core.init.ModBlocks;
import net.minecraft.client.color.block.BlockTintSources;
import net.valhelsia.valhelsia_core.api.client.ClientSetupHelper;

import java.util.List;

public class ClientSetup {

    public ClientSetup(ClientSetupHelper helper) {
        // Block Tint Sources
        helper.registerBlockTintSource(BlockTintSources.foliage(), List.of(ModBlocks.HANGING_VINES, ModBlocks.HANGING_VINES_BODY));

        // Block Layer Definitions
        helper.registerLayerDefinition(ModModelLayers.GIANT_FERN, GiantFernRenderer::createLayer);
        helper.registerLayerDefinition(DungeonDoorModel.DUNGEON_DOOR, DungeonDoorModel::createLayer);
        helper.registerLayerDefinition(ModModelLayers.EXPLORERS_TENT, ExplorersTentRenderer::createLayer);
    }
}
