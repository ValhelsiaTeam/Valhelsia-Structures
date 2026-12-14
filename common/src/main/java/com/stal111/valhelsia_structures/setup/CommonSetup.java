package com.stal111.valhelsia_structures.setup;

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
