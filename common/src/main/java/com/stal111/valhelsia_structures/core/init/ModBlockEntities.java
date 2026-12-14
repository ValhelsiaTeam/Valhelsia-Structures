package com.stal111.valhelsia_structures.core.init;

import com.stal111.valhelsia_structures.ValhelsiaStructures;
import com.stal111.valhelsia_structures.block.entity.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.valhelsia.valhelsia_core.api.common.registry.RegistryEntry;
import net.valhelsia.valhelsia_core.api.common.registry.helper.RegistryHelper;
import net.valhelsia.valhelsia_core.api.common.registry.helper.block.BlockRegistryEntry;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Block Entities <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.core.init.ModBlockEntities
 *
 * @author Valhelsia Team
 */
public class ModBlockEntities {

    public static final RegistryHelper<BlockEntityType<?>> HELPER = ValhelsiaStructures.MOD.getRegistryManager().getHelper(Registries.BLOCK_ENTITY_TYPE);


    public static final RegistryEntry<BlockEntityType<?>, BlockEntityType<SpecialSpawnerBlockEntity>> SPECIAL_SPAWNER = HELPER.register("special_spawner", () -> new BlockEntityType<>(SpecialSpawnerBlockEntity::new, Set.of(ModBlocks.SPECIAL_SPAWNER.get())));
    public static final RegistryEntry<BlockEntityType<?>, BlockEntityType<JarBlockEntity>> JAR = HELPER.register("jar", () -> new BlockEntityType<>(JarBlockEntity::new, Stream.concat(Stream.of(ModBlocks.GLAZED_JAR.get(), ModBlocks.CRACKED_GLAZED_JAR.get()), ModBlocks.COLORED_GLAZED_JARS.values().stream().map(BlockRegistryEntry::get)).collect(Collectors.toSet())));
    public static final RegistryEntry<BlockEntityType<?>, BlockEntityType<ExplorersTentBlockEntity>> TENT = HELPER.register("explorers_tent", () -> new BlockEntityType<>(ExplorersTentBlockEntity::new,Set.of( ModBlocks.EXPLORERS_TENT.get())));
    public static final RegistryEntry<BlockEntityType<?>, BlockEntityType<GiantFernBlockEntity>> GIANT_FERN = HELPER.register("giant_fern", () -> new BlockEntityType<>(GiantFernBlockEntity::new, Set.of(ModBlocks.GIANT_FERN.get())));
    public static final RegistryEntry<BlockEntityType<?>, BlockEntityType<DungeonDoorBlockEntity>> DUNGEON_DOOR = HELPER.register("dungeon_door", () -> new BlockEntityType<>(DungeonDoorBlockEntity::new, Set.of(ModBlocks.DUNGEON_DOOR.get())));

}
