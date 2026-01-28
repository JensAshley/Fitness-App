package com.example.myapplication.viewmodels;

import android.widget.Toast;

import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.views.BuyFromStoreActivity;

public class BuyFromStoreViewModel extends ViewModel {
    public void buyIngredient(String ingredientName,
                              int quantity,
                              int calories, String expirationDate,
                              BuyFromStoreActivity buyFromStoreActivity) {
        for (Ingredient i : LoggedInUser.getInstance().getStore().get().getValue()) {
            if (i.getIngredientName().equals(ingredientName)) {
                if (i.getQuantity() < quantity) {
                    Toast.makeText(buyFromStoreActivity,
                            "Cannot buy more than what's available", Toast.LENGTH_SHORT).show();
                } else {
                    break;
                }
            }
        }
        Ingredient buy = new Ingredient(ingredientName, quantity, calories, expirationDate);
        LoggedInUser.getInstance().getShoppingList().add(
                LoggedInUser.getInstance().getUsername(), buy);
    }
}
