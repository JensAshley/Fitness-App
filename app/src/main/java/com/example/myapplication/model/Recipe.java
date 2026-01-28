
package com.example.myapplication.model;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;


public class Recipe {
    private String name;
    private List<Ingredient> ingredients;

    private String enough;
    public Recipe() {
        this.ingredients = new ArrayList<>();
        this.enough = "false";
    }

    public Recipe(String name) {
        this.name = name;
        this.ingredients = new ArrayList<>();
        this.enough = "false";
    }
    public Recipe(String name, List<Ingredient> ingredients) {
        this.name = name;
        this.ingredients = ingredients;
        this.enough = "false";
    }
    public String getEnough() {
        return this.enough;
    }
    public void setEnough(String enough) {
        this.enough = enough;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public int getTotalCalories() {
        int calCount = 0;
        for (Ingredient ingredient : ingredients) {
            calCount += ingredient.getCalories();
            Log.d("RecipeCheck", "Cal Check"
                    + ingredient.getCalories() + " " + ingredient.getIngredientName());
        }
        return calCount;
    }
    @Override
    public String toString() {
        return "Recipe{name='" + name + "}";
    }
}