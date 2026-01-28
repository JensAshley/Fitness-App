package com.example.myapplication.views;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import android.view.View;
import android.widget.Button;
import android.content.Intent;
import android.widget.ImageButton;
import android.widget.ListView;

import com.example.myapplication.R;
import com.example.myapplication.model.AdapterIng;
import com.example.myapplication.viewmodels.RecipeDetailViewModel;

import java.util.ArrayList;

public class RecipeDetailsActivity extends AppCompatActivity {
    private String username;
    private String recipe;
    private ListView myListView;
    private AdapterIng adapter;
    private RecipeDetailViewModel viewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activty_recipedetails);

        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        ImageButton btnHome = findViewById(R.id.btnHome);
        Button btnCook = findViewById(R.id.cookMeal);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
            recipe = extras.getString("recipe");
        }


        viewModel = new ViewModelProvider(this).get(RecipeDetailViewModel.class);
        myListView = findViewById(R.id.listview);

        adapter = new AdapterIng(
                RecipeDetailsActivity.this, R.layout.recipeitems, new ArrayList<>());
        myListView.setAdapter(adapter);

        if (recipe != null) {
            viewModel.fetchRecipes(recipe);
        }


        viewModel.getIngredients().observe(this, ingredients -> {
            adapter.clear();
            adapter.addAll(ingredients);
            adapter.notifyDataSetChanged();
        });


        btnCook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.cookMeal(recipe);
            }
        });


        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(
                        RecipeDetailsActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });


        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeDetailsActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(RecipeDetailsActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeDetailsActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeDetailsActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

    }
}
