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

public class Pantry implements Database {
    private MutableLiveData<List<Ingredient>> pantry;

    public Pantry() {
        pantry = new MutableLiveData<List<Ingredient>>();
    }

    public void fetch(String username) {
        FirebaseDatabase.getInstance().getReference().child("users").child(username)
                .child("pantry").addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            pantry.setValue(firebaseConverter(snapshot));
                        } else {
                            Log.d("Pantry.fetch", "Pantry does not exist for user.");
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.d("Pantry.fetch", "firebase.onCancelled");
                    }

                    public List<Ingredient> firebaseConverter(@NonNull DataSnapshot snapshot) {
                        ArrayList<Ingredient> ingredients = new ArrayList<>();
                        for (DataSnapshot ingredientSnapshot : snapshot.getChildren()) {
                            ingredients.add(new Ingredient(
                                    ingredientSnapshot
                                            .child("ingredientName").getValue(String.class),
                                    ingredientSnapshot.child("quantity").getValue(Integer.class),
                                    ingredientSnapshot.child("calories").getValue(Integer.class),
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
            .child("pantry").child(ingredient.getIngredientName())
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) { //if exists, add to existing amount
                        int prevQuantity = snapshot.child("quantity").getValue(Integer.class);
                        FirebaseDatabase.getInstance().getReference().child("users")
                            .child(username).child("pantry")
                            .child(ingredient.getIngredientName()).child("quantity")
                            .setValue(prevQuantity + ingredient.getQuantity());
                    } else { //if not exist, write anew
                        FirebaseDatabase.getInstance().getReference().child("users")
                            .child(username).child("pantry")
                            .child(ingredient.getIngredientName()).setValue(ingredient);
                    }
                }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.d("Pantry.add", "firebase.onCancelled");
                    }
                });
    }

    public void add(String username, Object object) {
        if (object instanceof Ingredient) {
            add(username, (Ingredient) object);
        } else {
            Log.d("Pantry.add", "Object is not an ingredient.");
        }
    }

    public void remove(String username, Ingredient ingredient) { //full removal
        FirebaseDatabase.getInstance().getReference().child("users").child(username)
                .child("pantry").child(ingredient.getIngredientName()).removeValue();
    }

    public void remove(String username,
                       Ingredient ingredient, int amount) { //remove amount specified
        for (Ingredient i : pantry.getValue()) {
            if (i.getIngredientName().equals(ingredient.getIngredientName())) {
                if (i.getQuantity() - amount < 0) {
                    remove(username, ingredient);
                } else {
                    FirebaseDatabase.getInstance().getReference().child("users").child(username)
                            .child("pantry").child(ingredient.getIngredientName()).child("quantity")
                            .setValue(i.getQuantity() - amount);
                }
            }
        }
    }

    public MutableLiveData<List<Ingredient>> get() {
        return pantry;
    }

    public int size() {
        return pantry.getValue().size();
    }

    public boolean contains(Ingredient ingredient) {
        for (int i = 0; i < pantry.getValue().size(); i++) {
            if (pantry.getValue().get(i).getIngredientName()
                    .equals(ingredient.getIngredientName())) {
                return true;
            }
        }
        return false;
    }


}
