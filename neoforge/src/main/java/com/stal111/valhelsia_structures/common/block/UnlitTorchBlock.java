package com.stal111.valhelsia_structures.common.block;

import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.state.BlockState;

public class UnlitTorchBlock extends BaseTorchBlock {

    private final BlockState litState;

    public UnlitTorchBlock(BlockState litState, Properties properties) {
        super(properties);
        this.litState = litState;
    }

    public BlockState getLitState() {
        return this.litState;
    }
}
