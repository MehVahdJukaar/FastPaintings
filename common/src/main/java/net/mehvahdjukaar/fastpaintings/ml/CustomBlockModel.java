package net.mehvahdjukaar.fastpaintings.ml;

import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;


/**
 * A block model that builds its geometry from the world or the block entity data.
 * Emit all quads at once, the render layer of each one comes from its sprite (see QuadEmitter.forceTranslucent).
 */
public interface CustomBlockModel {

    /**
     * Runs on the chunk meshing threads: don't touch the level or block entities, read data instead.
     * Level, pos and state are null when baked for an item.
     */
    void emitQuads(QuadEmitter emitter, @Nullable BlockAndTintGetter level, @Nullable BlockPos pos,
                   @Nullable BlockState state, RandomSource random, ExtraModelData data);

    TextureAtlasSprite getParticle(ExtraModelData data);

    /** Key both loaders cache the mesh by. Null disables caching. */
    @Nullable
    default Object geometryKey(BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random,
                               ExtraModelData data) {
        return null;
    }
}
