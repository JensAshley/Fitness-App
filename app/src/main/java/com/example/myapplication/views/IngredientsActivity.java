package com.example.myapplication.views;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.content.Intent;
import android.widget.ImageButton;
import android.widget.ListView;


import com.example.myapplication.R;
import com.example.myapplication.model.AdapterIng;
import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.viewmodels.PantryViewModel;
import com.google.firebase.database.DatabaseReference;

import java.util.ArrayList;

public class IngredientsActivity extends AppCompatActivity {
    private DatabaseReference mRef;
    private ListView myListView;
    //ArrayList<Recipe> myArrayList = new ArrayList<>();

    private PantryViewModel viewModel;

    private AdapterIng adapter;
    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ingredients);

        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        ImageButton btnHome = findViewById(R.id.btnHome);
        Button btnAdd = findViewById(R.id.addIngredient);

        // Set up click listeners

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        LoggedInUser.getInstance().getPantry().fetch(LoggedInUser.getInstance().getUsername());

        viewModel = new ViewModelProvider(this).get(PantryViewModel.class);
        myListView = findViewById(R.id.listview);

        adapter = new AdapterIng(IngredientsActivity.this, R.layout.recipeitems, new ArrayList<>());
        myListView.setAdapter(adapter);

        LoggedInUser.getInstance().getPantry().get().observe(this, ingredients -> {
            adapter.clear();
            adapter.addAll(ingredients);
            adapter.notifyDataSetChanged();
        });

        myListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                Ingredient selectedIngredient =
                        (Ingredient) adapterView.getItemAtPosition(position);
                // Adapt this line to your implementation
                Intent toQuantityChange = new Intent(
                        IngredientsActivity.this, QuantityChangeActivity.class);
                toQuantityChange.putExtra("username", username);
                toQuantityChange.putExtra("ingredient",
                        selectedIngredient.getIngredientName());
                startActivity(toQuantityChange);
            }
        });

        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientsActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientsActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientsActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientsActivity.this, IngredientFormActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientsActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(IngredientsActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(
                        IngredientsActivity.this, IngredientFormActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

    }
}