package com.example.myapplication.model;

import java.util.ArrayList;
import java.util.List;

public class StoreList {
    private List<Ingredient> storeList;

    public StoreList() {
        storeList = new ArrayList<>();
    }

    // Simulates fetching data by initializing the list with predefined data
    public void fetch(String username) {
        // Simulate data fetching by preloading some ingredients
        if ("testUser".equals(username)) {
            ArrayList<Ingredient> ingredients = new ArrayList<>();
            ingredients.add(new Ingredient("Tomato",
                    5, 20, "2024-05-10"));
            ingredients.add(new Ingredient("Potato",
                    3, 15, "2024-06-15"));
            storeList = ingredients;
        } else {
            storeList.clear();
        }
    }

    public void add(Ingredient ingredient) {
        for (Ingredient i : storeList) {
            if (i.getIngredientName().equals(ingredient.getIngredientName())) {
                // Assuming the same item with updated quantity and other details
                i.setQuantity(ingredient.getQuantity());
                return;
            }
        }
        storeList.add(ingredient);
    }

    public void remove(Ingredient ingredient) {
        storeList.removeIf(i -> i.getIngredientName().equals(ingredient.getIngredientName()));
    }

    public void remove(Ingredient ingredient, int amount) {
        storeList.forEach(i -> {
            if (i.getIngredientName().equals(ingredient.getIngredientName())) {
                int newQuantity = i.getQuantity() - amount;
                if (newQuantity <= 0) {
                    storeList.remove(i);
                } else {
                    i.setQuantity(newQuantity);
                }
            }
        });
    }

    public List<Ingredient> getStoreList() {
        return new ArrayList<>(storeList);
        // Return a copy of the list to prevent external modification
    }

    public int size() {
        return storeList.size();
    }
}