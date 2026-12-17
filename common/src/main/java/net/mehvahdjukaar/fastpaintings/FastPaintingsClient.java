package net.mehvahdjukaar.fastpaintings;

import net.mehvahdjukaar.fastpaintings.ml.PlatStuff;
import net.minecraft.client.Minecraft;
import net.minecraft.core.RegistryAccess;
import org.jetbrains.annotations.Nullable;

public class FastPaintingsClient {

    public static void init() {
        PlatStuff.addBlockModelRegistration(FastPaintingsClient::registerBlockModels);
    }

    private static void registerBlockModels(PlatStuff.BlockModelEvent event) {
        event.register(FastPaintings.res("painting"), PaintingBlockModel.Unbaked.CODEC);
    }

    public static boolean isClientThread() {
        return Minecraft.getInstance().isSameThread();
    }

    @Nullable
    public static RegistryAccess getLocalRegistryAccess() {
        var level = Minecraft.getInstance().level;
        return level == null ? null : level.registryAccess();
    }
}
