package com.stal111.valhelsia_structures.common.world.structures.height;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.valhelsia_structures.core.init.world.ModStructureHeightProviderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.OptionalInt;

/**
 * @author Valhelsia Team
 * @since 2022-12-14
 */
public record SurfaceHeightProvider(
        VerticalAnchor minInclusive,
        VerticalAnchor maxInclusive,
        Heightmap.Types heightmapType
) implements BoundedHeightProvider {

    public static final MapCodec<SurfaceHeightProvider> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            VerticalAnchor.CODEC.fieldOf("min_inclusive").forGetter(SurfaceHeightProvider::minInclusive),
            VerticalAnchor.CODEC.fieldOf("max_inclusive").forGetter(SurfaceHeightProvider::maxInclusive),
            Heightmap.Types.CODEC.optionalFieldOf("heightmap_type", Heightmap.Types.WORLD_SURFACE_WG).forGetter(SurfaceHeightProvider::heightmapType)
    ).apply(instance, SurfaceHeightProvider::new));

    @Override
    public OptionalInt sample(BlockPos pos, Structure.GenerationContext context) {
        int height = context.chunkGenerator().getFirstFreeHeight(pos.getX(), pos.getZ(), this.heightmapType, context.heightAccessor(), context.randomState());

        int min = this.minY(pos, context);
        int max = this.maxY(pos, context);

        if (height < min || height > max) {
            return OptionalInt.empty();
        }

        return OptionalInt.of(height);
    }

    @Override
    public int minY(BlockPos pos, Structure.GenerationContext context) {
        return this.minInclusive.resolveY(StructureHeightProvider.getWorldGenerationContext(context));
    }

    @Override
    public int maxY(BlockPos pos, Structure.GenerationContext context) {
        return this.maxInclusive.resolveY(StructureHeightProvider.getWorldGenerationContext(context));
    }

    @Override
    public StructureHeightProviderType<?> getType() {
        return ModStructureHeightProviderTypes.SURFACE_HEIGHT.get();
    }
}
