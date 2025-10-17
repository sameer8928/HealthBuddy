package com.example.healthbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainscreen), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LinearLayout loginbtn = findViewById(R.id.login_btn);
        LinearLayout signbtn = findViewById(R.id.signup_btn);


        loginbtn.setOnClickListener(v -> {
            Toast.makeText(getApplicationContext(), "Login Page", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainScreen.this, Login.class);
            startActivity(intent);
        });

        signbtn.setOnClickListener(v -> {
            Toast.makeText(getApplicationContext(), "Sign Up Page", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainScreen.this, Signup.class);
            startActivity(intent);
        });

    }


}