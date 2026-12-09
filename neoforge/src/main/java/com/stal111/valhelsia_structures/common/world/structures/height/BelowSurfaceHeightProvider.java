package com.stal111.valhelsia_structures.common.world.structures.height;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.valhelsia_structures.core.init.world.ModStructureHeightProviderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.OptionalInt;

/**
 * @author Valhelsia Team
 * @since 2022-10-28
 */
public record BelowSurfaceHeightProvider(
        VerticalAnchor minInclusive,
        int surfaceOffset,
        Heightmap.Types heightmapType
) implements BoundedHeightProvider {

    public static final int DEFAULT_SURFACE_OFFSET = 12;

    public static final MapCodec<BelowSurfaceHeightProvider> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            VerticalAnchor.CODEC.fieldOf("min_inclusive").forGetter(BelowSurfaceHeightProvider::minInclusive),
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("surface_offset", DEFAULT_SURFACE_OFFSET).forGetter(BelowSurfaceHeightProvider::surfaceOffset),
            Heightmap.Types.CODEC.optionalFieldOf("heightmap_type", Heightmap.Types.WORLD_SURFACE_WG).forGetter(BelowSurfaceHeightProvider::heightmapType)
    ).apply(instance, BelowSurfaceHeightProvider::new));

    public BelowSurfaceHeightProvider(VerticalAnchor minInclusive, Heightmap.Types heightmapType) {
        this(minInclusive, DEFAULT_SURFACE_OFFSET, heightmapType);
    }

    @Override
    public OptionalInt sample(BlockPos pos, Structure.GenerationContext context) {
        int min = this.minY(pos, context);
        int max = this.maxY(pos, context);

        return OptionalInt.of(Mth.randomBetweenInclusive(context.random(), min, max));
    }

    @Override
    public int minY(BlockPos pos, Structure.GenerationContext context) {
        return this.minInclusive.resolveY(StructureHeightProvider.getWorldGenerationContext(context));
    }

    @Override
    public int maxY(BlockPos pos, Structure.GenerationContext context) {
        return Math.max(this.minY(pos, context), context.chunkGenerator().getFirstOccupiedHeight(pos.getX(), pos.getZ(), this.heightmapType, context.heightAccessor(), context.randomState()) - this.surfaceOffset);
    }

    @Override
    public StructureHeightProviderType<?> getType() {
        return ModStructureHeightProviderTypes.BELOW_SURFACE_HEIGHT.get();
    }
}
