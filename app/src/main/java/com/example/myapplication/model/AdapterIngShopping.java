package com.example.myapplication.model;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.example.myapplication.R;

import java.util.ArrayList;

public class AdapterIngShopping extends ArrayAdapter<Ingredient> {

    private Context mContext;
    private int mResource;

    public AdapterIngShopping(@NonNull Context context, int resource,
                              @NonNull ArrayList<Ingredient> objects) {
        super(context, resource, objects);
        this.mResource = resource;
        this.mContext = context;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View view, @NonNull ViewGroup parent) {
        view = LayoutInflater.from(mContext).inflate(mResource, parent, false);

        TextView ingName = view.findViewById(R.id.textViewIngredientName);
        TextView quantity = view.findViewById(R.id.textViewQuantity);
        TextView cal = view.findViewById(R.id.textView3);
        TextView exp = view.findViewById(R.id.textView4);
        CheckBox checkBox = view.findViewById(R.id.checkBox);

        ingName.setText("Ingredient: " + getItem(position).getIngredientName());
        quantity.setText("Quantity: " + getItem(position).getQuantity());
        cal.setText("Calories Per Serving: " + getItem(position).getCalories());
        exp.setText("Expiration Date: " + getItem(position).getExpirationDate());

        checkBox.setChecked(false);

        for (Ingredient i : LoggedInUser.getInstance().getShoppingList().get().getValue()) {
            if (i.getIngredientName().equals(getItem(position).getIngredientName())) {
                view.setBackgroundColor(0xFF90EE90);
                checkBox.setChecked(true);
            }
        }

        return view;
    }
}
