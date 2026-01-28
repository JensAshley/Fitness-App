package com.example.myapplication.viewmodels;

import android.os.Build;

import androidx.annotation.RequiresApi;
import androidx.lifecycle.ViewModel;


import com.example.myapplication.views.PersonalInfo;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.time.Instant;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;

public class PersonalInfoViewModel extends ViewModel {

    @RequiresApi(api = Build.VERSION_CODES.O)
    public void info(String username, String height, String weight,
                     String birthdate, String gender, PersonalInfo personalInfo) {

        double h = 0;
        double w = 0;
        String g = " ";
        long bd = System.currentTimeMillis();


        //parse
        if (height == null) { //editText.getText() never returns a null value.
            personalInfo.getHeightEditText().setError("Height cannot be null");
            return;
        } else if (height.contains(" ")) {
            personalInfo.getHeightEditText().setError("Height cannot contain whitespace.");
            return;
        } else if (height.isEmpty()) {
            personalInfo.getHeightEditText().setError("Height cannot be empty.");
            return;
        } else if (!height.matches("\\d+")) {   //checks to see if height has letters
            personalInfo.getHeightEditText().setError("Height cannot contain letters or decimals.");
            return;
        }

        h = Double.parseDouble(height);

        if (weight == null) { //editText.getText() never returns a null value.
            personalInfo.getWeightEditText().setError("Weight cannot be null");
            return;
        } else if (weight.contains(" ")) {
            personalInfo.getWeightEditText().setError("Weight cannot contain whitespace.");
            return;
        } else if (weight.isEmpty()) {
            personalInfo.getWeightEditText().setError("Weight cannot be empty.");
            return;
        } else if (!weight.matches("\\d+")) {   //checks to see if height has letters
            personalInfo.getWeightEditText()
                    .setError("Weight cannot contain letters or decimals.");
            return;
        }

        w = Double.parseDouble(weight);

        if (!(gender.equals("male") || gender.equals("female"))) {
            personalInfo.getGenderEditText()
                    .setError("Gender has to be either 'male' or 'female'.");
            return;
        }

        g = gender;

        DateTimeFormatter df = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        try {
            LocalDate birthday = LocalDate.parse(birthdate, df);
            bd = birthday.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
        } catch (DateTimeParseException e) {
            personalInfo.getBirthdayEditText().setError(
                    "Invalid format. Please enter in MM/DD/YYYY format.");
            return;
        }

        LocalDate today = LocalDate.now();
        LocalDate birthdates = Instant.ofEpochMilli(bd)
                .atZone(ZoneId.systemDefault()).toLocalDate();
        int age = Period.between(birthdates, today).getYears();
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference userDatabase = database.getReference().child("users");

        HashMap hashMap = new HashMap();
        hashMap.put("weight", w);
        hashMap.put("height", h);
        hashMap.put("gender", g);
        hashMap.put("birthday", bd);
        hashMap.put("age", age);

        userDatabase.child(username).updateChildren(hashMap);


    }

}