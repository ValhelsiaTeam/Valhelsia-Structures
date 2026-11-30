package com.stal111.valhelsia_structures.common.world.structures.placement;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkGeneratorStructureState;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.levelgen.structure.placement.AbstractSpreadingStructurePlacement;
import net.minecraft.world.level.levelgen.structure.placement.RandomSpreadType;
import net.minecraft.world.level.levelgen.structure.placement.StructurePlacement;

import javax.annotation.Nonnull;
import java.util.List;
import java.util.Optional;

/**
 * @author Valhelsia Team
 * @since 2022-12-22
 */
public class ValhelsiaStructurePlacement extends AbstractSpreadingStructurePlacement {

    public static final MapCodec<ValhelsiaStructurePlacement> CODEC = RecordCodecBuilder.<ValhelsiaStructurePlacement>mapCodec(instance -> {
        var placementCodec = placementCodec(instance);

        return instance.group(
                placementCodec.t1(),
                placementCodec.t2(),
                placementCodec.t3(),
                placementCodec.t4(),
                placementCodec.t5(),
                Codec.intRange(0, 4096).fieldOf("spacing").forGetter(ValhelsiaStructurePlacement::spacing),
                Codec.intRange(0, 4096).fieldOf("separation").forGetter(ValhelsiaStructurePlacement::separation),
                RandomSpreadType.CODEC.optionalFieldOf("spread_type", RandomSpreadType.LINEAR).forGetter(ValhelsiaStructurePlacement::spreadType),
                Codec.list(ExclusionZone.CODEC).fieldOf("exclusion_zones").forGetter(ValhelsiaStructurePlacement::getExclusionZones)
        ).apply(instance, ValhelsiaStructurePlacement::new);
    }).flatXmap(placement -> {
        return placement.spacing() <= placement.separation() ? DataResult.error(() -> "Spacing has to be larger than separation") : DataResult.success(placement);
    }, DataResult::success);

    private final int spacing;
    private final int separation;
    private final RandomSpreadType spreadType;
    private final List<ExclusionZone> exclusionZones;

    public ValhelsiaStructurePlacement(int salt, int spacing, int separation, List<ExclusionZone> exclusionZones) {
        super(Vec3i.ZERO, FrequencyReductionMethod.DEFAULT, 1.0F, salt, Optional.empty());
        this.spacing = spacing;
        this.separation = separation;
        this.spreadType = RandomSpreadType.LINEAR;
        this.exclusionZones = exclusionZones;
    }

    public ValhelsiaStructurePlacement(Vec3i locateOffset, FrequencyReductionMethod frequencyReductionMethod, float frequency, int salt, Optional<ExclusionZone> exclusionZone, int spacing, int separation, RandomSpreadType randomSpreadType, List<ExclusionZone> exclusionZones) {
        super(locateOffset, frequencyReductionMethod, frequency, salt, exclusionZone);
        this.spacing = spacing;
        this.separation = separation;
        this.spreadType = randomSpreadType;
        this.exclusionZones = exclusionZones;
    }

    @Override
    public boolean isStructureChunk(@Nonnull ChunkGeneratorStructureState structureState, int xPos, int zPos) {
        if (!this.isPlacementChunk(structureState, xPos, zPos)) {
            return false;
        } else if (this.frequency() < 1.0F && !this.frequencyReductionMethod().shouldGenerate(structureState.getLevelSeed(), this.salt(), xPos, zPos, this.frequency())) {
            return false;
        }

        for (ExclusionZone exclusionZone : this.exclusionZones) {
            StructurePlacement placement = exclusionZone.otherSet().value().placement();

            for(int i = xPos - exclusionZone.chunkCount(); i <= xPos + exclusionZone.chunkCount(); ++i) {
                for (int j = zPos - exclusionZone.chunkCount(); j <= zPos + exclusionZone.chunkCount(); ++j) {
                    if (placement instanceof ValhelsiaStructurePlacement valhelsiaStructurePlacement) {
                        if (valhelsiaStructurePlacement.isPlacementChunk(structureState, xPos, zPos)) {
                            return false;
                        } else if (valhelsiaStructurePlacement.frequency() < 1.0F && valhelsiaStructurePlacement.frequencyReductionMethod().shouldGenerate(structureState.getLevelSeed(), valhelsiaStructurePlacement.salt(), xPos, zPos, valhelsiaStructurePlacement.frequency())) {
                            return false;
                        }
                    }
                }
            }
        }

        return true;
    }

    public ChunkPos getPotentialStructureChunk(long seed, int sourceX, int sourceZ) {
        int spacedGridX = Math.floorDiv(sourceX, this.spacing);
        int spacedGridZ = Math.floorDiv(sourceZ, this.spacing);
        WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(0L));
        random.setLargeFeatureWithSalt(seed, spacedGridX, spacedGridZ, this.salt());
        int limit = this.spacing - this.separation;
        int spreadX = this.spreadType.evaluate(random, limit);
        int spreadZ = this.spreadType.evaluate(random, limit);
        return new ChunkPos(spacedGridX * this.spacing + spreadX, spacedGridZ * this.spacing + spreadZ);
    }

    @Override
    protected boolean isPlacementChunk(ChunkGeneratorStructureState state, int sourceX, int sourceZ) {
        ChunkPos chunkPos = this.getPotentialStructureChunk(state.getLevelSeed(), sourceX, sourceZ);
        return chunkPos.x() == sourceX && chunkPos.z() == sourceZ;
    }

    public int spacing() {
        return this.spacing;
    }

    public int separation() {
        return this.separation;
    }

    public RandomSpreadType spreadType() {
        return this.spreadType;
    }

    public List<ExclusionZone> getExclusionZones() {
        return this.exclusionZones;
    }

    @Override
    public MapCodec<? extends AbstractSpreadingStructurePlacement> codec() {
        return CODEC;
    }
}
