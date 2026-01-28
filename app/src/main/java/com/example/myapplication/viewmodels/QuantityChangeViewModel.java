package com.example.myapplication.viewmodels;

import android.widget.Toast;

import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.views.QuantityChangeActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class QuantityChangeViewModel extends ViewModel {
    public void addIngredient(String ingredientName,
                              int quantity,
                              int calories, String expirationDate,
                              QuantityChangeActivity quantityChangeActivity) {
        DatabaseReference userDatabase = FirebaseDatabase
                .getInstance().getReference().child("users");
        DatabaseReference userPantryDatabase = userDatabase
                .child(LoggedInUser.getInstance().getUsername()).child("pantry");
        Ingredient ingredient = new Ingredient(ingredientName,
                quantity, calories, expirationDate);

        if (quantity < 0) {
            Toast.makeText(quantityChangeActivity,
                    "Quantity cannot be negative. Click remove instead.",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        userPantryDatabase.child(ingredientName).setValue(ingredient);
        LoggedInUser.getInstance().getPantry()
                .fetch(LoggedInUser.getInstance().getUsername());
    }

    public void removeIngredient(String ingredientName,
                                 int quantity, int calories, String expirationDate,
                                 QuantityChangeActivity quantityChangeActivity) {
        Ingredient ingredient = new Ingredient(ingredientName,
                quantity, calories, expirationDate);

        LoggedInUser.getInstance().getPantry()
                .remove(LoggedInUser.getInstance().getUsername(), ingredient);
    }
}
