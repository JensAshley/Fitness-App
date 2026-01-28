package com.example.myapplication.viewmodels;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.model.Recipe;
import com.example.myapplication.model.SortingStrategy;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class RecipeViewModel extends ViewModel {

    private MutableLiveData<List<Recipe>> recipesLiveData;
    private List<Recipe> currentRecipes = new ArrayList<>();
    private DatabaseReference mRef;

    public RecipeViewModel() {
        recipesLiveData = new MutableLiveData<>();
        mRef = FirebaseDatabase.getInstance().getReference("recipe");
        fetchRecipes();
    }

    public LiveData<List<Recipe>> getRecipes() {
        return recipesLiveData;
    }


    public void fetchRecipes() {
        mRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                for (Recipe recipe : LoggedInUser.getInstance().getRecipeDB().get().getValue()) {
                    for (Ingredient ingredient : recipe.getIngredients()) {
                        if (!LoggedInUser.getInstance().getPantry().contains(ingredient)) {
                            recipe.setEnough("false");
                        } else if (LoggedInUser.getInstance().getPantry().contains(ingredient)) {
                            for (int i = 0; i < LoggedInUser.getInstance().getPantry()
                                    .size(); i++) {
                                if (ingredient.getIngredientName().equals(LoggedInUser
                                        .getInstance().getPantry().get().getValue().get(i)
                                        .getIngredientName())) {
                                    if (ingredient.getQuantity() <= LoggedInUser.getInstance()
                                            .getPantry().get().getValue().get(i).getQuantity()) {
                                        recipe.setEnough("true");
                                    } else {
                                        recipe.setEnough("false");
                                    }
                                }
                            }
                        }
                    }
                }
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Recipe recipe = snapshot.getValue(Recipe.class);
                    currentRecipes.add(recipe);
                }
                recipesLiveData.postValue(currentRecipes);

            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.e("RecipeViewModel",
                        "Can't listen to query " + mRef, databaseError.toException());
            }
        });

        /*
        recipesLiveData.postValue(LoggedInUser.getInstance().getRecipeDB().get());
        currentRecipes = LoggedInUser.getInstance().getRecipeDB().get();

         */
    }


    public void sortRecipes(SortingStrategy sortingStrategy) {
        Log.d("IN viewMODEL", "sort recipes inside");
        if (sortingStrategy != null && currentRecipes != null) {
            Log.d("IN viewMODEL", "sort recipes inside");
            sortingStrategy.sort(currentRecipes);
            recipesLiveData.postValue(currentRecipes);
        }
    }

    public void addMissingIngredients(Recipe recipe) {
        for (Ingredient ingredient : recipe.getIngredients()) {
            if (LoggedInUser.getInstance().getPantry().contains(ingredient)) {
                for (int i = 0; i < LoggedInUser.getInstance().getPantry().size(); i++) {
                    if (ingredient.getIngredientName().equals(LoggedInUser.getInstance()
                            .getPantry().get().getValue().get(i).getIngredientName())) {
                        if (LoggedInUser.getInstance().getPantry().get().getValue()
                                .get(i).getQuantity() < ingredient.getQuantity()) {
                            LoggedInUser.getInstance().getShoppingList()
                                    .add(LoggedInUser.getInstance().getUsername(),
                                            new Ingredient(ingredient.getIngredientName(),
                                                    ingredient.getQuantity() - LoggedInUser
                                                            .getInstance()
                                                            .getPantry().get().getValue().get(i)
                                                            .getQuantity(),
                                                    ingredient.getCalories(),
                                                    ingredient.getExpirationDate()));
                            LoggedInUser.getInstance().getStore()
                                    .add(new Ingredient(ingredient.getIngredientName(),
                                            ingredient.getQuantity() - LoggedInUser
                                                    .getInstance()
                                                    .getPantry().get().getValue().get(i)
                                                    .getQuantity(),
                                            ingredient.getCalories(),
                                            ingredient.getExpirationDate()));
                        }
                    }
                }
            } else {
                LoggedInUser.getInstance().getShoppingList().add(LoggedInUser.getInstance()
                        .getUsername(), ingredient);

                LoggedInUser.getInstance().getStore().add(ingredient);
            }
        }
    }
}
