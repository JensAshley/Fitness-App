package com.example.myapplication.views;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.view.View;
import android.widget.Button;
import android.content.Intent;
import android.widget.ImageButton;
import android.util.Log;

import com.anychart.chart.common.dataentry.DataEntry;
import com.anychart.chart.common.dataentry.ValueDataEntry;
import com.anychart.AnyChart;
import com.anychart.AnyChartView;
import com.anychart.charts.Pie;
import com.anychart.enums.Align;
import com.anychart.enums.LegendLayout;

import com.example.myapplication.R;
import com.example.myapplication.viewmodels.CaloricGoalGraphViewModel;

import java.util.ArrayList;
import java.util.List;

public class CaloricGoalGraphActivity extends AppCompatActivity {

    private String username;

    private int caloricGoal;
    private CaloricGoalGraphViewModel caloricGoalGraphViewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_caloricgoalgraph);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        caloricGoalGraphViewModel = new ViewModelProvider(CaloricGoalGraphActivity.this)
                .get(CaloricGoalGraphViewModel.class);


        AnyChartView anyChartView = findViewById(R.id.anyChartCaloricGoalGraph);

        caloricGoalGraphViewModel.getCaloricGoal(username).observe(this, caloricGoal -> {
            this.caloricGoal = caloricGoal;
            Pie pie = AnyChart.pie();
            caloricGoalGraphViewModel.getTodayTotalCalories(username)
                    .observe(this, totalCalories -> {
                        List<DataEntry> data = new ArrayList<>();
                        Log.d("Caloric Goal total", String.valueOf(totalCalories));

                        data.add(new ValueDataEntry("Today Calories", totalCalories));
                        data.add(new ValueDataEntry("Remaining Calories",
                                Math.max(0, (int) (caloricGoal - totalCalories))));
                        Log.d("CaloricGOALPERSONAL", String.valueOf(caloricGoal));
                        pie.data(data);
                    });
            pie.title("Caloric Intake for Today");

            pie.labels().format("{%Value} ({%YPercentOfTotal}{decimals:1}%)");

            pie.labels().position("outside");
            pie.legend().itemsLayout(LegendLayout.HORIZONTAL).align(Align.CENTER);

            anyChartView.setChart(pie);
        });


        Button btnRecipe = findViewById(R.id.btnRecipe);
        Button btnInputMeal = findViewById(R.id.btnInputMeal);
        Button btnIngredient = findViewById(R.id.btnIngredient);
        Button btnPersonalInfo = findViewById(R.id.btnPersonalInfo);
        Button btnShoppingList = findViewById(R.id.btnShoppingList);
        ImageButton btnHome = findViewById(R.id.btnHome);

        btnInputMeal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(CaloricGoalGraphActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(CaloricGoalGraphActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(CaloricGoalGraphActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(CaloricGoalGraphActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(CaloricGoalGraphActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(CaloricGoalGraphActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

    }
}