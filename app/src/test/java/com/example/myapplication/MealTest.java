package com.example.myapplication;

import com.example.myapplication.model.Meal;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class MealTest {
    private Meal meal;

    @Before
    public void setUp() {
        meal = new Meal();
    }

    @Test
    public void testDefaultValues() {
        assertEquals("none", meal.getName());
        assertEquals(0, meal.getCalories());
    }

    @Test
    public void testFoodConstructor() {
        Meal customMeal = new Meal("Takoyaki", 300);
        assertEquals("Takoyaki", customMeal.getName());
        assertEquals(300, customMeal.getCalories());
    }

    @Test
    public void testFuragakeAssertion() {
        meal.setName("Furagake");
        assertEquals("Furagake", meal.getName());
    }

    @Test
    public void testCalorieMaker() {
        meal.setCalories(150);
        assertEquals(150, meal.getCalories());
    }

    @Test
    public void testLongMealName() {
        String longName = "Long string Jenssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssssss";
        meal.setName(longName);
        assertEquals(longName, meal.getName());
    }

}
