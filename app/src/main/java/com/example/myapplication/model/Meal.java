package com.example.myapplication.model;

public class Meal {
    private String name;
    private int calories;

    public Meal() {
        this.name = "none";
        this.calories = 0;
    }

    public Meal(String name, int calories) {
        this.name = name;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }
}
