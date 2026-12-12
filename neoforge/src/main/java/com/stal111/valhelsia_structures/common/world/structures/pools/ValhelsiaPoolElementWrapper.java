package com.stal111.valhelsia_structures.common.world.structures.pools;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.stal111.valhelsia_structures.core.init.world.ModStructurePoolElementTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.List;

public class ValhelsiaPoolElementWrapper extends StructurePoolElement {

    public static final MapCodec<ValhelsiaPoolElementWrapper> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StructurePoolElement.CODEC.fieldOf("element").forGetter(elementWrapper -> elementWrapper.element),
            TerrainAdjustment.CODEC.fieldOf("override_terrain_adaptation").forGetter(elementWrapper -> elementWrapper.terrainAdjustment)
    ).apply(instance, ValhelsiaPoolElementWrapper::new));

    private final StructurePoolElement element;
    private final TerrainAdjustment terrainAdjustment;

    public ValhelsiaPoolElementWrapper(StructurePoolElement element, TerrainAdjustment terrainAdjustment) {
        super(element.getProjection(), element.getCornerConstraint());
        this.element = element;
        this.terrainAdjustment = terrainAdjustment;
    }

    @Override
    public Vec3i getSize(StructureTemplateManager structureTemplateManager, Rotation rotation) {
        return this.element.getSize(structureTemplateManager, rotation);
    }

    @Override
    public List<StructureTemplate.JigsawBlockInfo> getShuffledJigsawBlocks(StructureTemplateManager structureTemplateManager, BlockPos pos, Rotation rotation, RandomSource random) {
        return this.element.getShuffledJigsawBlocks(structureTemplateManager, pos, rotation, random);
    }

    @Override
    public BoundingBox getBoundingBox(StructureTemplateManager structureTemplateManager, BlockPos pos, Rotation rotation) {
        return this.element.getBoundingBox(structureTemplateManager, pos, rotation);
    }

    @Override
    public boolean place(StructureTemplateManager structureTemplateManager, WorldGenLevel level, StructureManager structureManager, ChunkGenerator generator, BlockPos offset, BlockPos pos, Rotation rotation, BoundingBox box, RandomSource random, LiquidSettings liquidSettings, boolean keepJigsaws) {
        return this.element.place(structureTemplateManager, level, structureManager, generator, offset, pos, rotation, box, random, liquidSettings, keepJigsaws);
    }

    @Override
    public void handleDataMarker(LevelAccessor level, StructureTemplate.StructureBlockInfo dataMarker, BlockPos position, Rotation rotation, RandomSource random, BoundingBox chunkBB) {
        this.element.handleDataMarker(level, dataMarker, position, rotation, random, chunkBB);
    }

    @Override
    public StructurePoolElement setProjection(StructureTemplatePool.Projection projection) {
        super.setProjection(projection);
        this.element.setProjection(projection);
        return this;
    }

    @Override
    public int getGroundLevelDelta() {
        return this.element.getGroundLevelDelta();
    }

    public TerrainAdjustment getTerrainAdjustment() {
        return this.terrainAdjustment;
    }

    @Override
    public StructurePoolElementType<?> getType() {
        return ModStructurePoolElementTypes.VALHELSIA_POOL_ELEMENT_WRAPPER.get();
    }

    @Override
    public String toString() {
        return "ValhelsiaWrapper[" + this.element + ", terrainAdjustment=" + this.terrainAdjustment + "]";
    }
}
