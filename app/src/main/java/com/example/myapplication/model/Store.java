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

public class Store {
    private MutableLiveData<List<Ingredient>> store;

    public Store() {
        store = new MutableLiveData<List<Ingredient>>();
        store.setValue(new ArrayList<>());
    }

    public void fetch() {
        FirebaseDatabase.getInstance().getReference().child("store")
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        store.setValue(firebaseConverter(snapshot));
                    } else {
                        Log.d("Store.fetch", "Store does not exist for some reason.");
                    }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("Store.fetch", "firebase.onCancelled");
                }
                public List<Ingredient> firebaseConverter(@NonNull DataSnapshot snapshot) {
                    ArrayList<Ingredient> ingredients = new ArrayList<>();
                    for (DataSnapshot ingredientSnapshot : snapshot.getChildren()) {
                        ingredients.add(new Ingredient(
                                ingredientSnapshot.child("ingredientName").getValue(String.class),
                                ingredientSnapshot.child("quantity").getValue(Integer.class),
                                ingredientSnapshot.child("calories").getValue(Integer.class),
                                ingredientSnapshot.child("expirationDate").getValue(String.class)
                        ));
                    }
                    return ingredients;
                }
            });
    }
    public void add(Ingredient ingredient) {
        FirebaseDatabase.getInstance().getReference().child("store")
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    //note this OVERWRITES any previous entry. This is because we are supposed
                    //to reject duplicate ingredient entries.
                    FirebaseDatabase.getInstance().getReference().child("store")
                        .child(ingredient.getIngredientName()).setValue(ingredient);
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("Store.add", "firebase.onCancelled");
                }
            });
    }
    public void add(Object object) {
        if (object instanceof Ingredient) {
            add((Ingredient) object);
        } else {
            Log.d("Store.add", "Object is not an ingredient.");
        }
    }
    public void remove(String username, Ingredient ingredient) { //full removal
        FirebaseDatabase.getInstance().getReference().child("store")
                .child(ingredient.getIngredientName()).removeValue();
    }
    public void remove(String username, Ingredient ingredient, int amount) { //remove amount
        for (Ingredient i : store.getValue()) {
            if (i.getIngredientName().equals(ingredient.getIngredientName())) {
                if (i.getQuantity() - amount < 0) {
                    remove(username, ingredient);
                } else {
                    FirebaseDatabase.getInstance().getReference().child("store")
                        .child(ingredient.getIngredientName()).child("quantity")
                        .setValue(i.getQuantity() - amount);
                }
            }
        }
    }

    public MutableLiveData<List<Ingredient>> get() {
        return store;
    }

    public int size() {
        return store.getValue().size();
    }
}
