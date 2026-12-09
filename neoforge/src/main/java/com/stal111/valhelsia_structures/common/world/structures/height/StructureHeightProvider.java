package com.stal111.valhelsia_structures.common.world.structures.height;

import com.mojang.serialization.Codec;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.WorldGenerationContext;
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.OptionalInt;

/**
 * @author Valhelsia Team
 * @since 2022-10-28
 */
public interface StructureHeightProvider {

    Codec<StructureHeightProvider> CODEC = Codec.lazyInitialized(ValhelsiaStructures.STRUCTURE_HEIGHT_PROVIDER_TYPES_REGISTRY::byNameCodec).dispatch(StructureHeightProvider::getType, StructureHeightProviderType::codec);

    OptionalInt sample(BlockPos pos, Structure.GenerationContext context);

    StructureHeightProviderType<?> getType();

    static WorldGenerationContext getWorldGenerationContext(Structure.GenerationContext context) {
        return new WorldGenerationContext(context.chunkGenerator(), context.heightAccessor());
    }

    static DefaultHeightProvider of(HeightProvider provider) {
        return new DefaultHeightProvider(provider);
    }

    static BelowSurfaceHeightProvider belowSurface(VerticalAnchor verticalAnchor, Heightmap.Types heightmapType) {
        return new BelowSurfaceHeightProvider(verticalAnchor, heightmapType);
    }

    static BelowSurfaceHeightProvider belowSurface(VerticalAnchor verticalAnchor, int surfaceOffset, Heightmap.Types heightmapType) {
        return new BelowSurfaceHeightProvider(verticalAnchor, surfaceOffset, heightmapType);
    }

    static DefaultHeightProvider constant(VerticalAnchor verticalAnchor) {
        return StructureHeightProvider.of(ConstantHeight.of(verticalAnchor));
    }

    static UniformHeightProvider uniform(VerticalAnchor minInclusive, VerticalAnchor maxInclusive) {
        return UniformHeightProvider.of(minInclusive, maxInclusive);
    }

    static AirPocketHeightProvider airPocket(BoundedHeightProvider range) {
        return new AirPocketHeightProvider(range);
    }

    static AirPocketHeightProvider airPocket(BoundedHeightProvider range, int maxAirHeight) {
        return new AirPocketHeightProvider(range, maxAirHeight);
    }

    static SurfaceHeightProvider surfaceBetween(VerticalAnchor minInclusive, VerticalAnchor maxInclusive, Heightmap.Types heightmapType) {
        return new SurfaceHeightProvider(minInclusive, maxInclusive, heightmapType);
    }
}
