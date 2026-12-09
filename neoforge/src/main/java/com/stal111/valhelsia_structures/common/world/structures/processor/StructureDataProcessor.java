package com.stal111.valhelsia_structures.common.world.structures.processor;

import com.mojang.serialization.MapCodec;
import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import com.stal111.valhelsia_structures.core.init.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.SpawnData;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class StructureDataProcessor implements StructureProcessor {

    public static final StructureDataProcessor INSTANCE = new StructureDataProcessor();

    public static final MapCodec<StructureDataProcessor> CODEC = MapCodec.unit(() -> StructureDataProcessor.INSTANCE);

    private static final String SPAWNER_PREFIX = "spawner:";
    private static final String SPECIAL_SPAWNER_PREFIX = "special_spawner:";

    private static final List<EntityType<?>> SPAWNER_ENTITIES = List.of(EntityTypes.ZOMBIE, EntityTypes.SKELETON, EntityTypes.SPIDER);

    private StructureDataProcessor() {
    }

    @Override
    public StructureTemplate.StructureBlockInfo processBlock(LevelReader level, BlockPos targetPosition, BlockPos referencePos, BlockPos templateRelativePos, StructureTemplate.StructureBlockInfo processedBlockInfo, StructurePlaceSettings settings) {
        Optional<String> metadata = ProcessorUtils.getDataMetadata(processedBlockInfo);
        if (metadata.isEmpty()) {
            return processedBlockInfo;
        }

        String data = metadata.get();
        BlockPos pos = processedBlockInfo.pos();
        RandomSource random = settings.getRandom(pos);

        if (data.startsWith(SPAWNER_PREFIX)) {
            return this.createSpawner(pos, Blocks.SPAWNER.defaultBlockState(), data.substring(SPAWNER_PREFIX.length()), random, processedBlockInfo);
        } else if (data.startsWith(SPECIAL_SPAWNER_PREFIX)) {
            return this.createSpawner(pos, ModBlocks.SPECIAL_SPAWNER.get().defaultBlockState(), data.substring(SPECIAL_SPAWNER_PREFIX.length()), random, processedBlockInfo);
        } else if (data.equals("sculk_sensor")) {
            return new StructureTemplate.StructureBlockInfo(pos, Blocks.SCULK_SENSOR.defaultBlockState(), null);
        } else if (data.equals("sculk_shrieker")) {
            return new StructureTemplate.StructureBlockInfo(pos, Blocks.SCULK_SHRIEKER.defaultBlockState().setValue(BlockStateProperties.CAN_SUMMON, true), null);
        }

        return processedBlockInfo;
    }

    private StructureTemplate.StructureBlockInfo createSpawner(BlockPos pos, BlockState spawnerState, String entityKey, RandomSource random, StructureTemplate.StructureBlockInfo fallback) {
        EntityType<?> entityType = resolveSpawnerEntity(entityKey, random);
        if (entityType == null) {
            ValhelsiaStructures.LOGGER.warn("Unknown spawner entity key '{}' at {}", entityKey, pos);
            return fallback;
        }

        CompoundTag entityTag = new CompoundTag();
        entityTag.putString("id", BuiltInRegistries.ENTITY_TYPE.getKey(entityType).toString());

        CompoundTag spawnerTag = new CompoundTag();
        spawnerTag.store("SpawnPotentials", SpawnData.LIST_CODEC, WeightedList.of(new SpawnData(entityTag, Optional.empty(), Optional.empty())));

        return new StructureTemplate.StructureBlockInfo(pos, spawnerState, spawnerTag);
    }

    @Nullable
    private static EntityType<?> resolveSpawnerEntity(String entityKey, RandomSource random) {
        return switch (entityKey) {
            case "zombie_or_skeleton_or_spider" -> SPAWNER_ENTITIES.get(random.nextInt(SPAWNER_ENTITIES.size()));
            case "drowned" -> EntityTypes.DROWNED;
            case "zombie" -> EntityTypes.ZOMBIE;
            case "skeleton" -> EntityTypes.SKELETON;
            case "spider" -> EntityTypes.SPIDER;
            default -> null;
        };
    }

    @Override
    public MapCodec<? extends StructureProcessor> codec() {
        return CODEC;
    }
}
