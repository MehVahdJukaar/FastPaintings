package net.mehvahdjukaar.fastpaintings;

import net.mehvahdjukaar.fastpaintings.ml.PlatStuff;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.function.Supplier;


public class FastPaintings {
    public static final String MOD_ID = "fastpaintings";
    public static final Logger LOGGER = LogManager.getLogger("Fast Paintings");

    public static final Supplier<NBTDropMode> SPECIAL_DROP;
    //public static final ModConfigHolder CONFIG;

    public static Identifier res(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    public static final SoundType PAINTING = new SoundType(1.0F, 1.0F,
            SoundEvents.PAINTING_BREAK, SoundEvents.GRASS_STEP,
            SoundEvents.PAINTING_PLACE, SoundEvents.WOOD_HIT,
            SoundEvents.WOOD_FALL);

    public static final Supplier<PaintingBlock> PAINTING_BLOCK = PlatStuff.register(
            res("painting"),
            () -> new PaintingBlock(BlockBehaviour.Properties.of()
                    .pushReaction(PushReaction.DESTROY)
                    .mapColor(MapColor.NONE)
                    .noOcclusion()
                    .instabreak()
                    .sound(PAINTING)
                    .setId(ResourceKey.create(Registries.BLOCK, res("painting")))),
            Registries.BLOCK
    );


    public static final Supplier<BlockEntityType<PaintingBlockEntity>> PAINTING_TILE = PlatStuff.register(
            res("painting"),
            () -> PlatStuff.newBlockEntityType(PaintingBlockEntity::new, PAINTING_BLOCK.get()),
            Registries.BLOCK_ENTITY_TYPE
    );


    static {
        /*
        ConfigBuilder builder = ConfigBuilder.create(MOD_ID, ConfigType.COMMON);
        builder.push("general");
        SPECIAL_DROP = PlatHelper.isModLoaded("easel_does_it") ? () -> NBTDropMode.ALWAYS :
                builder.comment("Makes paintings always drop with their painting variant")
                        .define("nbt_drop", NBTDropMode.OFF);
        builder.pop();

        CONFIG = builder.build();
        */
        SPECIAL_DROP = PlatStuff.isModLoaded("easel_does_it") ? (() -> NBTDropMode.ALWAYS) : (() -> NBTDropMode.OFF);
    }


    public static void init() {

    }
}
