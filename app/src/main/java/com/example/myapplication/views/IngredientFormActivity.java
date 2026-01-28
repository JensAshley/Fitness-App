package com.example.myapplication.views;

import android.content.Context;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.content.Intent;
import android.widget.EditText;
import android.widget.ImageButton;


import com.example.myapplication.R;
import com.example.myapplication.viewmodels.IngredientFormViewModel;

public class IngredientFormActivity extends AppCompatActivity {
    private String username;
    private EditText nameEditText;
    private EditText quantityEditText;
    private EditText caloriesEditText;
    private EditText expirationEditText;
    private IngredientFormViewModel ingredientFormViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingredientform);

        nameEditText = findViewById(R.id.editTextName);
        quantityEditText = findViewById(R.id.editTextQuantity);
        caloriesEditText = findViewById(R.id.editTextCalories);
        expirationEditText = findViewById(R.id.editTextExpiration);
        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        ImageButton btnHome = findViewById(R.id.btnHome);
        Button ingredientFormSubmit = findViewById(R.id.ingredientFormSubmit);

        // Set up click listeners

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        ingredientFormViewModel = new ViewModelProvider(
                IngredientFormActivity.this).get(IngredientFormViewModel.class);
        ingredientFormSubmit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String ingredientName = nameEditText.getText().toString().trim();
                String quantity = quantityEditText.getText().toString().trim();
                String calories = caloriesEditText.getText().toString().trim();
                String expirationDate = expirationEditText.getText().toString().trim();
                int q = Integer.parseInt(quantity);
                int c = Integer.parseInt(calories);
                ingredientFormViewModel.addIngredient(ingredientName,
                        q, c, expirationDate, IngredientFormActivity.this);
                hideKeyboard();
                nameEditText.setText("");
                quantityEditText.setText("");
                caloriesEditText.setText("");
                expirationEditText.setText("");
            }
        });

        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientFormActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientFormActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientFormActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(
                        IngredientFormActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientFormActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientFormActivity.this, HomeActivity.class);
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

        return caloriesEditText;

    }

    public EditText getExpirationEditText() {

        return expirationEditText;

    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm =
                    (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

}