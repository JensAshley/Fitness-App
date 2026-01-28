package com.example.myapplication.model;

public interface Database {
    void fetch(String username); //fetch from firebase, update model
    void add(String username, Object object); //add to firebase, call fetch
    Object get(); //get from model, return list
}
