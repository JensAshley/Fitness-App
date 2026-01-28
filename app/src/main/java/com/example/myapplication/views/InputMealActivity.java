package com.example.myapplication.views;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import android.content.Intent;

import com.example.myapplication.R;
import com.example.myapplication.viewmodels.InputMealViewModel;

import android.widget.ImageButton;
import android.widget.EditText;

public class InputMealActivity extends AppCompatActivity {

    private String username;
    private InputMealViewModel inputMealViewModel;
    private EditText mealNameEditText;
    private EditText calorieCountEditText;

    private EditText dateEditText;
    private Button submitMealButton;

    private Button caloricGoalGraphButton;

    private Button monthlyCaloriesGraphButton;

    private TextView nameTextView;
    private TextView heightTextView;
    private TextView weightTextView;
    private TextView ageTextView;
    private TextView genderTextView;
    private TextView calorieIntakeTextView;
    private TextView calorieGoalTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_inputmeal);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        inputMealViewModel = new ViewModelProvider(InputMealActivity.this)
                .get(InputMealViewModel.class);

        mealNameEditText = findViewById(R.id.mealNameEditText);
        calorieCountEditText = findViewById(R.id.calorieCountEditText);
        dateEditText = findViewById(R.id.dateEditText);

        submitMealButton = findViewById(R.id.submitMealButton);
        submitMealButton.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) { //on submit click it adds data to the database
                String mealName = mealNameEditText.getText().toString().trim();
                String calorieCountStr = calorieCountEditText.getText().toString().trim();
                String date = dateEditText.getText().toString().trim();
                int c = Integer.parseInt(calorieCountStr);
                inputMealViewModel.submitMeal(username, mealName, c, date, InputMealActivity.this);
                hideKeyboard();
                mealNameEditText.setText("");
                calorieCountEditText.setText("");
                dateEditText.setText("");
            }
        });

        TextView nameTextView = findViewById(R.id.userNameTextView);
        TextView heightTextView = findViewById(R.id.userHeightTextView);
        TextView weightTextView = findViewById(R.id.userWeightTextView);
        TextView ageTextView = findViewById(R.id.userAgeTextView);
        TextView genderTextView = findViewById(R.id.userGenderTextView);
        TextView calorieIntakeTextView = findViewById(R.id.dailyCalorieTextView);
        TextView calorieGoalTextView = findViewById(R.id.calorieGoalTextView);
        inputMealViewModel.displayUserInfo(username, InputMealActivity.this);

        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        //Graph Buttons
        caloricGoalGraphButton = findViewById(R.id.caloricGoalGraphButton);
        monthlyCaloriesGraphButton = findViewById(R.id.monthlyCaloriesGraphButton);
        ImageButton btnHome = findViewById(R.id.btnHome);

        caloricGoalGraphButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent caloricGoalIntent = new Intent(InputMealActivity.this,
                        CaloricGoalGraphActivity.class);
                caloricGoalIntent.putExtra("username", username);
                startActivity(caloricGoalIntent);
            }
        });

        monthlyCaloriesGraphButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent monthlyCaloriesIntent = new Intent(InputMealActivity.this,
                        MonthlyCaloriesGraphActivity.class);
                monthlyCaloriesIntent.putExtra("username", username);
                startActivity(monthlyCaloriesIntent);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(InputMealActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(InputMealActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(InputMealActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(InputMealActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(InputMealActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });
    }
    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager)
                    getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
    public TextView getNameTextView() {
        return nameTextView;
    }

    public TextView getHeightTextView() {
        return heightTextView;
    }

    public TextView getWeightTextView() {
        return weightTextView;
    }

    public TextView getAgeTextView() {
        return ageTextView;
    }

    public TextView getGenderTextView() {
        return genderTextView;
    }

    public TextView getCalorieIntakeTextView() {
        return calorieIntakeTextView;
    }

    public TextView getCalorieGoalTextView() {
        return calorieGoalTextView;
    }

}