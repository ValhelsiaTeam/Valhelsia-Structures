package com.stal111.valhelsia_structures.common;

import com.stal111.valhelsia_structures.core.init.other.FireExtinguishRegistry;
import com.stal111.valhelsia_structures.core.init.other.FlammableRegistry;
import com.stal111.valhelsia_structures.core.init.other.FlintAndSteelRegistry;
import com.stal111.valhelsia_structures.core.init.other.ModBlockTransformers;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * Common Setup <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.common.CommonSetup
 *
 * @author Valhelsia Team
 * @since 2021-02-14
 */
public class CommonSetup {

    public static void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(FlammableRegistry::register);

        ModBlockTransformers.register();

        FlintAndSteelRegistry.register();
        FireExtinguishRegistry.register();
    }
}
