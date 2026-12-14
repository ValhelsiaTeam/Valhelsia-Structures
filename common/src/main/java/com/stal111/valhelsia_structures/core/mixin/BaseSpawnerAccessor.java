package com.stal111.valhelsia_structures.core.mixin;

import net.minecraft.world.level.BaseSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BaseSpawner.class)
public interface BaseSpawnerAccessor {

    @Accessor("minSpawnDelay")
    void valhelsia_setMinSpawnDelay(int minSpawnDelay);

    @Accessor("maxSpawnDelay")
    void valhelsia_setMaxSpawnDelay(int maxSpawnDelay);

    @Accessor("spawnCount")
    void valhelsia_setSpawnCount(int spawnCount);

    @Accessor("maxNearbyEntities")
    void valhelsia_setMaxNearbyEntities(int maxNearbyEntities);

    @Accessor("requiredPlayerRange")
    void valhelsia_setRequiredPlayerRange(int requiredPlayerRange);
}
