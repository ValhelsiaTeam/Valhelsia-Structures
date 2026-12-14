package com.stal111.valhelsia_structures.core.mixin;

import com.stal111.valhelsia_structures.common.block.SpecialBaseSpawner;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BaseSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BaseSpawner.class)
public class BaseSpawnerMixin {

    @Inject(
            method = "serverTick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;levelEvent(ILnet/minecraft/core/BlockPos;I)V"
            )
    )
    private void valhelsia_onEntitySpawned(ServerLevel level, BlockPos pos, CallbackInfo ci) {
        if ((Object) this instanceof SpecialBaseSpawner spawner) {
            spawner.onEntitySpawned();
        }
    }
}
