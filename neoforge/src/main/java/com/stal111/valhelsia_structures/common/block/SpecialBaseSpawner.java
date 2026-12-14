package com.stal111.valhelsia_structures.common.block;

import com.stal111.valhelsia_structures.core.mixin.BaseSpawnerAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.InclusiveRange;
import net.minecraft.world.level.BaseSpawner;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/**
 * @author Valhelsia Team
 */
public abstract class SpecialBaseSpawner extends BaseSpawner {

    private static final int DEFAULT_MIN_SPAWN_DELAY = 80;
    private static final int DEFAULT_MAX_SPAWN_DELAY = 100;
    private static final int DEFAULT_SPAWN_COUNT = 5;
    private static final int DEFAULT_MAX_NEARBY_ENTITIES = 7;
    private static final int DEFAULT_REQUIRED_PLAYER_RANGE = 8;

    private static final SpawnData.CustomSpawnRules IGNORE_LIGHT_RULES = new SpawnData.CustomSpawnRules(
            new InclusiveRange<>(0, 15),
            new InclusiveRange<>(0, 15)
    );

    private int waveCount = 0;
    private boolean spawnedThisTick = false;

    protected SpecialBaseSpawner() {
        BaseSpawnerAccessor accessor = (BaseSpawnerAccessor) this;
        accessor.valhelsia_setMinSpawnDelay(DEFAULT_MIN_SPAWN_DELAY);
        accessor.valhelsia_setMaxSpawnDelay(DEFAULT_MAX_SPAWN_DELAY);
        accessor.valhelsia_setSpawnCount(DEFAULT_SPAWN_COUNT);
        accessor.valhelsia_setMaxNearbyEntities(DEFAULT_MAX_NEARBY_ENTITIES);
        accessor.valhelsia_setRequiredPlayerRange(DEFAULT_REQUIRED_PLAYER_RANGE);
    }

    public void onEntitySpawned() {
        this.spawnedThisTick = true;
    }

    @Override
    protected void setNextSpawnData(@Nullable Level level, BlockPos pos, SpawnData nextSpawnData) {
        if (nextSpawnData.getCustomSpawnRules().isEmpty()) {
            nextSpawnData = new SpawnData(nextSpawnData.entityToSpawn(), Optional.of(IGNORE_LIGHT_RULES), nextSpawnData.equipment());
        }
        super.setNextSpawnData(level, pos, nextSpawnData);
    }

    @Override
    public void serverTick(ServerLevel serverLevel, BlockPos pos) {
        this.spawnedThisTick = false;
        super.serverTick(serverLevel, pos);

        if (this.spawnedThisTick) {
            if ((serverLevel.getRandom().nextDouble() <= 0.1D * (this.waveCount + 1) && this.waveCount >= 1) || this.waveCount >= 3) {
                serverLevel.destroyBlock(pos, true);
            }
            this.waveCount++;
        }
    }

    @Override
    public void load(@Nullable Level level, BlockPos pos, ValueInput input) {
        super.load(level, pos, input);

        BaseSpawnerAccessor accessor = (BaseSpawnerAccessor) this;
        if (input.getInt("MinSpawnDelay").isEmpty()) {
            accessor.valhelsia_setMinSpawnDelay(DEFAULT_MIN_SPAWN_DELAY);
        }
        if (input.getInt("MaxSpawnDelay").isEmpty()) {
            accessor.valhelsia_setMaxSpawnDelay(DEFAULT_MAX_SPAWN_DELAY);
        }
        if (input.getInt("SpawnCount").isEmpty()) {
            accessor.valhelsia_setSpawnCount(DEFAULT_SPAWN_COUNT);
        }
        if (input.getInt("MaxNearbyEntities").isEmpty()) {
            accessor.valhelsia_setMaxNearbyEntities(DEFAULT_MAX_NEARBY_ENTITIES);
        }
        if (input.getInt("RequiredPlayerRange").isEmpty()) {
            accessor.valhelsia_setRequiredPlayerRange(DEFAULT_REQUIRED_PLAYER_RANGE);
        }

        this.waveCount = input.getIntOr("WaveCount", 0);
    }

    @Override
    public void save(ValueOutput output) {
        super.save(output);
        output.putInt("WaveCount", this.waveCount);
    }
}
