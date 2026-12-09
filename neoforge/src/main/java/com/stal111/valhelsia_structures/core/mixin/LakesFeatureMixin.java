package com.stal111.valhelsia_structures.core.mixin;

import com.stal111.valhelsia_structures.common.world.structures.ValhelsiaJigsawStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructureStart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Lakes Feature Mixin <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.core.mixin.LakesFeatureMixin
 *
 * @author Valhelsia Team
 * @since 2021-02-08
 */
@Mixin(LakeFeature.class)
public class LakesFeatureMixin {

    @Inject(
            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;offset(III)Lnet/minecraft/core/BlockPos;", ordinal = 0),
            method = "place",
            cancellable = true
    )
    private void valhelsia_checkForStructures(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin, CallbackInfoReturnable<Boolean> cir) {
        StructureManager structureManager;

        if (level instanceof WorldGenRegion region) {
            structureManager = region.getLevel().structureManager().forWorldGenRegion(region);
        } else if (level instanceof ServerLevel serverLevel) {
            structureManager = serverLevel.structureManager();
        } else {
            return;
        }

        BoundingBox lakeBox = new BoundingBox(
                origin.getX() - 8, origin.getY() - 4, origin.getZ() - 8,
                origin.getX() + 7, origin.getY() + 3, origin.getZ() + 7
        );

        int minChunkX = SectionPos.blockToSectionCoord(lakeBox.minX());
        int maxChunkX = SectionPos.blockToSectionCoord(lakeBox.maxX());
        int minChunkZ = SectionPos.blockToSectionCoord(lakeBox.minZ());
        int maxChunkZ = SectionPos.blockToSectionCoord(lakeBox.maxZ());

        for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
                if (level instanceof WorldGenRegion region && !region.hasChunk(chunkX, chunkZ)) {
                    continue;
                }

                for (StructureStart start : structureManager.startsForStructure(chunkX, chunkZ, ValhelsiaJigsawStructure.class::isInstance)) {
                    if (start.getBoundingBox().intersects(lakeBox)) {
                        cir.setReturnValue(false);
                        return;
                    }
                }
            }
        }
    }
}
