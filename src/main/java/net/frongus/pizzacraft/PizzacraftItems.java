package net.frongus.pizzacraft;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;



public class PizzacraftItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item CHEESE_PIZZA = register(
            PizzacraftItemIds.CHEESE_PIZZA,
            Item::new,
            new Item.Properties()
            //.food(new FoodProperties.Builder().build())
    );

    public static void initialize(){
        // Get the event for modifying entries in the ingredients group.
        // And register an event handler that adds our cheese_pizza item to the ingredients group.
        // This is a test to see if we can do it and to follow the tutorial, needs to be removed later.
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.CHEESE_PIZZA));
    }
}

//public static final ResourceKey<Item> CHEESE_PIZZA = create("cheese_pizza");

