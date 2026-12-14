package com.stal111.valhelsia_structures.config;

import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Configurable Value <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.core.config.ConfigurableValue
 *
 * @author Valhelsia Team
 * @version 1.18.2 - 0.1.0
 * @since 2022-03-20
 */
public class ConfigurableValue<D> implements Supplier<D> {

    private final D defaultValue;
    @Nullable
    private Supplier<D> configuredValue;

    public ConfigurableValue(@NotNull D defaultValue) {
        this(defaultValue, null);
    }

    public ConfigurableValue(@NotNull D defaultValue, @Nullable Supplier<D> configuredValue) {
        this.defaultValue = defaultValue;
        this.configuredValue = configuredValue;
    }

    public static <D> ConfigurableValue<D> of(D defaultValue) {
        return new ConfigurableValue<>(defaultValue);
    }

    public D getDefaultValue() {
        return this.defaultValue;
    }

    @Nullable
    public Supplier<D> getConfiguredValue() {
        return this.configuredValue;
    }

    public void setConfiguredValue(Supplier<D> configuredValue) {
        this.setConfiguredValue(d -> configuredValue);
    }

    public void setConfiguredValue(Function<D, Supplier<D>> configValueFunction) {
        this.configuredValue = configValueFunction.apply(this.getDefaultValue());
    }

    @Override
    public D get() {
        if (this.getConfiguredValue() != null) {
            return this.getConfiguredValue().get();
        }

        return this.getDefaultValue();
    }
}
