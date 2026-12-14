package com.stal111.valhelsia_structures.neoforge;

import com.stal111.valhelsia_structures.ValhelsiaStructures;
import com.stal111.valhelsia_structures.neoforge.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

/**
 * @author Valhelsia Team
 */

@Mod(ValhelsiaStructures.MOD_ID)
public class ValhelsiaStructuresNeoForge extends ValhelsiaStructures {

    public ValhelsiaStructuresNeoForge(ModContainer modContainer) {

        // Config
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.CLIENT, ModConfig.CLIENT_SPEC);
    }
}
