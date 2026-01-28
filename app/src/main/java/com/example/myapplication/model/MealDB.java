package com.example.myapplication.model;

import android.util.Log;

import androidx.annotation.NonNull;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class MealDB implements Database {
    private Map<String, Map<String, Map<String, List<Meal>>>> mealDB;

    public MealDB() {
        mealDB = new HashMap<String, Map<String, Map<String, List<Meal>>>>();
    }

    public void fetch(String username) {
        FirebaseDatabase.getInstance().getReference().child("users").child(username).child("meals")
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        mealDB = firebaseConverter(snapshot);
                    } else {
                        Log.d("Failed fetch",
                                "Failed to fetch due to snapshot not existing.");
                    }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("Failed fetch", "Failed to fetch meals because of firebase");
                }
                //firebase returns several layers of hashmaps as it does not understand how to
                // turn a hashmap into a meal object. This iterates through a full meal database
                // (three layers for dates) and converts the final layer of hashmap into a list
                // of meal objects. likely refactorable but i bruteforced it out of spite
                public Map<String, Map<String, Map<String, List<Meal>>>>
                    firebaseConverter(@NonNull DataSnapshot snapshot) {
                    Map<String, Map<String, Map<String, List<Meal>>>> result = new HashMap<>();
                    for (DataSnapshot yearSnapshot : snapshot.getChildren()) {
                        Map<String, Map<String, List<Meal>>> yearMap = new HashMap<>();
                        String year = yearSnapshot.getKey();
                        for (DataSnapshot monthSnapshot : yearSnapshot.getChildren()) {
                            Map<String, List<Meal>> monthMap = new HashMap<>();
                            String month = monthSnapshot.getKey();
                            for (DataSnapshot daySnapshot : monthSnapshot.getChildren()) {
                                List<Meal> mealsList = new ArrayList<>();
                                for (DataSnapshot mealSnapshot : daySnapshot.getChildren()) {
                                    Meal meal = new Meal(
                                            mealSnapshot.child("name").getValue(String.class),
                                            mealSnapshot.child("calories").getValue(Integer.class)
                                    );
                                    mealsList.add(meal);
                                }
                                String day = daySnapshot.getKey();
                                monthMap.put(day, mealsList);
                            }
                            yearMap.put(month, monthMap);
                        }
                        result.put(year, yearMap);
                    }
                    return result;
                }
            });
    }
    public void add(String username, Meal meal) {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        FirebaseDatabase.getInstance().getReference().child("users").child(username)
            .child("meals").child(today)
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (!snapshot.exists()) {
                        FirebaseDatabase.getInstance().getReference().child("users").child(username)
                            .child("meals").child(today).child(meal.getName()).setValue(meal);
                    } else {
                        add(username, new Meal(meal.getName() + "_new", meal.getCalories()));
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("MealDB.add", "firebase.onCancelled");
                }
            });
    }
    public void add(String username, Meal meal, String date) {
        FirebaseDatabase.getInstance().getReference().child("users").child(username)
            .child("meals").child(date).child(meal.getName())
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (!snapshot.exists()) {
                        FirebaseDatabase.getInstance().getReference().child("users").child(username)
                                .child("meals").child(date).child(meal.getName()).setValue(meal);
                    } else {
                        add(username, new Meal(meal.getName() + "_new", meal.getCalories()), date);
                    }
                }
                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                    Log.d("MealDB.add", "firebase onCancelled");
                }
            });
    }
    public void add(String username, Object object) {
        if (object instanceof Meal) {
            add(username, (Meal) object);
        } else {
            Log.d("MealDB.add", "Object is not a Meal.");
        }
    }
    public void add(String username, Object object, String date) {
        if (object instanceof Meal) {
            add(username, (Meal) object, date);
        } else {
            Log.d("MealDB.add", "Object is not a Meal.");
        }
    }
    public List<Meal> get() {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd"));
        String[] split = date.split("/");
        try {
            return mealDB
                    .get(split[0]).get(split[1]).getOrDefault(split[2], new ArrayList<>());
        } catch (NullPointerException exception) {
            Log.d("getMeals", "getDailyMeals fail, meals NullPointerException.");
            return new ArrayList<>();
        }
    }
    public List<Meal> get(String date) {
        String[] split = date.split("/"); //size of 3 if year/month/day, size of 2 if year/month
        if (split.length == 3) {
            try {
                return mealDB
                        .get(split[0]).get(split[1]).getOrDefault(split[2], new ArrayList<>());
            } catch (NullPointerException exception) {
                Log.d("mealDB.get", "split.length == 3, NullPointerExc");
                return new ArrayList<>();
            }
        } else if (split.length == 2) {
            try {
                Map<String, List<Meal>> monthlyMealsMap =
                        mealDB.getOrDefault(split[0], new HashMap<>())
                                .getOrDefault(split[1], new HashMap<>());
                List<Meal> monthlyMeals = new ArrayList<>();
                for (List<Meal> meals : monthlyMealsMap.values()) {
                    monthlyMeals.addAll(meals);
                }
                return monthlyMeals;
            } catch (NullPointerException exception) {
                Log.d("mealDB.get", "split.length == 2, NullPointerExc.");
                return new ArrayList<>();
            }
        }
        Log.d("mealDB.get", "split.length != 3, 2");
        return new ArrayList<>();
    }
}
