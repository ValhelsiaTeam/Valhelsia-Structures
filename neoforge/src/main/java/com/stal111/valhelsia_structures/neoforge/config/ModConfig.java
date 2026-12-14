package com.stal111.valhelsia_structures.neoforge.config;

import com.stal111.valhelsia_structures.config.ClientConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Mod Config <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.neoforge.config.ModConfig
 *
 * @author Valhelsia Team
 * @since 2021-10-01
 */
public class ModConfig {

    public static final ModConfigSpec CLIENT_SPEC;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();

        ClientConfig.FURNITURE_WARNING_ENABLED.setConfiguredValue(value -> builder
                .comment("Show a warning if Valhelsia Furniture is not installed before world creation.")
                .define("furniture_warning", value));

        CLIENT_SPEC = builder.build();
    }
}
