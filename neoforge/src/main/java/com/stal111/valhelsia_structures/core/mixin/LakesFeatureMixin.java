package com.stal111.valhelsia_structures.core.mixin;

import com.stal111.valhelsia_structures.common.world.structures.ValhelsiaJigsawStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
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

    @Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;offset(III)Lnet/minecraft/core/BlockPos;"), method = "place", cancellable = true)
    private void valhelsia_checkForStructures(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin, CallbackInfoReturnable<Boolean> cir) {
        if (level instanceof ServerLevel serverLevel) {
            if (!serverLevel.structureManager().startsForStructure(origin.getX(), origin.getZ(), structure -> {
                return structure instanceof ValhelsiaJigsawStructure && structure.step() == GenerationStep.Decoration.SURFACE_STRUCTURES;
            }).isEmpty()) {
                cir.setReturnValue(false);
            }
        }
    }
}
