package com.stal111.valhelsia_structures.fabric;

import com.stal111.valhelsia_structures.ValhelsiaStructures;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.data.worldgen.placement.CavePlacements;
import net.minecraft.world.level.levelgen.GenerationStep;

public class ValhelsiaStructuresFabric extends ValhelsiaStructures implements ModInitializer {

    @Override
    public void onInitialize() {
        BiomeModifications.create(ValhelsiaStructures.identifier("remove_monster_room"))
                .add(ModificationPhase.REMOVALS, BiomeSelectors.foundInOverworld(), context -> {
                    context.getGenerationSettings().removeFeature(GenerationStep.Decoration.UNDERGROUND_STRUCTURES, CavePlacements.MONSTER_ROOM);
                    context.getGenerationSettings().removeFeature(GenerationStep.Decoration.UNDERGROUND_STRUCTURES, CavePlacements.MONSTER_ROOM_DEEP);
                });
    }
}
