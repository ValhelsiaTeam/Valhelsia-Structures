package com.stal111.valhelsia_structures.core.mixin;

import net.minecraft.client.renderer.block.ModelBlockRenderer;
import org.spongepowered.asm.mixin.Mixin;

/**
 * Block Model Renderer Mixin <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.core.mixin.BlockModelRendererMixin
 *
 * @author Valhelsia Team
 * @since 2021-03-25
 */
@Mixin(ModelBlockRenderer.class)
public abstract class BlockModelRendererMixin {

//    @ModifyVariable(at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/block/ModelBlockRenderer;putQuadData(Lnet/minecraft/world/level/BlockAndTintGetter;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/core/BlockPos;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/renderer/block/model/BakedQuad;FFFFIIIII)V"), method = "renderModelFaceFlat", ordinal = 0, argsOnly = true)
//    private int valhelsia_renderModelFaceFlat(int value, BlockAndTintGetter level, BlockState state, BlockPos pos) {
//        if (state.is(ModTags.Blocks.SLEEPING_BAGS)) {
//            DoubleBlockCombiner.NeighborCombineResult<BlockPos> neighborCombineResult = BrightnessCombinerUtils.combineWithNeigbour(BedBlock::getBlockType, BedBlock::getConnectedDirection, ChestBlock.FACING, state, level, pos, (p_112202_, p_112203_) -> false);
//
//            return neighborCombineResult.apply(new PosBasedBrightnessCombiner()).get(value);
//        }
//
//        return value;
//    }
}