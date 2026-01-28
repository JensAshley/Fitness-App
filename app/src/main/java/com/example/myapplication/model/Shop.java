package com.example.myapplication.model;

public class Shop {

    private String name;

    private int quantity;

    private int calories;

    private String expDate;

    private int size;

    private int amount;


    public Shop(String name, int quantity, int calories, String expDate, int size, int amount) {
        this.name = name;
        this.quantity = quantity;
        this.calories = calories;
        this.expDate = expDate;
        this.size = size;
        this.amount = amount;
    }

    public Shop() {
        this.name = "rice";
        this.quantity = 2;
        this.calories = 5;
        this.expDate = "4/12/2026";
        this.size = 5;
        this.amount = 10;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public void setExpDate(String expDate) {
        this.expDate = expDate;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getCalories() {
        return calories;
    }

    public String getExpDate() {
        return expDate;
    }

    public int getSize() {
        return size;
    }
}
