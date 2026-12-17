package net.mehvahdjukaar.fastpaintings.platform;

import net.fabricmc.api.ModInitializer;
import net.mehvahdjukaar.fastpaintings.FastPaintings;
import net.mehvahdjukaar.fastpaintings.FastPaintingsClient;
import net.mehvahdjukaar.fastpaintings.ml.PlatStuff;
import net.mehvahdjukaar.fastpaintings.ml.platform.PlatStuffImpl;

public class FastPaintingsFabric implements ModInitializer {

    public void onInitialize() {
        PlatStuffImpl.init() ;
        FastPaintings.init();
        if (PlatStuff.isClient()) {
            FastPaintingsClient.init();
        }
    }

}
