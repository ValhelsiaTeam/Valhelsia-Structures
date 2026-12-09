package com.stal111.valhelsia_structures.common.world.structures.height;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.valhelsia_structures.core.init.world.ModStructureHeightProviderTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;

import java.util.OptionalInt;

/**
 * Scans downward within a {@link BoundedHeightProvider}'s vertical range for a solid floor
 * directly beneath a vertical air pocket of at most {@code maxAirHeight} blocks.
 */
public record AirPocketHeightProvider(BoundedHeightProvider range, int maxAirHeight) implements BoundedHeightProvider {

    public static final int DEFAULT_MAX_AIR_HEIGHT = 8;

    public static final MapCodec<AirPocketHeightProvider> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BoundedHeightProvider.CODEC.fieldOf("range").forGetter(AirPocketHeightProvider::range),
            ExtraCodecs.POSITIVE_INT.optionalFieldOf("max_air_height", DEFAULT_MAX_AIR_HEIGHT).forGetter(AirPocketHeightProvider::maxAirHeight)
    ).apply(instance, AirPocketHeightProvider::new));

    public AirPocketHeightProvider(BoundedHeightProvider range) {
        this(range, DEFAULT_MAX_AIR_HEIGHT);
    }

    @Override
    public OptionalInt sample(BlockPos pos, Structure.GenerationContext context, Heightmap.Types heightmapType) {
        NoiseColumn columnOfBlocks = context.chunkGenerator().getBaseColumn(pos.getX(), pos.getZ(), context.heightAccessor(), context.randomState());

        int maxY = this.maxY(pos, context, heightmapType);
        int minY = this.minY(pos, context, heightmapType);

        if (maxY < minY) {
            return OptionalInt.empty();
        }

        BlockState aboveMax = columnOfBlocks.getBlock(maxY + 1);
        boolean seenCeiling = !aboveMax.isAir() && aboveMax.getFluidState().isEmpty();
        int airCount = 0;

        for (int y = maxY; y >= minY; y--) {
            BlockState state = columnOfBlocks.getBlock(y);

            if (state.isAir()) {
                if (seenCeiling) {
                    airCount++;
                }
            } else if (!state.getFluidState().isEmpty()) {
                seenCeiling = false;
                airCount = 0;
            } else {
                if (airCount > 0 && airCount <= this.maxAirHeight) {
                    return OptionalInt.of(y);
                }

                seenCeiling = true;
                airCount = 0;
            }
        }

        return OptionalInt.empty();
    }

    @Override
    public int minY(BlockPos pos, Structure.GenerationContext context, Heightmap.Types heightmapType) {
        return this.range.minY(pos, context, heightmapType);
    }

    @Override
    public int maxY(BlockPos pos, Structure.GenerationContext context, Heightmap.Types heightmapType) {
        return this.range.maxY(pos, context, heightmapType);
    }

    @Override
    public StructureHeightProviderType<?> getType() {
        return ModStructureHeightProviderTypes.AIR_POCKET_HEIGHT.get();
    }
}
