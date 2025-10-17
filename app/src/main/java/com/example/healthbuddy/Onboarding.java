package com.example.healthbuddy;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class Onboarding extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button btnNext;
    private OnboardingAdapter onboardingAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_onboarding);

        viewPager = findViewById(R.id.viewPager);
        btnNext = findViewById(R.id.btnNext);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.onboarding), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupOnboardingItems();
        btnNext.setOnClickListener(v -> {
            if (viewPager.getCurrentItem() + 1 < onboardingAdapter.getItemCount()) {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            }
            else {

                getSharedPreferences("onboarding", MODE_PRIVATE)
                        .edit()
                        .putBoolean("finished", true)
                        .apply();
                // Last page -> move to MainActivity
                startActivity(new Intent(Onboarding.this, MainScreen.class));
                finish();
            }
        });

    }

    private void setupOnboardingItems() {
        List<OnboardingItem> items = new ArrayList<>();
        items.add(new OnboardingItem(R.drawable.excercises, "Exercise plans for better health improvement and boosting diet effectiveness!"));
        items.add(new OnboardingItem(R.drawable.diets, "Customized diet plan for each category from transforming as fat to fit or lean to fit!"));
        items.add(new OnboardingItem(R.drawable.dieticians, "Qualified Dietitians on the platform ready to guide using different mediums required!"));

        onboardingAdapter = new OnboardingAdapter(items);
        viewPager.setAdapter(onboardingAdapter);
    }
}