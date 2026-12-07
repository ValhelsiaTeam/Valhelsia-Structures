package com.stal111.valhelsia_structures.utils;

import com.stal111.valhelsia_structures.common.builtin.ResourceKeyHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;

import java.util.function.BiConsumer;

/**
 * @author Valhelsia Team
 * @since 2023-03-12
 */
public sealed interface StartPoolKeySet permits StartPoolKeySet.Simple, StartPoolKeySet.WithFurnished {

    String FURNISHED_PREFIX = "furnished";

    static Simple simple(ResourceKeyHelper<StructureTemplatePool> helper, String key) {
        return new Simple(helper.createKey(key));
    }

    static WithFurnished withFurnishedVariant(ResourceKeyHelper<StructureTemplatePool> helper, String key) {
        return new WithFurnished(helper.createKey(key), helper.createKey(FURNISHED_PREFIX + "/" + key));
    }

    void forEachKey(BiConsumer<ResourceKey<StructureTemplatePool>, Boolean> consumer);

    record Simple(ResourceKey<StructureTemplatePool> key) implements StartPoolKeySet {
        @Override
        public void forEachKey(BiConsumer<ResourceKey<StructureTemplatePool>, Boolean> consumer) {
            consumer.accept(this.key(), false);
        }
    }

    record WithFurnished(ResourceKey<StructureTemplatePool> defaultKey, ResourceKey<StructureTemplatePool> furnishedKey) implements StartPoolKeySet {

        @Override
        public void forEachKey(BiConsumer<ResourceKey<StructureTemplatePool>, Boolean> consumer) {
            consumer.accept(this.defaultKey(), false);
            consumer.accept(this.furnishedKey(), true);
        }
    }
}
