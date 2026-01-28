package com.example.myapplication.viewmodels;

import android.content.Intent;
import android.widget.Toast;

import androidx.lifecycle.ViewModel;

import com.example.myapplication.views.LoginActivity;
import com.example.myapplication.views.SignUpActivity;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.example.myapplication.model.User;


public class SignUpViewModel extends ViewModel {

    public void register(String username, String password, SignUpActivity signupActivity) {
        //parse
        if (username == null) { //editText.getText() never returns a null value.
            signupActivity.getUsernameEditText().setError("Username cannot be null");
            return;
        } else if (username.contains(" ")) {
            signupActivity.getUsernameEditText().setError("Username cannot contain whitespace.");
            return;
        } else if (username.isEmpty()) {
            signupActivity.getUsernameEditText().setError("Username cannot be empty.");
            return;
        }

        if (password == null) { //editText.getText() never returns a null value.
            signupActivity.getPasswordEditText().setError("Password cannot be null");
            return;
        } else if (password.contains(" ")) {
            signupActivity.getPasswordEditText().setError("Password cannot contain whitespace.");
            return;
        } else if (password.isEmpty()) {
            signupActivity.getPasswordEditText().setError("Password cannot be empty.");
            return;
        }

        //firedb
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference userDatabase = database.getReference("users");

        User user = new User(username, password);
        userDatabase.child(username).setValue(user);

        Toast.makeText(signupActivity, "SignUp Successful", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(signupActivity, LoginActivity.class);
        signupActivity.startActivity(intent);
    }
}
