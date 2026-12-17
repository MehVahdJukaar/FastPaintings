package net.mehvahdjukaar.fastpaintings.ml.platform;

import com.mojang.serialization.MapCodec;
import net.mehvahdjukaar.fastpaintings.FastPaintings;
import net.mehvahdjukaar.fastpaintings.ml.PlatStuff;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforge.client.model.block.CustomUnbakedBlockStateModel;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class PlatStuffImpl {

    private static IEventBus modBus;
    private static final Map<ResourceKey<?>, DeferredRegister<?>> REGISTRIES = new HashMap<>();


    //has to run before anything gets registered
    public static void init(IEventBus bus) {
        modBus = bus;
    }

    public static boolean isModLoaded(String modId) {
        return ModList.get().isLoaded(modId);
    }

    public static boolean isClient() {
        return FMLLoader.getCurrent().getDist() == Dist.CLIENT;
    }

    @Nullable
    public static MinecraftServer getCurrentServer() {
        return ServerLifecycleHooks.getCurrentServer();
    }

    @SuppressWarnings("unchecked")
    public static <T, E extends T> Supplier<E> register(Identifier name, Supplier<E> supplier,
                                                         ResourceKey<? extends Registry<T>> regKey) {
        DeferredRegister<T> registry = (DeferredRegister<T>) REGISTRIES.computeIfAbsent(regKey, k -> {
            DeferredRegister<T> r = DeferredRegister.create(regKey, FastPaintings.MOD_ID);
            r.register(modBus);
            return r;
        });
        return registry.register(name.getPath(), supplier);
    }

    public static <E extends BlockEntity> BlockEntityType<E> newBlockEntityType(
            BiFunction<BlockPos, BlockState, E> factory, Block... validBlocks) {
        return new BlockEntityType<>(factory::apply, validBlocks);
    }

    public static void addBlockModelRegistration(Consumer<PlatStuff.BlockModelEvent> eventListener) {
        DeferredRegister<MapCodec<? extends CustomUnbakedBlockStateModel>> registry =
                DeferredRegister.create(NeoForgeClientRegistries.Keys.BLOCK_STATE_MODEL_TYPE, FastPaintings.MOD_ID);
        registry.register(modBus);
        eventListener.accept((id, codec) -> registry.register(id.getPath(), () -> CustomUnbakedModelWrapper.wrap(codec)));
    }

    public static void collectModelParts(BlockStateModel model, @Nullable BlockAndTintGetter level,
                                         @Nullable BlockPos pos, @Nullable BlockState state,
                                         RandomSource random, List<BlockStateModelPart> parts) {
        if (level == null || pos == null || state == null) model.collectParts(random, parts);
        else model.collectParts(level, pos, state, random, parts);
    }
}
