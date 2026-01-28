package com.example.myapplication.model;

import android.util.Log;

import java.util.Collections;
import java.util.List;

public class CalorieSortingStrategy implements SortingStrategy {
    @Override
    public void sort(List<Recipe> recipes) {
        Log.d("CalorieSort", "Before sorting:");
        for (Recipe recipe : recipes) {
            Log.d("CalorieSort", recipe.getName() + ": " + recipe.getTotalCalories() + " calories");
        }

        Collections.sort(recipes, (recipe1, recipe2) ->
                 recipe2.getTotalCalories() - recipe1.getTotalCalories());

        Log.d("CalorieSort", "After sorting:");
        for (Recipe recipe : recipes) {
            Log.d("CalorieSort", recipe.getName() + ": " + recipe.getTotalCalories() + " calories");
        }
    }
}
