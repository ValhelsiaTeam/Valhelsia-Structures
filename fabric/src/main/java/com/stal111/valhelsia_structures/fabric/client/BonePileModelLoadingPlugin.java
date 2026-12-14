package com.stal111.valhelsia_structures.fabric.client;

import com.mojang.math.Transformation;
import com.stal111.valhelsia_structures.ValhelsiaStructures;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.wrapper.WrapperUnbakedModel;
import net.minecraft.client.renderer.block.dispatch.ModelState;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.cuboid.ItemModelGenerator;
import net.minecraft.client.resources.model.geometry.UnbakedGeometry;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.resources.model.sprite.TextureSlots;
import net.minecraft.resources.Identifier;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.HashMap;
import java.util.Map;

public class BonePileModelLoadingPlugin implements ModelLoadingPlugin {

    private static final int LAYER_COUNT = 5;
    private static final Material BONE_PILE_MATERIAL = new Material(ValhelsiaStructures.identifier("block/bone_pile"));
    private static final ItemModelGenerator ITEM_MODEL_GENERATOR = new ItemModelGenerator();
    private static final Map<Identifier, Transformation> LAYER_TRANSFORMS = createLayerTransforms();

    private static Map<Identifier, Transformation> createLayerTransforms() {
        Map<Identifier, Transformation> transforms = new HashMap<>(LAYER_COUNT);
        Quaternionf layFlatRotation = new Quaternionf().rotationX((float) (Math.PI / 2));

        for (int layer = 1; layer <= LAYER_COUNT; layer++) {
            Identifier modelId = ValhelsiaStructures.identifier("block/bone_pile_layer_" + layer);

            float yOffset = (layer - 8.5F) / 16.0F;
            transforms.put(modelId, new Transformation(new Vector3f(0.0F, yOffset, 0.0F), layFlatRotation, null, null));
        }

        return Map.copyOf(transforms);
    }

    @Override
    public void initialize(Context pluginContext) {
        pluginContext.modifyModelOnLoad().register((model, context) -> {
            Transformation layerTransform = LAYER_TRANSFORMS.get(context.id());

            if (layerTransform != null && model.geometry() == null) {
                return new BonePileLayerModel(model, layerTransform);
            }
            return model;
        });
    }

    private static final class BonePileLayerModel extends WrapperUnbakedModel {

        private final Transformation layerTransform;

        private BonePileLayerModel(UnbakedModel wrapped, Transformation layerTransform) {
            super(wrapped);
            this.layerTransform = layerTransform;
        }

        @Override
        public UnbakedGeometry geometry() {
            return (textureSlots, modelBaker, modelState, name) -> {
                Material material = textureSlots.getMaterial("layer0");

                if (material == null) {
                    material = textureSlots.getMaterial(UnbakedModel.PARTICLE_TEXTURE_REFERENCE);
                }
                if (material == null) {
                    material = BONE_PILE_MATERIAL;
                }

                TextureSlots layerSlots = new TextureSlots.Resolver()
                        .addLast(new TextureSlots.Data.Builder().addTexture("layer0", material).build())
                        .resolve(name);
                ModelState composedState = new ComposedModelState(modelState.transformation().compose(this.layerTransform));

                return ITEM_MODEL_GENERATOR.geometry().bake(layerSlots, modelBaker, composedState, name);
            };
        }
    }

    private record ComposedModelState(Transformation transformation) implements ModelState {
    }
}
