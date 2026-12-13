package com.stal111.valhelsia_structures.common;

import com.stal111.valhelsia_structures.core.init.other.FireExtinguishRegistry;
import com.stal111.valhelsia_structures.core.init.other.FlammableRegistry;
import com.stal111.valhelsia_structures.core.init.other.FlintAndSteelRegistry;
import com.stal111.valhelsia_structures.core.init.other.ModBlockTransformers;

/**
 * @author Valhelsia Team
 */
public class CommonSetup {

    public CommonSetup() {
        FlammableRegistry.register();

        ModBlockTransformers.register();

        FlintAndSteelRegistry.register();
        FireExtinguishRegistry.register();
    }
}
