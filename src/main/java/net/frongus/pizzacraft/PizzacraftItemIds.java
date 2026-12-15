package net.frongus.pizzacraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class PizzacraftItemIds {

    public static final ResourceKey<Item> CHEESE_PIZZA = create("cheese_pizza");
    public static final ResourceKey<Item> ANCHOVY_PIZZA = create("anchovy_pizza");
    public static final ResourceKey<Item> HAWAIIAN_PIZZA = create("hawaiian_pizza");
    public static final ResourceKey<Item> PEPPERONI_PIZZA = create("pepperoni_pizza");
    public static final ResourceKey<Item> SAUSAGE_PIZZA = create("sausage_pizza");
    public static final ResourceKey<Item> VEGGIE_PIZZA = create("veggie_pizza");
    public static final ResourceKey<Item> BACON_PIZZA = create("bacon_pizza");
    public static final ResourceKey<Item> MUSHROOM_PIZZA = create("mushroom_pizza");

    public static final ResourceKey<Item> CHEESE_CURDS = create("cheese_curds");

    public static final ResourceKey<Item> MOZZ_CHEESE = create("mozz_cheese");
    public static final ResourceKey<Item> BREAD_STICK = create("bread_stick");

    public static ResourceKey<Item> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.ITEM, Pizzacraft.id(name));
    }
}