package com.example.myapplication.model;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;


import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class LoggedInUser {
    private static volatile LoggedInUser instance;
    private MutableLiveData<User> user = new MutableLiveData<>();
    private MealDB mealDB = new MealDB();
    private Pantry pantry = new Pantry();
    private RecipeDB recipeDB = new RecipeDB();
    private ShoppingList shoppingList = new ShoppingList();
    private Store store = new Store();

    private LoggedInUser() {

    }

    //main important getters. Do LoggedInUser.getInstance().getUser()...(user functions)
    public static LoggedInUser getInstance() {
        if (instance == null) {
            synchronized (LoggedInUser.class) {
                if (instance == null) {
                    instance = new LoggedInUser();
                }
            }
        }
        return instance;
    }
    public User getUser() {
        return user.getValue();
    }
    public String getUsername() {
        try {
            return user.getValue().getUsername();
        } catch (NullPointerException exc) {
            Log.d("LoggedInUser.getUsername", "user is null dummy");
            return "";
        }
    }
    public MutableLiveData<User> getUserLiveData() {
        return user;
    }
    public void setUser(User user) { //note, does not fetch from firebase, only sets user/pass
        this.user.setValue(user);
    }
    public MealDB getMealDB() {
        return mealDB;
    }
    public Pantry getPantry() {
        return pantry;
    }
    public RecipeDB getRecipeDB() {
        return recipeDB;
    }
    public ShoppingList getShoppingList() {
        return shoppingList;
    }
    public Store getStore() {
        return store;
    }

    //To be run after successfully logging in, updates user live data
    //theoretically can just be run every now and then to constantly fetch from firedb, but that
    //is likely costly and has a chance to asynchronously die of cringe.
    public void fetchUser() {
        if (instance != null) {
            FirebaseDatabase.getInstance().getReference().child("users").
                    child(this.getInstance().getUser().getUsername())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            user.setValue(snapshot.getValue(User.class));
                        } else {
                            Log.d("Failed fetch",
                                    "failed to fetch user because user doesn't exist. "
                                            + "Really bad.");
                            return; //something went *really* wrong if this happened.
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.d("Failed fetch",
                                "Failed to fetch user because Firebase error.");
                        return;
                    }
                });
        }
    }
    public void fetchAll(String username) {
        this.fetchUser(username);
        this.mealDB.fetch(username);
        this.pantry.fetch(username);
        this.recipeDB.fetch(username);
        this.shoppingList.fetch(username);
        this.store.fetch();
    }
    public void fetchUser(String username) {
        if (instance != null) {
            FirebaseDatabase.getInstance().getReference().child("users").child(username)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            user.setValue(snapshot.getValue(User.class));
                        } else {
                            Log.d("Failed fetch",
                                    "failed to fetch user because user doesn't exist. "
                                            + "Really bad.");
                            return; //something went *really* wrong if this happened.
                        }
                    }
                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Log.d("Failed fetch",
                                "Failed to fetch user because Firebase error.");
                        return;
                    }
                });
        }
    }
}
