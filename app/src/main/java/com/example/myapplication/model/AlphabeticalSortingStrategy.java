package com.example.myapplication.model;

import android.util.Log;

import java.util.Collections;
import java.util.List;

public class AlphabeticalSortingStrategy implements SortingStrategy {

    @Override
    public void sort(List<Recipe> recipes) {
        Log.d("SortCheck", "Before sorting:");
        for (Recipe recipe : recipes) {
            Log.d("SortCheck", recipe.toString());
        }
        Collections.sort(recipes, (recipe1, recipe2) ->
                recipe1.getName().compareToIgnoreCase(recipe2.getName()));
        Log.d("Sorting", "List sorted alphabetically");
        Log.d("SortCheck", "After sorting:");
        for (Recipe recipe : recipes) {
            Log.d("SortCheck", recipe.toString());
        }
    }
}
