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
import net.minecraft.core.HolderSet;
import net.minecraft.core.QuartPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.NoiseColumn;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.DimensionPadding;
import net.minecraft.world.level.levelgen.structure.pools.JigsawPlacement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasLookup;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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
            Codec.intRange(0, JigsawStructure.MAX_DEPTH).fieldOf("size").forGetter(structure -> structure.maxDepth),
            StructureHeightProvider.CODEC.optionalFieldOf("start_height").forGetter(structure -> Optional.ofNullable(structure.startHeight)),
            Heightmap.Types.CODEC.optionalFieldOf("project_start_to_heightmap").forGetter(structure -> Optional.ofNullable(structure.projectStartToHeightmap)),
            JigsawStructure.MaxDistance.CODEC.fieldOf("max_distance_from_center").forGetter(structure -> structure.maxDistanceFromCenter)
    ).apply(instance, (structureSettings, valhelsiaStructureSettings, startPool, maxDepth, startHeight, projectStartToHeightmap, maxDistanceFromCenter) ->
            new ValhelsiaJigsawStructure(structureSettings, valhelsiaStructureSettings, startPool, maxDepth, startHeight.orElse(null), projectStartToHeightmap.orElse(null), maxDistanceFromCenter)
    )).flatXmap(ValhelsiaJigsawStructure::validate, ValhelsiaJigsawStructure::validate);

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
        ChunkGenerator generator = context.chunkGenerator();

        // Check if the surface is flat
        if (this.settings.flatnessDelta().isPresent() && !StructureUtils.isSurfaceFlat(context, 15, this.settings.flatnessDelta().get())) {
            return false;
        }

        // Check for water
        if (!this.canGenerateOnWater()) {
            int centerX = chunkPos.getMiddleBlockX();
            int centerZ = chunkPos.getMiddleBlockZ();
            int landHeight = generator.getFirstOccupiedHeight(centerX, centerZ, Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor(), context.randomState());

            NoiseColumn columnOfBlocks = generator.getBaseColumn(centerX, centerZ, context.heightAccessor(), context.randomState());
            BlockState topBlock = columnOfBlocks.getBlock(landHeight);

            return topBlock == null || topBlock.getFluidState().isEmpty();
        }

        return true;
    }


    @NotNull
    @Override
    public Optional<GenerationStub> findGenerationPoint(@NotNull GenerationContext context) {
        ChunkPos chunkPos = context.chunkPos();

        if (!this.canGenerate(context)) {
            return Optional.empty();
        }

        BlockPos pos = chunkPos.getWorldPosition();

        int y = 0;
        if (this.startHeight != null) {
            OptionalInt sampled = this.startHeight.sample(pos, context);

            if (sampled.isEmpty()) {
                return Optional.empty();
            }
            y = sampled.getAsInt();
        }

        Optional<GenerationStub> stub = JigsawPlacement.addPieces(
                context,
                this.startPool,
                Optional.empty(),
                this.maxDepth,
                pos.atY(y),
                true,
                Optional.ofNullable(this.projectStartToHeightmap),
                this.maxDistanceFromCenter,
                PoolAliasLookup.EMPTY,
                DimensionPadding.ZERO,
                this.settings.liquidSettings()
        );

        if (this.settings.biomeCondition().isPresent()) {
            HolderSet<Biome> condition = this.settings.biomeCondition().get();
            if (condition.size() > 0) {
                return stub.filter(generationStub -> {
                    BlockPos stubPos = generationStub.position();
                    Holder<Biome> biome = context.noiseBiomeResolver().getNoiseBiome(
                            QuartPos.fromBlock(stubPos.getX()),
                            QuartPos.fromBlock(stubPos.getY()),
                            QuartPos.fromBlock(stubPos.getZ())
                    );
                    return condition.contains(biome);
                });
            }
        }

        return stub;
    }

    @NotNull
    @Override
    public StructureType<?> type() {
        return ModStructureTypes.VALHELSIA_JIGSAW_STRUCTURE.get();
    }

    public boolean canGenerateOnWater() {
        return this.settings.canGenerateOnWater();
    }

    @NotNull
    @Override
    public BoundingBox adjustBoundingBox(@NotNull BoundingBox boundingBox) {
        int margin = this.boundingBoxMargin();
        return margin > 0 ? boundingBox.inflatedBy(margin) : boundingBox;
    }

    public boolean hasIndividualTerrainAdjustment() {
        return this.settings.individualTerrainAdjustment();
    }
}