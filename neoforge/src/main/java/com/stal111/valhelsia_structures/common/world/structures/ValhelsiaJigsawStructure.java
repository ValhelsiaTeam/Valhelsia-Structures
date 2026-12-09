package com.stal111.valhelsia_structures.common.world.structures;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.valhelsia_structures.common.world.structures.height.StructureHeightProvider;
import com.stal111.valhelsia_structures.core.init.world.ModStructureTypes;
import com.stal111.valhelsia_structures.utils.StructureUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.NoiseColumn;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.DimensionPadding;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import org.jetbrains.annotations.Nullable;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

/**
 * Base class for all structures added by the mod. Provides a few additional placement checks and configuration options over the {@link net.minecraft.world.level.levelgen.structure.structures.JigsawStructure}.
 *
 * @author Valhelsia Team
 * @since 2020-03-22
 */
public class ValhelsiaJigsawStructure extends Structure {

    public static final MapCodec<ValhelsiaJigsawStructure> CODEC = RecordCodecBuilder.<ValhelsiaJigsawStructure>mapCodec(instance -> instance.group(
            settingsCodec(instance),
            ValhelsiaStructureSettings.CODEC.forGetter(structure -> structure.settings),
            StructureTemplatePool.CODEC.fieldOf("start_pool").forGetter(structure -> structure.startPool),
            Codec.intRange(0, 7).fieldOf("size").forGetter(structure -> structure.maxDepth),
            StructureHeightProvider.CODEC.optionalFieldOf("start_height").forGetter(structure -> Optional.ofNullable(structure.startHeight)),
            Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(structure -> Optional.ofNullable(structure.projectStartToHeightmap)),
            JigsawStructure.MaxDistance.CODEC.fieldOf("max_distance_from_center").forGetter(structure -> structure.maxDistanceFromCenter)
    ).apply(instance, (structureSettings, valhelsiaStructureSettings, startPool, integer, structureHeightProvider, types, integer2) -> {
        return new ValhelsiaJigsawStructure(structureSettings, valhelsiaStructureSettings, startPool, integer, structureHeightProvider.orElse(null), types.orElse(null), integer2);
    })).flatXmap(ValhelsiaJigsawStructure::validate, ValhelsiaJigsawStructure::validate);

    private final ValhelsiaStructureSettings settings;
    private final Holder<StructureTemplatePool> startPool;

    private final int maxDepth;
    @Nullable
    private final StructureHeightProvider startHeight;
    @Nullable
    private final Heightmap.Types projectStartToHeightmap;
    private final JigsawStructure.MaxDistance maxDistanceFromCenter;

    public ValhelsiaJigsawStructure(StructureSettings settings, ValhelsiaStructureSettings valhelsiaStructureSettings, Holder<StructureTemplatePool> startPool, int maxDepth, @Nullable StructureHeightProvider startHeight, @Nullable Heightmap.Types projectStartToHeightmap, JigsawStructure.MaxDistance maxDistanceFromCenter) {
        super(settings);
        this.settings = valhelsiaStructureSettings;
        this.startPool = startPool;
        this.maxDepth = maxDepth;
        this.startHeight = startHeight;
        this.projectStartToHeightmap = projectStartToHeightmap;
        this.maxDistanceFromCenter = maxDistanceFromCenter;
    }

    private static DataResult<ValhelsiaJigsawStructure> validate(ValhelsiaJigsawStructure structure) {
        int margin = structure.boundingBoxMargin();
        if (structure.maxDistanceFromCenter.horizontal() + margin > 128) {
            return DataResult.error(() -> "Structure size including terrain adaptation must not exceed 128");
        }

        if (structure.startHeight == null && structure.projectStartToHeightmap == null) {
            return DataResult.error(() -> "Structure must specify either 'start_height' or 'project_start_to_heightmap'");
        }

        if (structure.startHeight != null && structure.projectStartToHeightmap != null) {
            return DataResult.error(() -> "Structure cannot specify both 'start_height' and 'project_start_to_heightmap'");
        }

        return DataResult.success(structure);
    }

    private int boundingBoxMargin() {
        return this.settings.customMargin().orElseGet(() ->
                this.terrainAdaptation() != TerrainAdjustment.NONE || this.hasIndividualTerrainAdjustment() ? 12 : 0
        );
    }

    private boolean canGenerate(Structure.GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();
        BlockPos pos = chunkPos.getWorldPosition();
        ChunkGenerator generator = context.chunkGenerator();

        // Check if the surface is flat
        if (this.settings.flatnessDelta().isPresent() && !StructureUtils.isSurfaceFlat(context, 15, this.settings.flatnessDelta().get())) {
            return false;
        }

        // Check for water
        if (!this.canGenerateOnWater()) {
            int landHeight = generator.getFirstOccupiedHeight(pos.getX(), pos.getZ(), Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());

            NoiseColumn columnOfBlocks = generator.getBaseColumn(pos.getX(), pos.getZ(), context.heightAccessor(), context.randomState());
            BlockState topBlock = columnOfBlocks.getBlock(landHeight);

            if (!topBlock.getFluidState().isEmpty()) {
                return false;
            }
        }

        return true;
    }


    @Nonnull
    @Override
    public Optional<GenerationStub> findGenerationPoint(@Nonnull GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();

        if (!this.canGenerate(context)) {
            return Optional.empty();
        }

        BlockPos pos = chunkPos.getWorldPosition();

        OptionalInt y = OptionalInt.of(0);

        if (this.startHeight != null) {
            y = this.startHeight.sample(pos, context);
        }

        if (y.isEmpty()) {
            return Optional.empty();
        }

        return JigsawPlacement.addPieces(
                context,
                this.startPool,
                Optional.empty(),
                this.maxDepth,
                pos.atY(y.getAsInt()),
                true,
                Optional.ofNullable(this.projectStartToHeightmap),
                this.maxDistanceFromCenter,
                PoolAliasLookup.create(List.of(), pos, context.seed()),
                DimensionPadding.ZERO,
                this.settings.liquidSettings()
        );
    }

    @Nonnull
    @Override
    public StructureType<?> type() {
        return ModStructureTypes.VALHELSIA_JIGSAW_STRUCTURE.get();
    }

    public boolean canGenerateOnWater() {
        return this.step() == GenerationStep.Decoration.UNDERGROUND_STRUCTURES;
    }

    @Nonnull
    @Override
    public BoundingBox adjustBoundingBox(@Nonnull BoundingBox boundingBox) {
        int margin = this.boundingBoxMargin();
        return margin > 0 ? boundingBox.inflatedBy(margin) : boundingBox;
    }

    public boolean hasIndividualTerrainAdjustment() {
        return this.settings.individualTerrainAdjustment();
    }
}