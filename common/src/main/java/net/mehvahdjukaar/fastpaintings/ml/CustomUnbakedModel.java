package net.mehvahdjukaar.fastpaintings.ml;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ResolvableModel;

import java.util.function.Supplier;

public interface CustomUnbakedModel extends ResolvableModel {

    CustomBlockModel bake(ModelBaker baker);

    MapCodec<? extends CustomUnbakedModel> codec();

    static MapCodec<? extends CustomUnbakedModel> constant(Supplier<CustomBlockModel> factory) {
        MapCodec<CustomUnbakedModel>[] self = new MapCodec[1];
        self[0] = MapCodec.unit(() -> new CustomUnbakedModel() {
            @Override
            public CustomBlockModel bake(ModelBaker baker) {
                return factory.get();
            }

            @Override
            public MapCodec<? extends CustomUnbakedModel> codec() {
                return self[0];
            }

            @Override
            public void resolveDependencies(Resolver resolver) {
            }
        });
        return self[0];
    }
}
