package com.example.myapplication;

import com.example.myapplication.model.Ingredient;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class IngredientTest {
    private Ingredient ingredient;

    @Before
    public void setUp() {
        ingredient = new Ingredient();
    }

    @Test
    public void testDefaultValues() {
        assertEquals("none", ingredient.getIngredientName());
        assertEquals(0, ingredient.getQuantity());
        assertEquals(0, ingredient.getCalories());
        assertEquals("none", ingredient.getExpirationDate());
    }

    @Test
    public void testFoodConstructor() {
        Ingredient customIngredient = new Ingredient("Tofu", 2, 300, "none");
        assertEquals("Tofu", customIngredient.getIngredientName());
        assertEquals(2, customIngredient.getQuantity());
        assertEquals(300, customIngredient.getCalories());
        assertEquals("none", customIngredient.getExpirationDate());
    }

    @Test
    public void testPaneerAssertion() {
        ingredient.setIngredientName("Paneer");
        assertEquals("Paneer", ingredient.getIngredientName());
    }

    @Test
    public void testCalorieMaker() {
        ingredient.setCalories(150);
        assertEquals(150, ingredient.getCalories());
    }

    @Test
    public void testLongMealName() {
        String longName = "Long string Jenssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssss";
        ingredient.setIngredientName(longName);
        assertEquals(longName, ingredient.getIngredientName());
    }

}
