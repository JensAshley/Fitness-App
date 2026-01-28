package com.example.myapplication.model;

import android.os.Build;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.Period;

import android.widget.TextView;

public class User {
    private String username;
    private String password;
    private String gender;
    private double height;
    private double weight;
    private long birthday;

    public User() {
        this.username = "none";
        this.password = "none";
        this.gender = "none";
        this.height = 0;
        this.weight = 0;
        this.birthday = 0;
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.gender = "none";
        this.height = 0;
        this.weight = 0;
        this.birthday = 0;
    }

    //derived attributes
    @RequiresApi(api = Build.VERSION_CODES.O)
    public int getAge() {
        LocalDate today = LocalDate.now();
        LocalDate birthdate = Instant.ofEpochMilli(birthday).atZone(ZoneId.systemDefault())
                .toLocalDate();
        return Period.between(birthdate, today).getYears();
    }

    //using revised Harris-Benedict Equation, whoever those people are.
    @RequiresApi(api = Build.VERSION_CODES.O)
    public float getCalorieGoal() {
        switch (gender) {
        case "male":
            return (float) (13.397 * weight + 4.799 * height - 5.677 * getAge() + 88.362);
        case "female":
            return (float) (9.247 * weight + 3.098 * height - 4.330 * getAge() + 447.593);
        default:
            return 2000;
        }
    }

    public void getCalorieIntake(String dateString, TextView textview) {
        DatabaseReference userMealsDatabase = FirebaseDatabase.getInstance().getReference()
                .child("users").child(username).child("meals");
        userMealsDatabase.child(dateString)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        long totalCalories = 0;
                        if (snapshot.exists()) {
                            for (DataSnapshot mealSnapshot : snapshot.getChildren()) {
                                Meal meal = mealSnapshot.getValue(Meal.class);
                                totalCalories += meal.getCalories();
                            }
                        } else {
                            return;
                        }
                        textview.setText("Daily Calorie intake: " + totalCalories);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        return;
                    }
                });
    }

    //getter/setter for private attributes
    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setBirthday(long birthday) {
        this.birthday = birthday;
    }

    public long getBirthday() {
        return birthday;
    }
}
