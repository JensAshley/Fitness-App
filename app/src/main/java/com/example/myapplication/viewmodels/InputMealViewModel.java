package com.example.myapplication.viewmodels;

import android.os.Build;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.Meal;
import com.example.myapplication.views.InputMealActivity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import android.widget.TextView;

import com.example.myapplication.R;
import com.example.myapplication.model.User;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class InputMealViewModel extends ViewModel {
    public void displayUserInfo(String username, InputMealActivity inputMealActivity) {
        /*
        if (username == null) {
            Toast.makeText(inputMealActivity, "Username is null", Toast.LENGTH_SHORT).show();
            return;
        }
         */

        DatabaseReference userDatabase = FirebaseDatabase.getInstance().getReference("users");

        userDatabase.child(username).addListenerForSingleValueEvent(new ValueEventListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    User user = snapshot.getValue(User.class);

                    TextView name = inputMealActivity.findViewById(R.id.userNameTextView);
                    name.append(user.getUsername());
                    TextView height = inputMealActivity.findViewById(R.id.userHeightTextView);
                    height.append(String.valueOf(user.getHeight()));
                    TextView weight = inputMealActivity.findViewById(R.id.userWeightTextView);
                    weight.append(String.valueOf(user.getWeight()));
                    TextView age = inputMealActivity.findViewById(R.id.userAgeTextView);
                    age.append(String.valueOf(user.getAge()));
                    TextView gender = inputMealActivity.findViewById(R.id.userGenderTextView);
                    gender.append(user.getGender());
                    TextView calorieIntake = inputMealActivity
                            .findViewById(R.id.dailyCalorieTextView);
                    String today = LocalDate.now().format(DateTimeFormatter
                            .ofPattern("MM/dd/yyyy"));
                    user.getCalorieIntake(today, calorieIntake);
                    TextView calorieGoal = inputMealActivity.findViewById(R.id.calorieGoalTextView);
                    calorieGoal.append(String.valueOf(user.getCalorieGoal()));
                } else {
                    Toast.makeText(inputMealActivity, "User does not exist",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(inputMealActivity, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void submitMeal(String username, String mealName, int calorieCount,
                           String date, InputMealActivity inputMealActivity) {
        DatabaseReference userDatabase = FirebaseDatabase.getInstance()
                .getReference().child("users");
        DatabaseReference userMealsDatabase = userDatabase.child(username).child("meals");
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));

        Meal meal = new Meal(mealName, calorieCount); //new meal

        if (!date.isEmpty()) {
            DatabaseReference userMealsDatabaseNext = userDatabase.child(date);
        } else {
            DatabaseReference userMealsDatabaseNext = userDatabase.child(today);
        }
        userMealsDatabase.child(mealName).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    meal.setName(meal.getName() + "_new");
                    if (!date.isEmpty()) {
                        userMealsDatabase.child(date).child(meal.getName()).setValue(meal);
                    } else {
                        userMealsDatabase.child(today).child(meal.getName()).setValue(meal);
                    }
                } else {
                    if (!date.isEmpty()) {
                        userMealsDatabase.child(date).child(meal.getName()).setValue(meal);
                    } else {
                        userMealsDatabase.child(today).child(meal.getName()).setValue(meal);
                    }
                }
                Toast.makeText(inputMealActivity, meal.getName() + " successfully added",
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(inputMealActivity, error.getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
