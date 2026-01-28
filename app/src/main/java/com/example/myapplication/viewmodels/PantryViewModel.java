package com.example.myapplication.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Ingredient;
import com.google.firebase.database.DatabaseReference;

import java.util.ArrayList;
import java.util.List;

public class PantryViewModel extends ViewModel {

    private MutableLiveData<List<Ingredient>> pantryLiveData;
    private List<Ingredient> pantry = new ArrayList<>();
    private DatabaseReference mRef;

    public PantryViewModel() {
        //pantryLiveData = new MutableLiveData<>();
        //mRef = FirebaseDatabase.getInstance().getReference("recipe");
        //fetchRecipes();
    }

    public LiveData<List<Ingredient>> getPantry() {
        return pantryLiveData;
    }


    private void fetchRecipes() {
        //pantryLiveData.postValue(LoggedInUser.getInstance().getPantry().get());
        //pantry = LoggedInUser.getInstance().getPantry().get();
    }

}
