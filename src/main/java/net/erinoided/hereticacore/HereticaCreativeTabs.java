package net.erinoided.hereticacore;

import net.erinoided.hereticacore.block.ModBlocks;
import net.erinoided.hereticacore.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class HereticaCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HereticaCore.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HERETICA_CORE_TAB =
            CREATIVE_MODE_TABS.register("heretica_core_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("creativetab.hereticacore.heretica_core"))
                    .icon(() -> new ItemStack(ModBlocks.BLESSED_STONE.get()))
                    .displayItems((parameters, output) -> {
                        // ITEMS
                        output.accept(ModItems.BOWL_OF_GRUEL.get());
                        // BLOCKS
                        output.accept(ModBlocks.BACKROOMS_FLOOR.get());
                        output.accept(ModBlocks.BACKROOMS_CEILING.get());
                        output.accept(ModBlocks.BACKROOMS_LIGHT.get());
                        output.accept(ModBlocks.BACKROOMS_WALLPAPER.get());
                        output.accept(ModBlocks.BALAST.get());
                        output.accept(ModBlocks.BLESSED_STONE.get());
                        output.accept(ModBlocks.BLESSED_STONE_BRICK.get());
                        output.accept(ModBlocks.BLESSED_STONE_PILLAR.get());
                        output.accept(ModBlocks.POLISHED_BLESSED_STONE.get());
                        output.accept(ModBlocks.BLESSED_STONE_BRICK_PILLAR.get());
                        output.accept(ModBlocks.BLESSED_STONE_BRICK_SLAB.get());
                        output.accept(ModBlocks.PRIMORDIAL_DEBRIS.get());
                        output.accept(ModBlocks.PRIMORDIAL_OOZE.get());
                        output.accept(ModBlocks.UNDYING_CRYSTAL.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}