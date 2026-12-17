package net.mehvahdjukaar.fastpaintings.platform;

import net.mehvahdjukaar.fastpaintings.FastPaintings;
import net.mehvahdjukaar.fastpaintings.FastPaintingsClient;
import net.mehvahdjukaar.fastpaintings.ml.PlatStuff;
import net.mehvahdjukaar.fastpaintings.ml.platform.PlatStuffImpl;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

import static net.mehvahdjukaar.fastpaintings.FastPaintings.MOD_ID;

/**
 * Author: MehVahdJukaar
 */
@Mod(MOD_ID)
public class FastPaintingsForge {


    public FastPaintingsForge(IEventBus busEvent) {
        PlatStuffImpl.init(busEvent);
        FastPaintings.init();
        if (PlatStuff.isClient()) {
            FastPaintingsClient.init();
        }
    }

}
