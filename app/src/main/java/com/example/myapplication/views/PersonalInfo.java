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
import android.content.Intent;

import com.example.myapplication.R;
import com.example.myapplication.viewmodels.PersonalInfoViewModel;

import android.widget.EditText;
import android.widget.ImageButton;


public class PersonalInfo extends AppCompatActivity {

    private String username;
    private PersonalInfoViewModel personalInfoViewModel;
    private EditText heightEditText;
    private EditText weightEditText;
    private EditText genderEditText;
    private EditText birthdayEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personalinfo);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }


        personalInfoViewModel =
                new ViewModelProvider(PersonalInfo.this).get(PersonalInfoViewModel.class);

        heightEditText = findViewById(R.id.editTextHeight);
        weightEditText = findViewById(R.id.editTextWeight);
        genderEditText = findViewById(R.id.editTextGender);
        birthdayEditText = findViewById(R.id.editTextBirthday);
        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        ImageButton btnHome = findViewById(R.id.btnHome);
        Button btnSubmit = findViewById(R.id.buttonSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {
                String height = heightEditText.getText().toString();
                String weight = weightEditText.getText().toString();
                String gender = genderEditText.getText().toString();
                String birthday = birthdayEditText.getText().toString();
                personalInfoViewModel.info(username, height,
                        weight, birthday, gender, PersonalInfo.this);
                hideKeyboard();
                heightEditText.setText("");
                weightEditText.setText("");
                genderEditText.setText("");
                birthdayEditText.setText("");
            }
        });

        // Set up click listeners for navbar
        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(PersonalInfo.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(PersonalInfo.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(PersonalInfo.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(PersonalInfo.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new Intent(PersonalInfo.this, HomeActivity.class);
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
    public EditText getHeightEditText() {
        return heightEditText;
    }

    public EditText getWeightEditText() {
        return weightEditText;
    }

    public EditText getGenderEditText() {
        return genderEditText;
    }

    public EditText getBirthdayEditText() {
        return birthdayEditText;
    }
}
