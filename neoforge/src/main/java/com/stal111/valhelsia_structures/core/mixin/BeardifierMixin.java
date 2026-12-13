package com.stal111.valhelsia_structures.core.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.stal111.valhelsia_structures.common.world.structures.ValhelsiaJigsawStructure;
import com.stal111.valhelsia_structures.common.world.structures.pools.ValhelsiaPoolElementWrapper;
import net.minecraft.world.level.levelgen.Beardifier;
import net.minecraft.world.level.levelgen.structure.*;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.function.Predicate;

/**
 * @author Valhelsia Team
 * @since 2022-11-29
 */
@Mixin(Beardifier.class)
public class BeardifierMixin {

    @ModifyArg(
            method = "forStructuresInChunk",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/StructureManager;startsForStructure(IILjava/util/function/Predicate;)Ljava/util/List;"
            ),
            index = 2
    )
    private static Predicate<Structure> valhelsia_includeIndividualTerrainAdjustment(Predicate<Structure> predicate) {
        return structure -> predicate.test(structure) || (structure instanceof ValhelsiaJigsawStructure valhelsia && valhelsia.hasIndividualTerrainAdjustment());
    }

    @ModifyExpressionValue(
            method = "forStructuresInChunk",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/levelgen/structure/pools/StructurePoolElement;getProjection()Lnet/minecraft/world/level/levelgen/structure/pools/StructureTemplatePool$Projection;"
            )
    )
    private static StructureTemplatePool.Projection valhelsia_skipNoneTerrainAdjustment(
            StructureTemplatePool.Projection original,
            @Local(name = "start") StructureStart start,
            @Local(name = "terrainAdjustment") TerrainAdjustment terrainAdjustment,
            @Local(name = "poolPiece") PoolElementStructurePiece poolPiece
    ) {
        if (original == StructureTemplatePool.Projection.RIGID && valhelsia_getEffectiveTerrainAdjustment(start, poolPiece, terrainAdjustment) == TerrainAdjustment.NONE) {
            return StructureTemplatePool.Projection.TERRAIN_MATCHING;
        }

        return original;
    }

    @WrapOperation(
            method = "forStructuresInChunk",
            slice = @Slice(
                    from = @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/world/level/levelgen/structure/pools/StructurePoolElement;getProjection()Lnet/minecraft/world/level/levelgen/structure/pools/StructureTemplatePool$Projection;"
                    ),
                    to = @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/world/level/levelgen/structure/PoolElementStructurePiece;getJunctions()Ljava/util/List;"
                    )
            ),
            at = @At(
                    value = "NEW",
                    target = "(Lnet/minecraft/world/level/levelgen/structure/BoundingBox;Lnet/minecraft/world/level/levelgen/structure/TerrainAdjustment;I)Lnet/minecraft/world/level/levelgen/Beardifier$Rigid;"
            )
    )
    private static Beardifier.Rigid valhelsia_overrideTerrainAdjustment(
            BoundingBox box,
            TerrainAdjustment terrainAdjustment,
            int groundLevelDelta,
            Operation<Beardifier.Rigid> original,
            @Local(name = "start") StructureStart start,
            @Local(name = "poolPiece") PoolElementStructurePiece poolPiece
    ) {
        terrainAdjustment = valhelsia_getEffectiveTerrainAdjustment(start, poolPiece, terrainAdjustment);
        return original.call(box, terrainAdjustment, groundLevelDelta);
    }

    @Unique
    private static TerrainAdjustment valhelsia_getEffectiveTerrainAdjustment(
            StructureStart start,
            PoolElementStructurePiece piece,
            TerrainAdjustment terrainAdjustment
    ) {
        if (start.getStructure() instanceof ValhelsiaJigsawStructure valhelsia && valhelsia.hasIndividualTerrainAdjustment() && piece.getElement() instanceof ValhelsiaPoolElementWrapper wrapper) {
            return wrapper.getTerrainAdjustment();
        }

        return terrainAdjustment;
    }
}
