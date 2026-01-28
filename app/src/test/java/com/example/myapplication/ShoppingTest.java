package com.example.myapplication;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.StoreList;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;

public class ShoppingTest {

    private StoreList storeList;

    @Before
    public void setUp() {
        storeList = new StoreList();
        storeList.fetch("testUser");
    }

    // General Ingredient Add test
    @Test
    public void testAddIngredient() {
        Ingredient newIngredient = new Ingredient("Onion", 2, 30, "2024-07-20");
        storeList.add(newIngredient);
        assertEquals(3, storeList.size());
    }


    // General Ingredient Remove Test
    @Test
    public void testRemoveIngredient() {
        Ingredient toRemove = new Ingredient("Tomato", 5, 20, "2024-05-10");
        storeList.remove(toRemove);
        assertEquals(1, storeList.size());
    }

    @Test
    public void testStoreListInitialization() {
        // Verify the shopping list is not null and is initially empty for a non-test user
        StoreList newStoreList = new StoreList();
        newStoreList.fetch("nonExistentUser");
        assertTrue(newStoreList.getStoreList().isEmpty());
    }

    @Test
    public void testUpdateIngredientQuantity() {
        // Test updating the quantity of an existing ingredient
        Ingredient existingIngredient = new Ingredient("Potato", 10, 15, "2024-06-15");
        storeList.add(existingIngredient);
        assertEquals(10, storeList.getStoreList().get(1).getQuantity());
    }

    @Test
    public void testRemoveNonExistentIngredient() {
        // Attempt to remove an ingredient that does not exist in the list
        Ingredient nonExistent = new Ingredient("Banana", 1, 100, "2024-12-12");
        storeList.remove(nonExistent);
        assertEquals(2, storeList.size()); // Size should remain unchanged
    }

    @Test
    public void testPartialRemovalOfIngredientQuantity() {
        // Remove a partial quantity of an existing ingredient
        Ingredient partialRemove = new Ingredient("Tomato", 2, 20, "2024-05-10"); // 2 to be removed
        storeList.remove(partialRemove, 2);
        assertEquals(3, storeList.getStoreList().get(0).getQuantity());
    }


}
