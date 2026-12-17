package net.mehvahdjukaar.fastpaintings.ml;

import com.mojang.serialization.MapCodec;
import net.mehvahdjukaar.candlelight.api.PlatformImpl;
import net.mehvahdjukaar.fastpaintings.FastPaintingsClient;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class PlatStuff {

    @PlatformImpl
    public static boolean isModLoaded(String modId) {
        throw new AssertionError();
    }

    @PlatformImpl
    public static boolean isClient() {
        throw new AssertionError();
    }

    @Nullable
    @PlatformImpl
    public static MinecraftServer getCurrentServer() {
        throw new AssertionError();
    }

    //server first when we are on its thread else client level
    public static RegistryAccess getRegistryAccess() {
        MinecraftServer server = getCurrentServer();
        if (isClient()) {
            if (server != null && (server.isSameThread() || !FastPaintingsClient.isClientThread())) {
                return server.registryAccess();
            }
            RegistryAccess local = FastPaintingsClient.getLocalRegistryAccess();
            if (local != null) return local;
            throw new UnsupportedOperationException("Failed to get registry access: level was null");
        }
        return server.registryAccess();
    }

    @PlatformImpl
    public static <T, E extends T> Supplier<E> register(Identifier name, Supplier<E> supplier,
                                                         ResourceKey<? extends Registry<T>> regKey) {
        throw new AssertionError();
    }

    @PlatformImpl
    public static <E extends BlockEntity> BlockEntityType<E> newBlockEntityType(
            BiFunction<BlockPos, BlockState, E> factory, Block... validBlocks) {
        throw new AssertionError();
    }

    @FunctionalInterface
    public interface BlockModelEvent {
        void register(Identifier id, MapCodec<? extends CustomUnbakedModel> codec);
    }

    @PlatformImpl
    public static void addBlockModelRegistration(Consumer<BlockModelEvent> eventListener) {
        throw new AssertionError();
    }

    //like BlockStateModel.collectParts but passes the level along when the loader has that
    @PlatformImpl
    public static void collectModelParts(BlockStateModel model, @Nullable BlockAndTintGetter level,
                                         @Nullable BlockPos pos, @Nullable BlockState state,
                                         RandomSource random, List<BlockStateModelPart> parts) {
        throw new AssertionError();
    }
}
