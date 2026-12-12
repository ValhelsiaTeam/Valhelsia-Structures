package com.stal111.valhelsia_structures.common.world.structures.processor;

import com.mojang.serialization.MapCodec;
import com.stal111.valhelsia_structures.core.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.material.Fluids;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * @author Valhelsia Team
 * @since 2022-12-12
 */
public class WitchHutLegProcessor implements StructureProcessor {

    public static final WitchHutLegProcessor INSTANCE = new WitchHutLegProcessor();

    public static final MapCodec<WitchHutLegProcessor> CODEC = MapCodec.unit(() -> WitchHutLegProcessor.INSTANCE);

    /**
     * Use {@link WitchHutLegProcessor#INSTANCE} instead of creating a new processor instance.
     */
    private WitchHutLegProcessor() {
    }

    @Nullable
    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos targetPosition, BlockPos referencePos, BlockPos templateRelativePos, StructureTemplate.StructureBlockInfo processedBlockInfo, StructurePlaceSettings settings) {
        Optional<String> metadata = ProcessorUtils.getDataMetadata(processedBlockInfo);
        if (metadata.isEmpty()) {
            return processedBlockInfo;
        }

        String data = metadata.get();
        if (data.equals("support_leg")) {
            BlockState postState = ModBlocks.WOODEN_POSTS.get(ModBlocks.WoodType.OAK).get().defaultBlockState()
                    .setValue(BlockStateProperties.AXIS, Direction.Axis.Y);
            return this.placeSupportLeg(level, processedBlockInfo.pos(), postState, true);
        } else if (data.equals("support_leg:log")) {
            BlockState logState = Blocks.OAK_LOG.defaultBlockState()
                    .setValue(BlockStateProperties.AXIS, Direction.Axis.Y);
            return this.placeSupportLeg(level, processedBlockInfo.pos(), logState, false);
        }

        return processedBlockInfo;
    }

    private StructureTemplate.StructureBlockInfo placeSupportLeg(LevelReader level, BlockPos startPos, BlockState baseState, boolean waterloggable) {
        if (ProcessorUtils.hasChunk(level, startPos)) {
            BlockPos.MutableBlockPos mutable = startPos.below().mutable();

            while (mutable.getY() > level.getMinY() && mutable.getY() < level.getMaxY()) {
                BlockState currentState = level.getBlockState(mutable);

                if (!ProcessorUtils.canReplaceWithLeg(currentState)) {
                    break;
                }

                ProcessorUtils.setBlockInChunk(level, mutable, this.withWaterlogging(baseState, currentState, waterloggable));
                mutable.move(Direction.DOWN);
            }
        }

        BlockState existingAtStart = ProcessorUtils.hasChunk(level, startPos) ? level.getBlockState(startPos) : Blocks.AIR.defaultBlockState();

        return new StructureTemplate.StructureBlockInfo(startPos, this.withWaterlogging(baseState, existingAtStart, waterloggable), null);
    }

    private BlockState withWaterlogging(BlockState baseState, BlockState existingState, boolean waterloggable) {
        if (!waterloggable) {
            return baseState;
        }

        return baseState.setValue(BlockStateProperties.WATERLOGGED, existingState.getFluidState().isSourceOfType(Fluids.WATER));
    }

    @Override
    public MapCodec<? extends StructureProcessor> codec() {
        return CODEC;
    }
}
