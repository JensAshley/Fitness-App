package com.example.myapplication.views;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.view.View;
import android.widget.Button;
import android.content.Intent;
import android.widget.EditText;
import android.widget.ImageButton;


import com.example.myapplication.R;
import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.Recipe;
import com.example.myapplication.viewmodels.RecipeFormViewModel;

import java.util.ArrayList;

public class RecipeFormActivity extends AppCompatActivity {
    private String username;
    private EditText nameEditText;
    private EditText quantityEditText;
    private EditText ingredientsEditText;

    private EditText calEditText;

    private EditText expEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipeform);

        nameEditText = findViewById(R.id.editTextName);
        quantityEditText = findViewById(R.id.editTextQuantity);
        ingredientsEditText = findViewById(R.id.editTextIngredients);
        calEditText = findViewById(R.id.editTextCalPerServ);
        expEditText = findViewById(R.id.editTextExpDate);
        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        ImageButton btnHome = findViewById(R.id.btnHome);
        Button recipeFormSubmit = findViewById(R.id.recipeFormSubmit);
        Button ingFormSubmit = findViewById(R.id.ingredientFormSubmit);
        // Set up click listeners
        RecipeFormViewModel recipeFormViewModel = new ViewModelProvider(
                RecipeFormActivity.this).get(RecipeFormViewModel.class);
        ArrayList<Ingredient> ingredients = new ArrayList<>();

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        ingFormSubmit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String ingredient = ingredientsEditText.getText().toString().trim();
                String quantity = quantityEditText.getText().toString().trim();
                String calories = calEditText.getText().toString().trim();
                String expirationDate = expEditText.getText().toString().trim();
                int q = Integer.parseInt(quantity);
                int c = Integer.parseInt(calories);
                recipeFormViewModel.addIng(ingredient,
                        q, c, expirationDate, ingredients,
                        RecipeFormActivity.this);
            }
        });

        recipeFormSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameEditText.getText().toString().trim();
                Recipe recipe = new Recipe(name, ingredients);
                recipeFormViewModel.addRecipe(recipe);
                Intent toInputMeal = new
                        Intent(
                                RecipeFormActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(
                                RecipeFormActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(
                                RecipeFormActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(
                                RecipeFormActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(
                        RecipeFormActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(RecipeFormActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(RecipeFormActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });
    }

    public EditText getNameEditText() {
        return nameEditText;
    }

    public EditText getQuantityEditText() {
        return quantityEditText;
    }

    public EditText getCaloriesEditText() {
        return ingredientsEditText;
    }

}