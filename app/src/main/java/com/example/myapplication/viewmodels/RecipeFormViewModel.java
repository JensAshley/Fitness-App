package com.example.myapplication.viewmodels;

import android.util.Log;
import android.widget.Toast;

import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;

import com.example.myapplication.views.RecipeFormActivity;
import com.example.myapplication.model.Recipe;

import java.util.ArrayList;

public class RecipeFormViewModel extends ViewModel {


    public void addRecipe(Recipe recipe) {
        Log.d("Logged", recipe.getIngredients().get(0).getIngredientName());
        LoggedInUser.getInstance()
                .getRecipeDB().add(LoggedInUser.getInstance().getUsername(), recipe);
        LoggedInUser.getInstance()
                .getRecipeDB().fetch(LoggedInUser.getInstance().getUsername());
    }

    public void addIng(String ingredientName,
                       int quantity, int calories, String expirationDate,
                       ArrayList<Ingredient> ingredients,
                       RecipeFormActivity recipeFormActivity) {
        if (quantity < 0) {
            Toast.makeText(recipeFormActivity,
                    "Quantity cannot be negative.", Toast.LENGTH_SHORT).show();
            return;
        }
        Ingredient ingredient = new Ingredient(ingredientName, quantity, calories, expirationDate);
        ingredients.add(ingredient);
    }
}
