package com.example.healthbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class NutritionChart extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_nutrition_chart);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.nutritionchart), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialCardView proteinCard = findViewById(R.id.proteinCard);
        MaterialCardView carbsCard = findViewById(R.id.carbsCard);
        MaterialCardView fatsCard = findViewById(R.id.fatsCard);
        MaterialCardView vitaminsCard = findViewById(R.id.vitaminsCard);
        MaterialCardView mineralsCard = findViewById(R.id.mineralsCard);
        MaterialCardView antioxidantsCard = findViewById(R.id.antioxidantsCard);
        MaterialCardView fiberCard = findViewById(R.id.fiberCard);
        MaterialCardView calciumCard = findViewById(R.id.calciumCard);
        MaterialCardView ironCard = findViewById(R.id.ironCard);
        MaterialCardView vitaminDCard = findViewById(R.id.vitaminDCard);
        MaterialCardView vitaminCCard = findViewById(R.id.vitaminCCard);
        MaterialCardView omega3Card = findViewById(R.id.omega3Card);


        proteinCard.setOnClickListener(v -> openProteinDetail());
        carbsCard.setOnClickListener(v -> openCarbsDetail());
        fatsCard.setOnClickListener(v -> openFatsDetail());
        vitaminsCard.setOnClickListener(v -> openVitaminsDetail());
        mineralsCard.setOnClickListener(v -> openMineralsDetail());
        antioxidantsCard.setOnClickListener(v -> openAntioxidantsDetail());
        fiberCard.setOnClickListener(v -> openFiberDetail());
        calciumCard.setOnClickListener(v -> openCalciumDetail());
        ironCard.setOnClickListener(v -> openIronDetail());
        vitaminDCard.setOnClickListener(v -> openVitaminDDetail());
        vitaminCCard.setOnClickListener(v -> openVitaminCDetail());
        omega3Card.setOnClickListener(v -> openOmega3Detail());
    }

    private void openOmega3Detail() {
        Toast.makeText(this,"Omega 3",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Omega3.class);
        startActivity(intent);
    }

    private void openVitaminCDetail() {
        Toast.makeText(this,"Vitamin C",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Vitaminc.class);
        startActivity(intent);
    }

    private void openVitaminDDetail() {
        Toast.makeText(this,"Vitamin D",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Vitamind.class);
        startActivity(intent);
    }

    private void openIronDetail() {
        Toast.makeText(this,"Iron",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Iron.class);
        startActivity(intent);
    }

    private void openCalciumDetail() {
        Toast.makeText(this,"Calcium",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Calcium.class);
        startActivity(intent);
        
    }

    private void openFiberDetail() {
        Toast.makeText(this,"Fibre",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Fibre.class);
        startActivity(intent);
    }

    private void openAntioxidantsDetail() {
        Toast.makeText(this,"Antioxidants",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Antioxidants.class);
        startActivity(intent);
        
    }

    private void openMineralsDetail() {
     Toast.makeText(this,"Minerals",Toast.LENGTH_LONG).show();
     Intent intent=new Intent(NutritionChart.this,Minerals.class);
     startActivity(intent);

    }

    private void openVitaminsDetail() {
        Toast.makeText(this,"Vitamins",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Vitamins.class);
        startActivity(intent);
    }

    private void openFatsDetail() {
    Toast.makeText(this,"Fats",Toast.LENGTH_LONG).show();
    Intent intent=new Intent(NutritionChart.this,Fats.class);
    startActivity(intent);
    }

    private void openCarbsDetail() {
        Toast.makeText(this,"Carbs",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Carbs.class);
        startActivity(intent);
    }

    private void openProteinDetail() {
        Toast.makeText(this,"Protein",Toast.LENGTH_LONG).show();
        Intent intent=new Intent(NutritionChart.this,Protein.class);
        startActivity(intent);
    }
}