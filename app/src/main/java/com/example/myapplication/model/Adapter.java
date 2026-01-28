package com.example.myapplication.model;

import android.view.LayoutInflater;
import android.widget.ArrayAdapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.myapplication.R;

import java.util.ArrayList;


public class Adapter extends ArrayAdapter<Recipe> {

    private ArrayList<Recipe> recipes;
    private Context mContext;
    private int mResource;

    public Adapter(@NonNull Context context, int resource, @NonNull ArrayList<Recipe> recipes) {
        super(context, resource, recipes);
        this.mResource = resource;
        this.mContext = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View view, @NonNull ViewGroup parent) {
        view = LayoutInflater.from(mContext).inflate(mResource, parent, false);

        TextView textView = view.findViewById(R.id.textViewRecipeName);

        textView.setText("Recipe: " + getItem(position).getName());

        TextView status = view.findViewById(R.id.textViewEnoughIng);

        status.setText("Enough Ingredients: " + getItem(position).getEnough());

        return view;
    }
}
