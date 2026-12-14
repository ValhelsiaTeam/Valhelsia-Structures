package com.stal111.valhelsia_structures.common.block.entity;

import com.mojang.datafixers.util.Either;
import com.stal111.valhelsia_structures.common.block.SpecialBaseSpawner;
import com.stal111.valhelsia_structures.core.init.ModBlockEntities;
import com.stal111.valhelsia_structures.core.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.component.TypedEntityData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.Spawner;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/**
 * Special Spawner Block Entity <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.common.block.entity.SpecialSpawnerBlockEntity
 *
 * @author Valhelsia Team
 * @version 1.17.1-0.1.0
 * @since 2021-10-01
 */
public class SpecialSpawnerBlockEntity extends BlockEntity implements Spawner {

    private final SpecialBaseSpawner spawner = new SpecialBaseSpawner() {
        @Override
        public void broadcastEvent(Level level, @Nonnull BlockPos pos, int i) {
            level.blockEvent(pos, ModBlocks.SPECIAL_SPAWNER.get(), i, 0);
        }

        @Override
        public void setNextSpawnData(@Nullable Level level, @Nonnull BlockPos pos, @Nonnull SpawnData spawnData) {
            super.setNextSpawnData(level, pos, spawnData);
            if (level != null) {
                BlockState state = level.getBlockState(pos);
                level.sendBlockUpdated(pos, state, state, Block.UPDATE_NONE);
            }
        }

        @Override
        public Either<BlockEntity, Entity> getOwner() {
            return Either.left(SpecialSpawnerBlockEntity.this);
        }
    };

    public SpecialSpawnerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SPECIAL_SPAWNER.get(), pos, state);
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, SpecialSpawnerBlockEntity blockEntity) {
        blockEntity.spawner.clientTick(level, pos);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, SpecialSpawnerBlockEntity blockEntity) {
        blockEntity.spawner.serverTick((ServerLevel) level, pos);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.spawner.load(this.level, this.worldPosition, input);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        this.spawner.save(output);
    }

    @Nullable
    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Nonnull
    @Override
    public @NotNull CompoundTag getUpdateTag(HolderGetter.Provider lookupProvider) {
        CompoundTag tag = this.saveCustomOnly(lookupProvider);
        tag.remove("SpawnPotentials");
        return tag;
    }

    @Override
    public boolean triggerEvent(int id, int type) {
        return this.spawner.onEventTriggered(this.level, id) || super.triggerEvent(id, type);
    }

    public SpecialBaseSpawner getSpawner() {
        return this.spawner;
    }

    @Override
    public void setEntityId(@NotNull EntityType<?> entityType, @NotNull RandomSource random) {
        this.spawner.setEntityId(entityType, this.level, random, this.worldPosition);
        this.setChanged();
    }

    @Override
    public void setEntityData(TypedEntityData<EntityType<?>> data, RandomSource random) {
        this.spawner.setEntityData(data, this.level, random, this.worldPosition);
        this.setChanged();
    }
}
