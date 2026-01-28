package com.example.myapplication.views;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.content.Intent;

import com.example.myapplication.R;

public class HomeActivity extends AppCompatActivity {
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);

        // Set up click listeners
        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(HomeActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(HomeActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(HomeActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(HomeActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent personalInfo = new
                        Intent(HomeActivity.this, PersonalInfo.class);
                personalInfo.putExtra("username", username);
                startActivity(personalInfo);
            }
        });
    }
}