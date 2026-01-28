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
import com.anychart.charts.Cartesian;
import com.anychart.enums.Anchor;
import com.anychart.enums.MarkerType;
import com.anychart.enums.TooltipPositionMode;
import com.anychart.graphics.vector.Stroke;
import com.example.myapplication.R;
import com.example.myapplication.viewmodels.MonthlyCaloriesGraphViewModel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MonthlyCaloriesGraphActivity extends AppCompatActivity {

    private String username;
    private MonthlyCaloriesGraphViewModel monthlyCaloriesGraphViewModel;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_monthlycaloriesgraph);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            username = extras.getString("username");
        }

        monthlyCaloriesGraphViewModel = new
                ViewModelProvider(MonthlyCaloriesGraphActivity.this).
                get(MonthlyCaloriesGraphViewModel.class);


        AnyChartView anyChartView = findViewById(R.id.anyChartMonthlyCaloriesGraph);




        monthlyCaloriesGraphViewModel.getMonthlyCaloricData(username).observe(this, dataEntries -> {
            Log.d("monthly activity", "inside");
            Cartesian cartesian = AnyChart.line();
            cartesian.animation(true);
            cartesian.padding(10d, 20d, 5d, 20d);

            cartesian.crosshair().enabled(true);
            cartesian.crosshair()
                    .yLabel(true)
                    .yStroke((Stroke) null, null, null, (String) null, (String) null);

            cartesian.tooltip().positionMode(TooltipPositionMode.POINT);

            String today = LocalDate.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));
            today = today.substring(1, 2);
            String[] monthNames = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
            };


            cartesian.title("Daily Caloric Intake Over This Month ("
                    + monthNames[Integer.parseInt(today) - 1] + ")");

            cartesian.yAxis(0).title("Calories Consumed");
            cartesian.xAxis(0).title("Days");

            List<DataEntry> seriesData = new ArrayList<>();
            for (ValueDataEntry aDataEntry : dataEntries) {
                seriesData.add(aDataEntry);
            }
            com.anychart.core.cartesian.series.Line series = cartesian.line(seriesData);
            series.name("Your Intake");
            series.hovered().markers().enabled(true);
            series.hovered().markers()
                    .type(MarkerType.CIRCLE)
                    .size(4d);
            series.tooltip()
                    .position("right")
                    .anchor(Anchor.LEFT_CENTER)
                    .offsetX(5d)
                    .offsetY(5d);

            cartesian.legend().enabled(true);
            cartesian.legend().fontSize(13d);
            cartesian.legend().padding(0d, 0d, 10d, 0d);

            anyChartView.setChart(cartesian);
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
                        Intent(MonthlyCaloriesGraphActivity.this, InputMealActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnRecipe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(MonthlyCaloriesGraphActivity.this, RecipeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnShoppingList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(MonthlyCaloriesGraphActivity.this, ShoppingListActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnIngredient.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(MonthlyCaloriesGraphActivity.this, IngredientsActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(MonthlyCaloriesGraphActivity.this, HomeActivity.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

        btnPersonalInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent toInputMeal = new
                        Intent(MonthlyCaloriesGraphActivity.this, PersonalInfo.class);
                toInputMeal.putExtra("username", username);
                startActivity(toInputMeal);
            }
        });

    }
}