package com.stal111.valhelsia_structures.common.world.structures.processor;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.Optional;

/**
 * @author Valhelsia Team
 * @since 2022-11-30
 */
public record SpawnerRoomLegProcessor(BlockState block, BlockState slabBlock) implements StructureProcessor {

    public static final MapCodec<SpawnerRoomLegProcessor> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            BlockState.CODEC.fieldOf("block").forGetter(SpawnerRoomLegProcessor::block),
            BlockState.CODEC.fieldOf("slab_block").forGetter(SpawnerRoomLegProcessor::slabBlock)
    ).apply(instance, SpawnerRoomLegProcessor::new));

    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos targetPosition, BlockPos referencePos, BlockPos templateRelativePos, StructureTemplate.StructureBlockInfo processedBlockInfo, StructurePlaceSettings settings) {
        Optional<String> metadata = ProcessorUtils.getDataMetadata(processedBlockInfo);

        if (metadata.isEmpty()) {
            return processedBlockInfo;
        }

        String data = metadata.get();
        if (data.startsWith("support_leg")) {
            BlockPos startPos = processedBlockInfo.pos();
            BlockPos.MutableBlockPos mutable = startPos.below().mutable();

            while (mutable.getY() > level.getMinY() && mutable.getY() < level.getMaxY()) {
                if (!this.placeBlock(level, mutable, this.block)) {
                    break;
                }

                mutable.move(Direction.DOWN);
            }

            String[] parts = data.split(";", 2);
            Direction direction = parts.length == 2 ? Direction.byName(parts[1]) : null;

            if (direction != null) {
                direction = settings.getRotation().rotate(settings.getMirror().mirror(direction));

                mutable = startPos.below().mutable().move(direction);
                this.placeBlock(level, mutable, this.slabBlock);

                mutable.move(direction.getClockWise());
                this.placeBlock(level, mutable, this.slabBlock);

                mutable.move(direction.getOpposite());
                this.placeBlock(level, mutable, this.slabBlock);
            }

            return new StructureTemplate.StructureBlockInfo(startPos, this.block, null);
        }

        return processedBlockInfo;
    }

    @Override
    public MapCodec<? extends StructureProcessor> codec() {
        return CODEC;
    }

    private boolean placeBlock(LevelReader level, BlockPos pos, BlockState state) {
        if (!ProcessorUtils.hasChunk(level, pos)) {
            return false;
        }

        BlockState currentState = level.getBlockState(pos);

        if (ProcessorUtils.canReplaceWithLeg(currentState)) {
            ProcessorUtils.setBlockInChunk(level, pos, state);

            return true;
        }

        return false;
    }
}
