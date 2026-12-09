package com.stal111.valhelsia_structures.common.world.structures.height;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;

/**
 * A {@link StructureHeightProvider} that defines explicit vertical bounds.
 */
public interface BoundedHeightProvider extends StructureHeightProvider {

    Codec<BoundedHeightProvider> CODEC = StructureHeightProvider.CODEC.comapFlatMap(
            provider -> provider instanceof BoundedHeightProvider bounded
                    ? DataResult.success(bounded)
                    : DataResult.error(() -> "Height provider '" + provider.getType() + "' is not bounded"),
            provider -> provider
    );

    int minY(BlockPos pos, Structure.GenerationContext context, Heightmap.Types heightmapType);

    int maxY(BlockPos pos, Structure.GenerationContext context, Heightmap.Types heightmapType);
}
