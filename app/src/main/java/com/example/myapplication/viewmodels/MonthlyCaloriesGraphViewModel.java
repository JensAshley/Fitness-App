package com.example.myapplication.viewmodels;

import android.os.Build;

import com.anychart.chart.common.dataentry.ValueDataEntry;

import android.util.Log;

import java.util.ArrayList;
import java.util.List;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.MutableLiveData;


import com.example.myapplication.model.Meal;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MonthlyCaloriesGraphViewModel extends ViewModel {
    private MutableLiveData<List<ValueDataEntry>> dataEntries;

    @RequiresApi(api = Build.VERSION_CODES.O)
    public MutableLiveData<List<ValueDataEntry>> getMonthlyCaloricData(String username) {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
        today = today.substring(0, 2);
        dataEntries = new MutableLiveData<>();
        Log.d("Monthlyfirebase2", today);
        loadMeals(today, username, dataEntries);
        return dataEntries;
    }


    private void loadMeals(String date, String username,
                           MutableLiveData<List<ValueDataEntry>> dataEntries) {
        Log.d("Monthlycaloricgoalfirebase", date + " " + username);
        DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("users");
        DatabaseReference userMeals = databaseReference.child(username).child("meals").child(date);
        userMeals.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (!dataSnapshot.exists()) {
                    Log.d("MONTHLYfirebase", "Does not exist");
                    return;
                }
                List<ValueDataEntry> dataEntryList = new ArrayList<>();
                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                    int dailyCalories = 0;
                    for (DataSnapshot mealSnapshot : snapshot.child("2024").getChildren()) {
                        Meal meal = mealSnapshot.getValue(Meal.class);
                        dailyCalories += meal.getCalories();
                    }
                    Log.d("MonthlycaloricgoalfirebaseENTRY",
                            String.valueOf(dailyCalories) + " " + snapshot.getKey());
                    dataEntryList.add(new ValueDataEntry(snapshot.getKey(), dailyCalories));
                }
                dataEntries.postValue(dataEntryList);
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.d("debug", "firebase failed");
                return;
            }
        });
    }

}
