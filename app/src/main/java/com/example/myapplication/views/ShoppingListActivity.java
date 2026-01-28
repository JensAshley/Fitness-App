package com.example.myapplication.views;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.content.Intent;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ListView;

import com.example.myapplication.R;
import com.example.myapplication.model.AdapterIngShopping;
import com.example.myapplication.model.Ingredient;
import com.example.myapplication.model.LoggedInUser;
import com.example.myapplication.viewmodels.ShoppingListViewModel;

import java.util.ArrayList;

public class ShoppingListActivity extends AppCompatActivity {
    private String username;
    private AdapterIngShopping adapter;
    private ListView listView;
    private ShoppingListViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shopping_list);
        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        Button buyButton = findViewById(R.id.buyButton);
        ImageButton btnHome = findViewById(R.id.btnHome);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        LoggedInUser.getInstance().getStore().fetch();
        LoggedInUser.getInstance().getShoppingList().fetch(LoggedInUser
                .getInstance().getUsername());

        viewModel = new ViewModelProvider(this).get(ShoppingListViewModel.class);
        listView = findViewById(R.id.listview);
        CheckBox checkBox = findViewById(R.id.checkBox);

        adapter = new AdapterIngShopping(
                ShoppingListActivity.this, R.layout.recipeitems, new ArrayList<>());
        listView.setAdapter(adapter);

        LoggedInUser.getInstance().getStore().get().observe(this, ingredients -> {
            adapter.clear();
            adapter.addAll(ingredients);
            adapter.notifyDataSetChanged();
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                Ingredient selectedIngredient =
                        (Ingredient) adapterView.getItemAtPosition(position);
                // Adapt this line to your implementation
                Intent toQuantityChange = new Intent(
                        ShoppingListActivity.this, BuyFromStoreActivity.class);
                toQuantityChange.putExtra("username", username);
                toQuantityChange.putExtra("ingredient",
                        selectedIngredient.getIngredientName());
                startActivity(toQuantityChange);
            }
        });

        buyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.buy();
                recreate();
            }
        });

        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(ShoppingListActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });
        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(ShoppingListActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(ShoppingListActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(ShoppingListActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(ShoppingListActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

    }
}
