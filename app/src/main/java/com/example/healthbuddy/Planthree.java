package com.example.healthbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Planthree extends AppCompatActivity {
    private LinearLayout exercisebtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_planthree);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.planthree), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        exercisebtn = findViewById(R.id.exercise_btn);

        exercisebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Planthree.this,Exercise.class);
                startActivity(intent);
                Toast.makeText(Planthree.this,"Workout Started",Toast.LENGTH_LONG).show();
            }
        });
    }
}