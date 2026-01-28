package com.example.myapplication.viewmodels;


import androidx.lifecycle.ViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;


import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.model.Meal;
import com.example.myapplication.model.Recipe;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class RecipeDetailViewModel extends ViewModel {
    private MutableLiveData<List<Ingredient>> ingredientsLiveData;
    private List<Ingredient> currentIngredients = new ArrayList<>();
    private DatabaseReference mRef;

    public RecipeDetailViewModel() {
        ingredientsLiveData = new MutableLiveData<>();
        mRef = FirebaseDatabase.getInstance().getReference("recipe");
    }

    public LiveData<List<Ingredient>> getIngredients() {
        return ingredientsLiveData;
    }


    public void fetchRecipes(String recipe) {
        for (Recipe recipes : LoggedInUser.getInstance().getRecipeDB().get().getValue()) {
            if (recipes.getName().equals(recipe)) {
                ingredientsLiveData.postValue(recipes.getIngredients());
            }
        }
    }

    public void cookMeal(String recipe) {
        for (Recipe recipes : LoggedInUser.getInstance().getRecipeDB().get().getValue()) {
            if (recipes.getName().equals(recipe)) {
                LoggedInUser.getInstance().getMealDB().add(LoggedInUser.getInstance().getUsername(),
                        new Meal(recipes.getName(), recipes.getTotalCalories()),
                        LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy")));
                for (Ingredient ingredient : recipes.getIngredients()) {
                    for (int i = 0; i < LoggedInUser.getInstance().getPantry().size(); i++) {
                        if (ingredient.getIngredientName()
                                .equals(LoggedInUser.getInstance().getPantry()
                                        .get().getValue().get(i).getIngredientName())) {
                            if (ingredient.getQuantity() == LoggedInUser.getInstance()
                                    .getPantry().get().getValue().get(i).getQuantity()) {
                                LoggedInUser.getInstance().getPantry().remove(LoggedInUser
                                                .getInstance().getUsername(),
                                        LoggedInUser.getInstance().getPantry().get().getValue()
                                                .get(i));
                            } else {

                                LoggedInUser.getInstance().getPantry().remove(LoggedInUser
                                                .getInstance().getUsername(),
                                        LoggedInUser.getInstance().getPantry().get().getValue()
                                                .get(i),
                                        LoggedInUser.getInstance().getPantry().get()
                                                .getValue()
                                                .get(i).getQuantity() - ingredient.getQuantity());
                            }

                        }
                    }
                }
            }
        }
    }

}
