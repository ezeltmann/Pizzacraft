package net.frongus.pizzacraft;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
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

    }
}

//public static final ResourceKey<Item> CHEESE_PIZZA = create("cheese_pizza");

