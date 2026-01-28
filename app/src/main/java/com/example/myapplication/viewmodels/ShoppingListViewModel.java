package com.example.myapplication.viewmodels;

import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;

import java.util.ArrayList;

public class ShoppingListViewModel extends ViewModel {
    public void buy() {
        for (Ingredient i : LoggedInUser.getInstance().getShoppingList().get().getValue()) {
            LoggedInUser.getInstance().getShoppingList().remove(
                    LoggedInUser.getInstance().getUsername(), i);
            LoggedInUser.getInstance().getStore().remove(
                    LoggedInUser.getInstance().getUsername(), i, i.getQuantity());
            LoggedInUser.getInstance().getPantry().add(
                    LoggedInUser.getInstance().getUsername(), i);
        }
        LoggedInUser.getInstance().getShoppingList().get().setValue(new ArrayList<>());
    }
}
