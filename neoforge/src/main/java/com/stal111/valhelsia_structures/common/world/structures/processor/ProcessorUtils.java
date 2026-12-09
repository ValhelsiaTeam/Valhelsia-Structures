package com.stal111.valhelsia_structures.common.world.structures.processor;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.StructureBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.StructureMode;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

import java.util.Optional;

final class ProcessorUtils {

    private ProcessorUtils() {
    }

    static Optional<String> getDataMetadata(StructureTemplate.StructureBlockInfo blockInfo) {
        if (!blockInfo.state().is(Blocks.STRUCTURE_BLOCK) || blockInfo.state().getValue(StructureBlock.MODE) != StructureMode.DATA) {
            return Optional.empty();
        }

        CompoundTag nbt = blockInfo.nbt();

        if (nbt == null) {
            return Optional.empty();
        }

        return nbt.getString("metadata");
    }

    static boolean canReplaceWithLeg(BlockState state) {
        return state.isAir() || !state.getFluidState().isEmpty();
    }

    static boolean hasChunk(LevelReader level, BlockPos pos) {
        return level.hasChunk(SectionPos.blockToSectionCoord(pos.getX()), SectionPos.blockToSectionCoord(pos.getZ()));
    }

    static void setBlockInChunk(LevelReader level, BlockPos pos, BlockState state) {
        level.getChunk(pos).setBlockState(pos, state, Block.UPDATE_CLIENTS);
    }
}
