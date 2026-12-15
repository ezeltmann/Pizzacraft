package net.frongus.pizzacraft;

import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.Item;
import vectorwing.farmersdelight.common.crafting.CookingPotBookCategory;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;

public class PizzacraftCookingRecipes {

    public static void register(HolderGetter.Provider registryLookup, RecipeOutput output) {
        HolderGetter<Item> holderGetter = registryLookup.lookupOrThrow(Registries.ITEM);
        cookCheese(holderGetter, output);
    }

    private static void cookCheese(HolderGetter<Item> holderGetter, RecipeOutput output) {
        CookingPotRecipeBuilder.cookingPotRecipe(holderGetter, PizzacraftItems.CHEESE_CURDS, 1, 200, 1.0f)
                .addIngredient(ModItems.MILK_BOTTLE.get())
                .addIngredient(ModItems.MILK_BOTTLE.get())
                .unlockedByAnyIngredient(ModItems.MILK_BOTTLE.get())
                .setRecipeBookCategory(CookingPotBookCategory.MISC)
                .save(output);
    }
}
