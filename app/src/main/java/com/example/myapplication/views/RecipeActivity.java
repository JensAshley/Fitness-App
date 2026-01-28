package com.example.myapplication.views;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.content.Intent;

import com.example.myapplication.R;
import com.example.myapplication.model.Adapter;
import com.example.myapplication.model.AlphabeticalSortingStrategy;
import com.example.myapplication.model.CalorieSortingStrategy;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.model.Recipe;
import com.example.myapplication.viewmodels.RecipeViewModel;
import com.google.firebase.database.DatabaseReference;

import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class RecipeActivity extends AppCompatActivity {

    private DatabaseReference mRef;
    private ListView myListView;
    //ArrayList<Recipe> myArrayList = new ArrayList<>();

    private RecipeViewModel viewModel;

    private Adapter adapter;
    private String username;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipes);

        viewModel = new ViewModelProvider(this).get(RecipeViewModel.class);
        myListView = findViewById(R.id.listview);

        LoggedInUser.getInstance().getRecipeDB().fetch(LoggedInUser.getInstance().getUsername());

        adapter = new Adapter(RecipeActivity.this, R.layout.items, new ArrayList<>());
        myListView.setAdapter(adapter);
        LoggedInUser.getInstance().getRecipeDB().fetch(LoggedInUser.getInstance().getUsername());
        viewModel.fetchRecipes();

        LoggedInUser.getInstance().getRecipeDB().get().observe(this, recipes -> {
            adapter.clear();
            adapter.addAll(recipes);
            adapter.notifyDataSetChanged();
        });
        myListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                Recipe selectedRecipe = (Recipe)
                        adapterView
                                .getItemAtPosition(position);
                // Adapt this line to your implementation
                if (selectedRecipe.getEnough().equals("true")) {
                    Intent toInputMeal = new Intent(
                            RecipeActivity.this, RecipeDetailsActivity.class);
                    toInputMeal.putExtra("username", username);
                    toInputMeal.putExtra("recipe", selectedRecipe.getName());
                    startActivity(toInputMeal);
                } else {
                    // Optionally show a message indicating that not all ingredients are available
                    Toast.makeText(
                            RecipeActivity.this,
                            "Not enough ingredients for this recipe",
                            Toast.LENGTH_SHORT).show();
                    viewModel.addMissingIngredients(selectedRecipe);
                }
            }
        });

        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        Button btnSortCalories = findViewById(R.id.sortByCalorie);
        Button btnSortAlpha = findViewById(R.id.sortAlpha);
        ImageButton btnHome = findViewById(R.id.btnHome);
        Button btnAdd = findViewById(R.id.buttonAddRecipe);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        btnSortAlpha.setOnClickListener(v -> {
            viewModel.sortRecipes(new AlphabeticalSortingStrategy());
            adapter.notifyDataSetChanged(); // Or any other strategy
            Log.d("If Pressed", "button a-z pressed");
        });

        btnSortCalories.setOnClickListener(v -> {
            viewModel.sortRecipes(new CalorieSortingStrategy());
            adapter.notifyDataSetChanged(); // Or any other strategy
        });

        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });


        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(RecipeActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(
                        RecipeActivity.this, RecipeFormActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });
    }
}