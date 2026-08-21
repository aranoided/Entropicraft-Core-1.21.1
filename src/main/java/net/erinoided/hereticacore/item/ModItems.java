package net.erinoided.hereticacore.item;

import net.erinoided.hereticacore.HereticaCore;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.minecraft.world.item.Items.BOWL;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(HereticaCore.MODID);

    //FOODS
    public static final DeferredItem<Item> BOWL_OF_GRUEL = ITEMS.registerSimpleItem
            ("bowl_of_gruel",
                    new Item.Properties().food(new FoodProperties.Builder()
                            .alwaysEdible()
                            .nutrition(1)
                            .saturationModifier(1f)
                            .usingConvertsTo(BOWL)
                            .build()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
