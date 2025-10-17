package com.example.healthbuddy;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class SplashScreen extends AppCompatActivity {
    private Handler mHandler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash_screen);
        ImageView imageView = findViewById(R.id.splashimage);

        Animation pump = AnimationUtils.loadAnimation(this, R.anim.splashanimation);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.splash), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        imageView.startAnimation(pump);


    }

    @Override
    protected void onStart() {
        super.onStart();

        if (FirebaseAuth.getInstance().getCurrentUser() == null) {
            SharedPreferences prefs = getSharedPreferences("onboarding", MODE_PRIVATE);
            boolean finished = prefs.getBoolean("finished", false);
            mHandler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    if (finished) {


                        Intent intent = new Intent(SplashScreen.this, MainScreen.class);
                        startActivity(intent);
                    }
                    else {
                        Intent intent = new Intent(SplashScreen.this, Onboarding.class);
                        startActivity(intent);

                    }

                }
            }, 2000 );
        }
        else
        {

            Intent intent = new Intent(this, Dashboard.class);
            startActivity(intent);
            finish();
        }
    }
}