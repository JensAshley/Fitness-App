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

public class RecipeDB implements Database {
    private MutableLiveData<List<Recipe>> recipeDB;

    public RecipeDB() {
        recipeDB = new MutableLiveData<List<Recipe>>();
    }

    public void fetch(String username) {
        FirebaseDatabase.getInstance().getReference().child("recipe")
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        recipeDB.setValue(firebaseConverter(snapshot));
                    } else {
                        Log.d("recipeDB.fetch", "Recipe database not existent?");
                    }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("recipeDB.fetch", "firebase.onCancelled");
                }
                public List<Recipe> firebaseConverter(@NonNull DataSnapshot snapshot) {
                    ArrayList<Recipe> recipes = new ArrayList<>();
                    for (DataSnapshot recipeSnapshot : snapshot.getChildren()) {
                        ArrayList<Ingredient> ingredients = new ArrayList<>();
                        for (DataSnapshot ingredientSnapshot
                                : recipeSnapshot.child("ingredients").getChildren()) {
                            ingredients.add(new Ingredient(
                                    ingredientSnapshot.child(
                                                    "ingredientName").getValue(String.class),
                                    ingredientSnapshot.child(
                                                    "quantity").getValue(Integer.class),
                                    ingredientSnapshot.child(
                                                    "calories").getValue(Integer.class),
                                    ingredientSnapshot.child(
                                            "expirationDate").getValue(String.class)
                            ));
                        }
                        recipes.add(new Recipe(
                                recipeSnapshot.child("name").getValue(String.class), ingredients));
                    }
                    return recipes;
                }
            });
    }


    public void add(String username, Recipe recipe) {
        FirebaseDatabase.getInstance().getReference().child("recipe")
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    //note this OVERWRITES any previous entry. This is because I do not know
                    //what to do with duplicate recipes since its a global database.
                    FirebaseDatabase.getInstance().getReference().child("recipe")
                            .child(recipe.getName()).setValue(recipe);
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("RecipeDB.add", "firebase.onCancelled");
                }
            });
    }
    public void add(String username, Object object) {
        if (object instanceof Recipe) {
            add(username, (Recipe) object);
        } else {
            Log.d("RecipeDB.add", "Object is not an ingredient.");
        }
    }



    public MutableLiveData<List<Recipe>> get() {
        return recipeDB;
    }
}