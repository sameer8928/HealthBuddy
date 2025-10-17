package com.example.healthbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

public class Profile extends AppCompatActivity {

    private LinearLayout logoutbtn;
    private FirebaseAuth mAuth;
    private DatabaseReference usersRef;
    private TextView name,email,phonenumber,height,weight,bmi,bodytype;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profile), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        logoutbtn = findViewById(R.id.logout_btn);
        name = findViewById(R.id.dbname);
        email = findViewById(R.id.dbemail);
        phonenumber = findViewById(R.id.dbphone);
        height = findViewById(R.id.dbheight);
        weight = findViewById(R.id.dbweight);
        bmi = findViewById(R.id.dbbmi);
        bodytype = findViewById(R.id.dbbodytype);



        mAuth = FirebaseAuth.getInstance();
        FirebaseUser currentUser = mAuth.getCurrentUser();


        String uid = currentUser.getUid();

        usersRef = FirebaseDatabase.getInstance().getReference("Users").child(uid);

        usersRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String dbname = snapshot.child("Fullname").getValue().toString();
                    String dbBMI = snapshot.child("BMI").getValue().toString();
                    String dbBodyType = snapshot.child("Body Type").getValue().toString();
                    String dbPhone = snapshot.child("Contact").getValue().toString();
                    String dbHeight = snapshot.child("Height").getValue().toString();
                    String dbWeight = snapshot.child("Weight").getValue().toString();
                    String dbEmail = snapshot.child("Email").getValue().toString();
                    name.setText(dbname);
                    email.setText(dbEmail);
                    phonenumber.setText(dbPhone);
                    height.setText(dbHeight + " cm");
                    weight.setText(dbWeight + " kg");
                    bmi.setText(dbBMI);
                    bodytype.setText(dbBodyType);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                name.setText("Error: " + error.getMessage());
            }
        });

        logoutbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                Toast.makeText(Profile.this,  "Logout Successful", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Profile.this, Login.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });

    }
}