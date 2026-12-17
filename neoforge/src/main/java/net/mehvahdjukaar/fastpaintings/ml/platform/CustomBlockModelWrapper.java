package net.mehvahdjukaar.fastpaintings.ml.platform;

import net.mehvahdjukaar.fastpaintings.ml.CollectedModelPart;
import net.mehvahdjukaar.fastpaintings.ml.CustomBlockModel;
import net.mehvahdjukaar.fastpaintings.ml.ExtraModelData;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public record CustomBlockModelWrapper(CustomBlockModel inner) implements BlockStateModel {

    @Override
    public void collectParts(BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random,
                             List<BlockStateModelPart> parts) {
        //breaking overlay asks us to render air for some reason
        if (state.isAir()) {
            this.collectParts(random, parts);
            return;
        }
        parts.add(this.buildPart(level, pos, state, random, dataAt(level, pos)));
    }

    @Override
    public void collectParts(RandomSource random, List<BlockStateModelPart> parts) {
        parts.add(this.buildPart(null, null, null, random, ExtraModelData.EMPTY));
    }

    @Override
    public @Nullable Object createGeometryKey(BlockAndTintGetter level, BlockPos pos, BlockState state,
                                              RandomSource random) {
        return this.inner.geometryKey(level, pos, state, random, dataAt(level, pos));
    }

    @Override
    public Material.Baked particleMaterial(BlockAndTintGetter level, BlockPos pos, BlockState state) {
        return particle(this.inner, dataAt(level, pos));
    }

    @Override
    public Material.Baked particleMaterial() {
        return particle(this.inner, ExtraModelData.EMPTY);
    }

    @Override
    public int materialFlags() {
        return 0;
    }

    private CollectedModelPart buildPart(@Nullable BlockAndTintGetter level, @Nullable BlockPos pos,
                                         @Nullable BlockState state, RandomSource random, ExtraModelData data) {
        CollectedModelPart part = new CollectedModelPart(particle(this.inner, data));
        this.inner.emitQuads(new QuadEmitterImpl(part::bucket), level, pos, state, random, data);
        part.computeFlags();
        return part;
    }

    private static ExtraModelData dataAt(BlockAndTintGetter level, BlockPos pos) {
        return ExtraModelDataImpl.of(level.getModelData(pos));
    }

    private static Material.Baked particle(CustomBlockModel model, ExtraModelData data) {
        return new Material.Baked(model.getParticle(data), false);
    }
}
