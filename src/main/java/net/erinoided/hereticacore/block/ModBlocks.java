package net.erinoided.hereticacore.block;

import net.erinoided.hereticacore.HereticaCore;
import net.erinoided.hereticacore.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(HereticaCore.MODID);





    // BACKROOMS BLOCKS
    public static final DeferredBlock<Block> BACKROOMS_FLOOR = registerBlock("backrooms_floor",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.WOOL)));
    public static final DeferredBlock<Block> BACKROOMS_CEILING = registerBlock("backrooms_ceiling",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.FROGLIGHT)));
    public static final DeferredBlock<Block> BACKROOMS_LIGHT = registerBlock("backrooms_light",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .lightLevel((state-> 15))
                    .sound(SoundType.GLASS)));
    public static final DeferredBlock<Block> BACKROOMS_WALLPAPER = registerBlock("backrooms_wallpaper",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(-1.0f, 3600000.0f)
                    .sound(SoundType.SPONGE)));

    // BLESSED STONE
    public static final DeferredBlock<Block> BALAST = registerBlock("balast",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BLESSED_STONE = registerBlock("blessed_stone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BLESSED_STONE_BRICK = registerBlock("blessed_stone_brick",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BLESSED_STONE_PILLAR = registerBlock("blessed_stone_pillar",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> POLISHED_BLESSED_STONE = registerBlock("polished_blessed_stone",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BLESSED_STONE_BRICK_PILLAR = registerBlock("blessed_stone_brick_pillar",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));
    public static final DeferredBlock<Block> BLESSED_STONE_BRICK_SLAB = registerBlock("blessed_stone_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.of()
                    .strength(4f).requiresCorrectToolForDrops().sound(SoundType.STONE)));


    // PRIMORDIAL BLOCKS
    public static final DeferredBlock<Block> PRIMORDIAL_DEBRIS = registerBlock("primordial_debris",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(6f).requiresCorrectToolForDrops().sound(SoundType.ANCIENT_DEBRIS)));
    public static final DeferredBlock<Block> PRIMORDIAL_OOZE = registerBlock("primordial_ooze",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1f).sound(SoundType.SLIME_BLOCK)));



    // CRYSTAL BLOCKS
    public static final DeferredBlock<Block> UNDYING_CRYSTAL = registerBlock("undying_crystal",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(3f).requiresCorrectToolForDrops().sound(SoundType.AMETHYST)));






    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    public static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),new Item.Properties()));
    }


    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
