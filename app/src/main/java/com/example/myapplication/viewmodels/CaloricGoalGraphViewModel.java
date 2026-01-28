package com.example.myapplication.viewmodels;

import android.os.Build;

import android.util.Log;

import androidx.annotation.NonNull;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;


import com.example.myapplication.model.Meal;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import com.example.myapplication.model.User;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CaloricGoalGraphViewModel extends ViewModel {
    private MutableLiveData<Integer> todayTotalCalories = new MutableLiveData<>();
    private MutableLiveData<Integer> caloricGoal = new MutableLiveData<>();

    public LiveData<Integer> getTodayTotalCalories(String username) {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        Log.d("caloricgoalfirebase2", today);
        loadMeals(today, username);
        return todayTotalCalories;
    }

    private void loadMeals(String date, String username) {
        Log.d("caloricgoalfirebase", date + " " + username);
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("users");
        DatabaseReference userMeals = databaseReference.child(username).child("meals").child(date);
        userMeals.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (!dataSnapshot.exists()) {
                    Log.d("caloricgoalfirebase", "Does not exist");
                    return;
                }
                int totalCalories = 0;
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    Meal meal = snapshot.getValue(Meal.class);
                    totalCalories += meal.getCalories();
                    Log.d("caloricgoalfirebase", String.valueOf(totalCalories));
                }
                todayTotalCalories.postValue(totalCalories);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.d("debug", "firebase failed");
                return;
            }
        });
    }

    public LiveData<Integer> getCaloricGoal(String username) {
        DatabaseReference databaseReference = FirebaseDatabase.getInstance()
                .getReference("users").child(username);
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (!snapshot.exists()) {
                    Log.d("caloricgoalfirebase", "Does not exist");
                    return;
                }
                User user = snapshot.getValue(User.class);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    caloricGoal.postValue((int) user.getCalorieGoal());
                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                return;
            }
        });
        return caloricGoal;
    }

}
