package net.frongus.pizzacraft;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

import java.util.function.Function;



public class PizzacraftItems {
    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Consumable WATER_BREATHING_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                       new MobEffectInstance(MobEffects.WATER_BREATHING, 20 * 20, 1), 1.0f))
            .build();

    public static final Consumable LUCKY_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(MobEffects.LUCK, 20 * 20, 1), 1.0f))
            .build();
    public static final Consumable FIRE_RESISTANCE_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 20, 1), 1.0f))
            .build();

    public static final Consumable STRENGTH_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(MobEffects.STRENGTH, 20 * 20, 1), 1.0f))
            .build();
    public static final Consumable ABSORPTION_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(MobEffects.ABSORPTION, 20 * 20, 1), 1.0f))
            .build();
    public static final Consumable HASTE_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(MobEffects.HASTE, 20 * 20, 1), 1.0f))
            .build();
    public static final Consumable JUMP_BOOST_COMPONENT = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(
                    new MobEffectInstance(MobEffects.JUMP_BOOST, 20 * 20, 1), 1.0f))
            .build();


    //Nutrition Properties for Pizzas Without Toppings
    public static final FoodProperties PLAIN_PIZZA = (new FoodProperties.Builder())
            .nutrition(14).saturationModifier(0.8f).build();

    //Nutrition Properties for Pizzas with Toppings
    public static final FoodProperties PIZZA_WITH_TOPPINGS = (new FoodProperties.Builder())
            .nutrition(16).saturationModifier(0.8f).build();

    public static final FoodProperties FP_CHEESE_CURDS = (new FoodProperties.Builder())
            .nutrition(4).saturationModifier(0.4f).build();

    public static final FoodProperties FP_MOZZ_CHEESE = (new FoodProperties.Builder())
            .nutrition(6).saturationModifier(0.5f).build();

    public static final FoodProperties FP_BREAD_STICK = (new FoodProperties.Builder())
            .nutrition(7).saturationModifier(0.4f).build();

    public static final Item CHEESE_PIZZA = register(
            PizzacraftItemIds.CHEESE_PIZZA,
            Item::new,
            new Item.Properties().food(PLAIN_PIZZA)
    );

    public static final Item ANCHOVY_PIZZA = register(
            PizzacraftItemIds.ANCHOVY_PIZZA,
            Item::new,
            new Item.Properties().food(PIZZA_WITH_TOPPINGS, WATER_BREATHING_COMPONENT)
    );

    public static final Item HAWAIIAN_PIZZA = register(
            PizzacraftItemIds.HAWAIIAN_PIZZA,
            Item::new,
            new Item.Properties().food(PIZZA_WITH_TOPPINGS, LUCKY_COMPONENT)
    );

    public static final Item PEPPERONI_PIZZA = register(
            PizzacraftItemIds.PEPPERONI_PIZZA,
            Item::new,
            new Item.Properties().food(PIZZA_WITH_TOPPINGS, FIRE_RESISTANCE_COMPONENT)
    );

    public static final Item SAUSAGE_PIZZA = register(
            PizzacraftItemIds.SAUSAGE_PIZZA,
            Item::new,
            new Item.Properties().food(PIZZA_WITH_TOPPINGS, STRENGTH_COMPONENT)
    );

    public static final Item VEGGIE_PIZZA = register(
            PizzacraftItemIds.VEGGIE_PIZZA,
            Item::new,
            new Item.Properties().food(PIZZA_WITH_TOPPINGS, ABSORPTION_COMPONENT)
    );

    public static final Item BACON_PIZZA = register(
            PizzacraftItemIds.BACON_PIZZA,
            Item::new,
            new Item.Properties().food(PIZZA_WITH_TOPPINGS, HASTE_COMPONENT)
    );

    public static final Item MUSHROOM_PIZZA = register(
            PizzacraftItemIds.MUSHROOM_PIZZA,
            Item::new,
            new Item.Properties().food(PIZZA_WITH_TOPPINGS, JUMP_BOOST_COMPONENT)
    );

    public static final Item CHEESE_CURDS = register(
            PizzacraftItemIds.CHEESE_CURDS,
            Item::new,
            new Item.Properties().food(FP_CHEESE_CURDS)
                    .craftRemainder(Items.BOWL)
                    .stacksTo(16)
                    .usingConvertsTo(Items.BOWL)
    );

    public static final Item MOZZ_CHEESE = register(
            PizzacraftItemIds.MOZZ_CHEESE,
            Item::new,
            new Item.Properties().food(FP_MOZZ_CHEESE)
    );

    public static final Item BREAD_STICK = register(
            PizzacraftItemIds.BREAD_STICK,
            Item::new,
            new Item.Properties().food(FP_BREAD_STICK)
    );


    public static void initialize(){
        // Get the event for modifying entries in the ingredients group.
        // And register an event handler that adds our cheese_pizza item to the ingredients group.
        // This is a test to see if we can do it and to follow the tutorial, needs to be removed later.
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.CHEESE_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.ANCHOVY_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.HAWAIIAN_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.PEPPERONI_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.SAUSAGE_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.VEGGIE_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.BACON_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.MUSHROOM_PIZZA));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.CHEESE_CURDS));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.MOZZ_CHEESE));
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register((creativeTab) -> creativeTab.accept(PizzacraftItems.BREAD_STICK));
    }
}

//public static final ResourceKey<Item> CHEESE_PIZZA = create("cheese_pizza");

