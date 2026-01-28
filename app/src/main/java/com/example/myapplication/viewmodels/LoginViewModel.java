package com.example.myapplication.viewmodels;

import android.content.Intent;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;

import com.example.myapplication.model.User;
import com.example.myapplication.views.HomeActivity;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.example.myapplication.views.LoginActivity;
import com.example.myapplication.model.LoggedInUser;

public class LoginViewModel extends ViewModel {
    public void login(String username, String password, LoginActivity loginActivity) {
        //parse
        if (username == null) { //editText.getText() never returns a null value.
            loginActivity.getUsernameEditText().setError("Username cannot be null");
            return;
        } else if (username.contains(" ")) {
            loginActivity.getUsernameEditText().setError("Username cannot contain whitespace.");
            return;
        } else if (username.isEmpty()) {
            loginActivity.getUsernameEditText().setError("Username cannot be empty.");
            return;
        }

        if (password == null) { //editText.getText() never returns a null value.
            loginActivity.getPasswordEditText().setError("Password cannot be null");
            return;
        } else if (password.contains(" ")) {
            loginActivity.getPasswordEditText().setError("Password cannot contain whitespace.");
            return;
        } else if (password.isEmpty()) {
            loginActivity.getPasswordEditText().setError("Password cannot be empty.");
            return;
        }

        //firedb
        DatabaseReference userDatabase = FirebaseDatabase.getInstance().getReference("users");

        userDatabase.child(username).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String storedPassword = snapshot.child("password").getValue(String.class);
                    if (storedPassword != null && storedPassword.equals(password)) {
                        Intent login = new Intent(loginActivity, HomeActivity.class);
                        login.putExtra("username", username); //deprecated if this works
                        LoggedInUser.getInstance().setUser(new User(username, password));
                        LoggedInUser.getInstance().fetchAll(username);
                        loginActivity.startActivity(login);
                    } else {
                        Toast.makeText(loginActivity, "Invalid password.",
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(loginActivity, "User not found.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(loginActivity, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}