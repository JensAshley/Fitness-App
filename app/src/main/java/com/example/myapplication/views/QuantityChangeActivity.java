package com.example.myapplication.views;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.myapplication.R;
import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.viewmodels.QuantityChangeViewModel;


public class QuantityChangeActivity extends AppCompatActivity {

    private String username;
    private String ingredient;
    private EditText nameEditText;
    private EditText quantityEditText;
    private EditText caloriesEditText;
    private EditText expirationEditText;
    private QuantityChangeViewModel quantityChangeViewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quantitychange);

        nameEditText = findViewById(R.id.editTextName);
        quantityEditText = findViewById(R.id.editTextQuantity);
        caloriesEditText = findViewById(R.id.editTextCalories);
        expirationEditText = findViewById(R.id.editTextExpiration);
        Button btnRemove = findViewById(R.id.ingredientFormRemove);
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
            ingredient = extras.getString("ingredient");
        }

        for (Ingredient i : LoggedInUser.getInstance().getPantry().get().getValue()) {
            if (i.getIngredientName().equals(ingredient)) {
                nameEditText.setText(i.getIngredientName());
                quantityEditText.setText(String.valueOf(i.getQuantity()));
                caloriesEditText.setText(String.valueOf(i.getCalories()));
                expirationEditText.setText(i.getExpirationDate());
            }
        }

        quantityChangeViewModel = new ViewModelProvider(this).get(QuantityChangeViewModel.class);
        ingredientFormSubmit.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                String ingredientName = nameEditText.getText().toString().trim();
                String quantity = quantityEditText.getText().toString().trim();
                String calories = caloriesEditText.getText().toString().trim();
                String expirationDate = expirationEditText.getText().toString().trim();
                int q = Integer.parseInt(quantity);
                int c = Integer.parseInt(calories);
                quantityChangeViewModel.addIngredient(ingredientName,
                        q, c, expirationDate,
                        QuantityChangeActivity.this);
                hideKeyboard();
                nameEditText.setText("");
                quantityEditText.setText("");
                caloriesEditText.setText("");
                expirationEditText.setText("");
                Intent toInputMeal = new Intent(
                        QuantityChangeActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRemove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ingredientName = nameEditText.getText().toString().trim();
                String quantity = quantityEditText.getText().toString().trim();
                String calories = caloriesEditText.getText().toString().trim();
                String expirationDate = expirationEditText.getText().toString().trim();
                int q = Integer.parseInt(quantity);
                int c = Integer.parseInt(calories);
                quantityChangeViewModel.removeIngredient(ingredientName,
                        q, c, expirationDate,
                        QuantityChangeActivity.this);
                hideKeyboard();
                nameEditText.setText("");
                quantityEditText.setText("");
                caloriesEditText.setText("");
                expirationEditText.setText("");
                Intent toInputMeal = new Intent(
                        QuantityChangeActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(
                                QuantityChangeActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(
                                QuantityChangeActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(QuantityChangeActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(
                        QuantityChangeActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(QuantityChangeActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(QuantityChangeActivity.this, HomeActivity.class);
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
