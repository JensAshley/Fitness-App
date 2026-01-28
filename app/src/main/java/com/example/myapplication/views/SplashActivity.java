package com.example.myapplication.views;

import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;
//import com.example.myapplication.viewmodels.SplashViewModel;
import com.example.myapplication.R;

public class SplashActivity extends AppCompatActivity {
    //private SplashViewModel splashViewModel;
    private static int splashTime = 5000;

    private ImageView image;
    private TextView logo;
    private TextView slogan;
    private Animation topAnim;
    private Animation botAnim;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        //splashViewModel = new ViewModelProvider(this).get(SplashViewModel.class);
        image = findViewById(R.id.imageView);
        logo = findViewById(R.id.textView);
        slogan = findViewById(R.id.textView2);

        topAnim = AnimationUtils.loadAnimation(this, R.anim.top_splash_animation);
        botAnim = AnimationUtils.loadAnimation(this, R.anim.bottom_splash_animation);

        image.setAnimation(topAnim);
        logo.setAnimation(botAnim);
        slogan.setAnimation(botAnim);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent splash = new Intent(SplashActivity.this, LoginActivity.class);
                startActivity(splash);
                finish();
            }
        }, splashTime); // 5 seconds delay
    }
}
