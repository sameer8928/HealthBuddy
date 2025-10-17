package com.example.healthbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Dashboard extends AppCompatActivity {

    private LinearLayout BMIButton,dieticianButton, nutritiontButton;
    private TextView name;
    private ImageView ProfileButton;


    private FirebaseAuth mAuth;
    private DatabaseReference usersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.dashboard), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        BMIButton = findViewById(R.id.bmi_btn);
        ProfileButton = findViewById(R.id.profile_btn);
        name = findViewById(R.id.name);
        dieticianButton = findViewById(R.id.connectdietician_btn);
        nutritiontButton = findViewById(R.id.nutrition_btn);

        nutritiontButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Dashboard.this,NutritionChart.class);
                startActivity(intent);
                Toast.makeText(Dashboard.this,"Nutrition Chart",Toast.LENGTH_LONG).show();

            }
        });


        mAuth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = mAuth.getCurrentUser();


        String uid = currentUser.getUid();

        usersRef = FirebaseDatabase.getInstance().getReference("Users").child(uid);


        dieticianButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Dashboard.this,Dieticians.class);
                startActivity(intent);
                Toast.makeText(Dashboard.this,"Dieticians",Toast.LENGTH_LONG).show();

            }
        });

        usersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String dbname = snapshot.child("Fullname").getValue(String.class);
                    name.setText(dbname);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                name.setText("Error: " + error.getMessage());
            }
        });


        ProfileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Dashboard.this,Profile.class);
                startActivity(intent);
                Toast.makeText(Dashboard.this,"Profile",Toast.LENGTH_LONG).show();
            }
        });

        BMIButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Dashboard.this,BMICalculator.class);
                startActivity(intent);
                Toast.makeText(Dashboard.this,"Calculate BMI",Toast.LENGTH_LONG).show();
            }
        });
    }
}