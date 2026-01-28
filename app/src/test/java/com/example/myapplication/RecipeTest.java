package com.example.myapplication;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.Recipe;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class RecipeTest {
    private Recipe recipe;

    @Before
    public void setUp() {
        recipe = new Recipe();
    }

    @Test
    public void testDefaultValues() {
        assertEquals(null, recipe.getName());
        assertNotNull(recipe.getIngredients());
        assertEquals(0, recipe.getIngredients().size());
    }

    @Test
    public void testNameConstructor() {
        Recipe customRecipe = new Recipe("Pasta");
        assertEquals("Pasta", customRecipe.getName());
        assertNotNull(customRecipe.getIngredients());
        assertEquals(0, customRecipe.getIngredients().size());
    }

    @Test
    public void testNameAndIngredientsConstructor() {
        List<Ingredient> ingredients = new ArrayList<>();
        ingredients.add(new Ingredient("Tomato", 2, 50, "2024-04-01"));
        ingredients.add(new Ingredient("Pasta", 1, 200, "2024-04-15"));

        Recipe customRecipe = new Recipe("Pasta", ingredients);
        assertEquals("Pasta", customRecipe.getName());
        assertNotNull(customRecipe.getIngredients());
        assertEquals(2, customRecipe.getIngredients().size());
        assertEquals("Tomato", customRecipe.getIngredients().get(0).getIngredientName());
        assertEquals("Pasta", customRecipe.getIngredients().get(1).getIngredientName());
    }

    @Test
    public void testNameSetter() {
        recipe.setName("Pizza");
        assertEquals("Pizza", recipe.getName());
    }

    @Test
    public void testAddIngredient() {
        Ingredient ingredient = new Ingredient("Cheese", 3, 100, "2024-04-10");
        recipe.getIngredients().add(ingredient);
        assertEquals(1, recipe.getIngredients().size());
        assertEquals("Cheese", recipe.getIngredients().get(0).getIngredientName());
    }
    @Test
    public void testRemoveIngredient() {
        Ingredient ingredient1 = new Ingredient("Tomato", 2, 50, "2024-04-01");
        Ingredient ingredient2 = new Ingredient("Pasta", 1, 200, "2024-04-15");

        recipe.getIngredients().add(ingredient1);
        recipe.getIngredients().add(ingredient2);

        recipe.getIngredients().remove(ingredient1);

        assertEquals(1, recipe.getIngredients().size());
        assertEquals("Pasta", recipe.getIngredients().get(0).getIngredientName());
    }

    @Test
    public void testRecipeWithIngredients() {
        Ingredient ingredient1 = new Ingredient("Tomato", 2, 50, "2024-04-01");
        Ingredient ingredient2 = new Ingredient("Pasta", 1, 200, "2024-04-15");

        recipe.getIngredients().add(ingredient1);
        recipe.getIngredients().add(ingredient2);

        assertNotNull(recipe.getIngredients());
        assertEquals(2, recipe.getIngredients().size());
    }

    @Test
    public void testSetName() {
        recipe.setName("Pizza");
        assertEquals("Pizza", recipe.getName());
    }


}
