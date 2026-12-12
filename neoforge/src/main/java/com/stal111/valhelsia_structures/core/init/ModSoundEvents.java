package com.stal111.valhelsia_structures.core.init;

import com.stal111.valhelsia_structures.core.ValhelsiaStructures;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.valhelsia.valhelsia_core.api.common.registry.RegistryEntry;
import net.valhelsia.valhelsia_core.api.common.registry.helper.RegistryHelper;

/**
 * @author Valhelsia Team - stal111
 * @since 2023-08-13
 */
public class ModSoundEvents {

    public static final RegistryHelper<SoundEvent> HELPER = ValhelsiaStructures.MOD.getRegistryManager().getHelper(Registries.SOUND_EVENT);

    public static final RegistryEntry<SoundEvent, SoundEvent> DUNGEON_DOOR_OPEN = HELPER.register("block.dungeon_door.open", () -> SoundEvent.createVariableRangeEvent(ValhelsiaStructures.identifier("block.dungeon_door.open")));
    public static final RegistryEntry<SoundEvent, SoundEvent> DUNGEON_DOOR_CLOSE = HELPER.register("block.dungeon_door.close", () -> SoundEvent.createVariableRangeEvent(ValhelsiaStructures.identifier("block.dungeon_door.close")));

}
