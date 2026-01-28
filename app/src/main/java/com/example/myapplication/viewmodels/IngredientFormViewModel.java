package com.example.myapplication.viewmodels;

import android.widget.Toast;

import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.views.IngredientFormActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class IngredientFormViewModel extends ViewModel {
    public void addIngredient(String ingredientName, int quantity,
                              int calories, String expirationDate,
                              IngredientFormActivity ingredientFormActivity) {
        DatabaseReference userDatabase = FirebaseDatabase.getInstance()
                .getReference().child("users");
        DatabaseReference userPantryDatabase = userDatabase
                .child(ingredientName).child("pantry");
        Ingredient ingredient = new Ingredient(
                ingredientName, quantity, calories, expirationDate);

        if (quantity < 0) {
            Toast.makeText(ingredientFormActivity,
                    "Quantity cannot be negative.", Toast.LENGTH_SHORT).show();
            return;
        }
        for (Ingredient i : LoggedInUser.getInstance().getPantry().get().getValue()) {
            if (ingredientName.equals(i.getIngredientName())) {
                Toast.makeText(ingredientFormActivity,
                        "Pantry does not accept duplicate ingredients.", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        LoggedInUser.getInstance().getPantry()
                .add(LoggedInUser.getInstance().getUser().getUsername(), ingredient);
        LoggedInUser.getInstance().getPantry().fetch(LoggedInUser.getInstance().getUsername());
    }
}
