package com.stal111.valhelsia_structures.client.renderer.blockentity.state;

import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;

public class ExplorersTentRenderState extends BlockEntityRenderState {
    public Direction facing;
    public int color;
    public @Nullable MovingBlockRenderState sleepingBagFoot;
    public @Nullable MovingBlockRenderState sleepingBagHead;
}
