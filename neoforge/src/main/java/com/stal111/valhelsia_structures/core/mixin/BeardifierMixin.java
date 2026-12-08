package com.stal111.valhelsia_structures.core.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.stal111.valhelsia_structures.common.world.structures.ValhelsiaJigsawStructure;
import com.stal111.valhelsia_structures.common.world.structures.pools.ValhelsiaPoolElementWrapper;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.structure.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * @author Valhelsia Team
 * @since 2022-11-29
 */
@Mixin(Beardifier.class)
public class BeardifierMixin {

    @WrapOperation(
            method = "lambda$forStructuresInChunk$0",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/levelgen/structure/Structure;terrainAdaptation()Lnet/minecraft/world/level/levelgen/structure/TerrainAdjustment;"))
    private static TerrainAdjustment valhelsia_forStructuresInChunk(Structure structure, Operation<TerrainAdjustment> original) {
        if (structure instanceof ValhelsiaJigsawStructure valhelsiaJigsawStructure && valhelsiaJigsawStructure.hasIndividualTerrainAdjustment()) {
            return TerrainAdjustment.BEARD_THIN;
        }

        return original.call(structure);
    }

    @WrapOperation(
            method = "forStructuresInChunk",
            at = @At(
                    value = "NEW",
                    target = "(Lnet/minecraft/world/level/levelgen/structure/BoundingBox;Lnet/minecraft/world/level/levelgen/structure/TerrainAdjustment;I)Lnet/minecraft/world/level/levelgen/Beardifier$Rigid;"))
    private static Beardifier.Rigid valhelsia_overrideTerrainAdjustment(
            BoundingBox box,
            TerrainAdjustment terrainAdjustment,
            int groundLevelDelta,
            Operation<Beardifier.Rigid> original,
            @Local StructureStart start,
            @Local StructurePiece structurePiece) {
        if (start.getStructure() instanceof ValhelsiaJigsawStructure valhelsiaJigsawStructure
                && valhelsiaJigsawStructure.hasIndividualTerrainAdjustment()
                && structurePiece instanceof PoolElementStructurePiece piece
                && piece.getElement() instanceof ValhelsiaPoolElementWrapper wrapper) {
            terrainAdjustment = wrapper.getTerrainAdjustment();
        }

        return original.call(box, terrainAdjustment, groundLevelDelta);
    }
}
