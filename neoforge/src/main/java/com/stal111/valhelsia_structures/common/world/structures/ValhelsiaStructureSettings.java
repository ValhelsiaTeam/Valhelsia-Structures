package com.stal111.valhelsia_structures.common.world.structures;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.codec.RegistryCodecs;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;

import java.util.Optional;

/**
 * @author Valhelsia Team
 * @since 2022-12-22
 */
public record ValhelsiaStructureSettings(
        Optional<Integer> customMargin,
        boolean individualTerrainAdjustment,
        LiquidSettings liquidSettings,
        Optional<Integer> flatnessDelta,
        boolean canGenerateOnWater,
        Optional<HolderSet<Biome>> biomeCondition
) {

    public static final MapCodec<ValhelsiaStructureSettings> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ExtraCodecs.NON_NEGATIVE_INT.optionalFieldOf("custom_margin").forGetter(ValhelsiaStructureSettings::customMargin),
            Codec.BOOL.optionalFieldOf("individual_terrain_adjustment", false).forGetter(ValhelsiaStructureSettings::individualTerrainAdjustment),
            LiquidSettings.CODEC.optionalFieldOf("liquid_settings", LiquidSettings.APPLY_WATERLOGGING).forGetter(ValhelsiaStructureSettings::liquidSettings),
            ExtraCodecs.intRange(0, 64).optionalFieldOf("flatness_delta").forGetter(ValhelsiaStructureSettings::flatnessDelta),
            Codec.BOOL.optionalFieldOf("can_generate_on_water", false).forGetter(ValhelsiaStructureSettings::canGenerateOnWater),
            RegistryCodecs.holderSet(Registries.BIOME).optionalFieldOf("biome_condition").forGetter(ValhelsiaStructureSettings::biomeCondition)
    ).apply(instance, ValhelsiaStructureSettings::new));
}
