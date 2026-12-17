package net.mehvahdjukaar.fastpaintings.ml.platform;

import net.fabricmc.api.EnvType;
import net.fabricmc.fabric.api.client.model.loading.v1.CustomUnbakedBlockStateModel;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.loader.api.FabricLoader;
import net.mehvahdjukaar.fastpaintings.ml.PlatStuff;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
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

public class PlatStuffImpl {


    private static MinecraftServer currentServer;


    public static void init() {
        ServerLifecycleEvents.SERVER_STARTING.register(s -> currentServer = s);
        ServerLifecycleEvents.SERVER_STOPPED.register(s -> currentServer = null);
    }

    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    public static boolean isClient() {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.CLIENT;
    }

    @Nullable
    public static MinecraftServer getCurrentServer() {
        return currentServer;
    }

    //fabric registries are open during mod init so it can be done right away
    @SuppressWarnings("unchecked")
    public static <T, E extends T> Supplier<E> register(Identifier name, Supplier<E> supplier,
                                                         ResourceKey<? extends Registry<T>> regKey) {
        Registry<T> registry = (Registry<T>) BuiltInRegistries.REGISTRY.getValue(regKey.identifier());
        E value = Registry.register(registry, name, supplier.get());
        return () -> value;
    }

    public static <E extends BlockEntity> BlockEntityType<E> newBlockEntityType(
            BiFunction<BlockPos, BlockState, E> factory, Block... validBlocks) {
        return FabricBlockEntityTypeBuilder.create(factory::apply, validBlocks).build();
    }

    public static void addBlockModelRegistration(Consumer<PlatStuff.BlockModelEvent> eventListener) {
        eventListener.accept((id, codec) -> CustomUnbakedBlockStateModel.register(id, CustomUnbakedModelWrapper.wrap(codec)));
    }

    public static void collectModelParts(BlockStateModel model, @Nullable BlockAndTintGetter level,
                                         @Nullable BlockPos pos, @Nullable BlockState state,
                                         RandomSource random, List<BlockStateModelPart> parts) {
        model.collectParts(random, parts);
    }
}
