package com.example.myapplication.model;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class ShoppingList {
    private MutableLiveData<List<Ingredient>> shoppingList;

    public ShoppingList() {
        shoppingList = new MutableLiveData<List<Ingredient>>();
        shoppingList.setValue(new ArrayList<>());
    }

    public void fetch(String username) {
        FirebaseDatabase.getInstance().getReference().child("users").child(username)
                .child("shoppingList").addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            shoppingList.setValue(firebaseConverter(snapshot));
                        } else {
                            Log.d("ShoppingList.fetch", "ShoppingList does not exist for user.");
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.d("ShoppingList.fetch", "firebase.onCancelled");
                    }
                    public List<Ingredient> firebaseConverter(@NonNull DataSnapshot snapshot) {
                        ArrayList<Ingredient> ingredients = new ArrayList<>();
                        for (DataSnapshot ingredientSnapshot : snapshot.getChildren()) {
                            ingredients.add(new Ingredient(
                                    ingredientSnapshot
                                            .child("ingredientName").getValue(String.class),
                                    ingredientSnapshot
                                            .child("quantity").getValue(Integer.class),
                                    ingredientSnapshot
                                            .child("calories").getValue(Integer.class),
                                    ingredientSnapshot
                                            .child("expirationDate").getValue(String.class)
                            ));
                        }
                        return ingredients;
                    }
                });
    }
    public void add(String username, Ingredient ingredient) {
        FirebaseDatabase.getInstance().getReference().child("users").child(username)
            .child("shoppingList").child(ingredient.getIngredientName())
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    //note this OVERWRITES any previous entry. This is because we are supposed
                    //to reject duplicate ingredient entries.
                    FirebaseDatabase.getInstance().getReference().child("users").child(username)
                            .child("shoppingList").child(ingredient.getIngredientName())
                            .setValue(ingredient);
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("ShoppingList.add", "firebase.onCancelled");
                }
            });
    }
    public void add(String username, Object object) {
        if (object instanceof Ingredient) {
            add(username, (Ingredient) object);
        } else {
            Log.d("ShoppingList.add", "Object is not an ingredient.");
        }
    }
    public void remove(String username, Ingredient ingredient) { //full removal
        FirebaseDatabase.getInstance().getReference().child("users").child(username)
                .child("shoppingList").child(ingredient.getIngredientName()).removeValue();
    }
    public void remove(String username, Ingredient ingredient, int amount) { //remove amount
        for (Ingredient i : shoppingList.getValue()) {
            if (i.getIngredientName().equals(ingredient.getIngredientName())) {
                if (i.getQuantity() - amount < 0) {
                    remove(username, ingredient);
                } else {
                    FirebaseDatabase.getInstance().getReference()
                            .child("users").child(username)
                            .child("shoppingList")
                            .child(ingredient.getIngredientName()).child("quantity")
                            .setValue(i.getQuantity() - amount);
                }
            }
        }
    }

    public MutableLiveData<List<Ingredient>> get() {
        return shoppingList;
    }



    public int size() {
        return shoppingList.getValue().size();
    }
}
