package com.example.healthbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class BMICalculator extends AppCompatActivity {
    private Handler mHandler = new Handler();
    private EditText usrheight,usrweight;
    private LinearLayout calculatebmibtn;
    private TextView textbmi;

    FirebaseAuth mAuth;
    DatabaseReference databaseRef;
    String currentUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bmicalculator);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bmical), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        usrheight=(EditText)findViewById(R.id.height);
        usrweight=(EditText)findViewById(R.id.weight);
        textbmi=(TextView)findViewById(R.id.bmiresult);
        calculatebmibtn=(LinearLayout) findViewById(R.id.bmibtn);

        mAuth = FirebaseAuth.getInstance();
        currentUserId = mAuth.getCurrentUser().getUid();
        databaseRef = FirebaseDatabase.getInstance().getReference().child("Users").child(currentUserId);
        databaseRef.keepSynced(true);

        calculatebmibtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final String weight = usrweight.getText().toString().trim();
                final String height = usrheight.getText().toString().trim();

                // ✅ Check if any field is empty first
                if (weight.isEmpty() || height.isEmpty()) {
                    Toast.makeText(BMICalculator.this, "Height or Weight cannot be empty", Toast.LENGTH_SHORT).show();
                    return; // stop execution here
                }

                try {
                    float weightValue = Float.parseFloat(weight);
                    float heightValue = Float.parseFloat(height) / 100; // convert cm to m

                    float bmiValue = weightValue / (heightValue * heightValue);
                    String BMIresult;

                    if (bmiValue < 16) {
                        BMIresult = "Severely Underweight";
                        PlanOne();
                    } else if (bmiValue < 18.5) {
                        BMIresult = "Underweight";
                        PlanTwo();
                    } else if (bmiValue <= 24.9) {
                        BMIresult = "Normal Weight";
                        PlanThree();
                    } else if (bmiValue <= 29.9) {
                        BMIresult = "Overweight";
                        PlanFour();
                    } else {
                        BMIresult = "Obese";
                        PlanFive();
                    }

                    String calculation = String.format("%.2f - %s", bmiValue, BMIresult);
                    textbmi.setText(calculation);



                    HashMap<String, Object> userupdates = new HashMap();
                    userupdates.put("BMI",bmiValue);
                    userupdates.put("Body Type",BMIresult);
                    userupdates.put("Height",height);
                    userupdates.put("Weight",weight);
                    databaseRef.updateChildren(userupdates);
                    databaseRef.updateChildren(userupdates).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful())
                            {
                                Toast.makeText(BMICalculator.this, "Data Updated", Toast.LENGTH_SHORT).show();
                            }
                            else
                            {
                                String msg = task.getException().toString();
                                Toast.makeText(BMICalculator.this, "Error:" + msg, Toast.LENGTH_SHORT).show();
                            }
                        }
                    });



                } catch (NumberFormatException e) {
                    Toast.makeText(BMICalculator.this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private void PlanFive() {
        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent=new Intent(BMICalculator.this,Planfive.class);
                startActivity(intent);
            }
        }, 2000 );


        Toast.makeText(this,"Obesity please follow the plan suggested",Toast.LENGTH_LONG).show();
    }

    private void PlanFour() {

        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent=new Intent(BMICalculator.this,Planfour.class);
                startActivity(intent);
            }
        }, 2000 );


        Toast.makeText(this,"Loose some weight please follow the plan suggested",Toast.LENGTH_LONG).show();
    }

    private void PlanThree() {
        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent=new Intent(BMICalculator.this,Planthree.class);
                startActivity(intent);
            }
        }, 2000 );


        Toast.makeText(this,"Fit please follow the plan suggested",Toast.LENGTH_LONG).show();
    }

    private void PlanTwo() {

        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent=new Intent(BMICalculator.this,Plantwo.class);
                startActivity(intent);
            }
        }, 2000 );

        Toast.makeText(this,"Need more weight please follow the plan suggested",Toast.LENGTH_LONG).show();
    }

    private void PlanOne() {

        mHandler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent=new Intent(BMICalculator.this,Planone.class);
                startActivity(intent);
            }
        }, 2000 );
        Toast.makeText(this,"Weight too low please follow the plan suggested",Toast.LENGTH_LONG).show();

    }
}