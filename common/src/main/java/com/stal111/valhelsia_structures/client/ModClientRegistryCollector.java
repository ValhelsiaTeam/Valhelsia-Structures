package com.stal111.valhelsia_structures.client;

import com.stal111.valhelsia_structures.client.init.ModBlockEntityRenderers;
import net.valhelsia.valhelsia_core.api.client.registry.ClientRegistryCollector;

public class ModClientRegistryCollector extends ClientRegistryCollector {

    public ModClientRegistryCollector(String modId) {
        super(modId);
    }

    @Override
    protected void collectHelpers() {
        this.addBlockEntityRendererHelper(ModBlockEntityRenderers.class);
    }
}
