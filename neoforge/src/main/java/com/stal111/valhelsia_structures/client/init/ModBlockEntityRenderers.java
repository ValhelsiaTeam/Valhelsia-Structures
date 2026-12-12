package com.stal111.valhelsia_structures.client.init;

import com.stal111.valhelsia_structures.client.renderer.blockentity.*;
import com.stal111.valhelsia_structures.client.renderer.blockentity.state.DungeonDoorRenderState;
import com.stal111.valhelsia_structures.client.renderer.blockentity.state.ExplorersTentRenderState;
import com.stal111.valhelsia_structures.client.renderer.blockentity.state.GiantFernRenderState;
import com.stal111.valhelsia_structures.client.renderer.blockentity.state.JarRenderState;
import com.stal111.valhelsia_structures.common.block.entity.*;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import com.stal111.valhelsia_structures.core.init.ModBlockEntities;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.SpawnerRenderState;
import net.valhelsia.valhelsia_core.api.client.registry.helper.BlockEntityRendererRegistryHelper;

import java.util.function.Supplier;

public class ModBlockEntityRenderers {

    public static final BlockEntityRendererRegistryHelper HELPER = ValhelsiaStructures.MOD.getClientRegistryManager().getHelper(ClientRegistries.BLOCK_ENTITY_RENDERER);

    public static final Supplier<BlockEntityRendererProvider<JarBlockEntity, JarRenderState>> JAR = HELPER.register(ModBlockEntities.JAR, JarRenderer::new);
    public static final Supplier<BlockEntityRendererProvider<SpecialSpawnerBlockEntity, SpawnerRenderState>> SPECIAL_SPAWNER = HELPER.register(ModBlockEntities.SPECIAL_SPAWNER, SpecialSpawnerRenderer::new);
    public static final Supplier<BlockEntityRendererProvider<GiantFernBlockEntity, GiantFernRenderState>> GIANT_FERN = HELPER.register(ModBlockEntities.GIANT_FERN, GiantFernRenderer::new);
    public static final Supplier<BlockEntityRendererProvider<DungeonDoorBlockEntity, DungeonDoorRenderState>> DUNGEON_DOOR = HELPER.register(ModBlockEntities.DUNGEON_DOOR, DungeonDoorRenderer::new);
    public static final Supplier<BlockEntityRendererProvider<ExplorersTentBlockEntity, ExplorersTentRenderState>> EXPLORERS_TENT = HELPER.register(ModBlockEntities.TENT, ExplorersTentRenderer::new);

}
