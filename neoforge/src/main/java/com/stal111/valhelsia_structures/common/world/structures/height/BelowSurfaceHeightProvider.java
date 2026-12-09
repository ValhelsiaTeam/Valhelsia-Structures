package com.stal111.valhelsia_structures.common.world.structures.height;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.valhelsia_structures.core.init.world.ModStructureHeightProviderTypes;
import net.minecraft.core.BlockPos;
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
        Heightmap.Types heightmapType
) implements BoundedHeightProvider {

    public static final MapCodec<BelowSurfaceHeightProvider> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            VerticalAnchor.CODEC.fieldOf("min_inclusive").forGetter(BelowSurfaceHeightProvider::minInclusive),
            Heightmap.Types.CODEC.optionalFieldOf("heightmap_type", Heightmap.Types.WORLD_SURFACE_WG).forGetter(BelowSurfaceHeightProvider::heightmapType)
    ).apply(instance, BelowSurfaceHeightProvider::new));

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
        return Math.max(this.minY(pos, context), context.chunkGenerator().getFirstOccupiedHeight(pos.getX(), pos.getZ(), this.heightmapType, context.heightAccessor(), context.randomState()) - 12);
    }

    @Override
    public StructureHeightProviderType<?> getType() {
        return ModStructureHeightProviderTypes.BELOW_SURFACE_HEIGHT.get();
    }
}
