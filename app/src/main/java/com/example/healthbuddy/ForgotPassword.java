package com.example.healthbuddy;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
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
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

import java.util.List;

public class ForgotPassword extends AppCompatActivity {

    private LinearLayout forgotpass;
    private AlertDialog loadingDialog;
    private EditText forgotpass_email;

    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_forgot_password);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.forgotpass), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        forgotpass = findViewById(R.id.forgot_btn);
        forgotpass_email = findViewById(R.id.forgotusremail);
        mAuth = FirebaseAuth.getInstance();
        
        forgotpass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendPasswordReset();
            }
        });



    }

    private void showLoadingDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(ForgotPassword.this);
        builder.setCancelable(false); // Prevent dismissing by tapping outside

        // Create a ProgressBar programmatically
        ProgressBar progressBar = new ProgressBar(ForgotPassword.this);
        progressBar.setIndeterminate(true);
        progressBar.setPadding(30, 30, 30, 30);

        // Center the ProgressBar in a FrameLayout
        FrameLayout container = new FrameLayout(ForgotPassword.this);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        );
        params.gravity = Gravity.CENTER;
        container.addView(progressBar, params);

        builder.setView(container);

        loadingDialog = builder.create();
        loadingDialog.show();
    }
    private void dismissLoadingDialog() {
        if (loadingDialog != null && loadingDialog.isShowing()) {
            loadingDialog.dismiss();
        }
    }

    private void sendPasswordReset() {
        String email = forgotpass_email.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Email is required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Enter a valid email", Toast.LENGTH_SHORT).show();
            return;
        }

        showLoadingDialog();

        // Check if email is registered before sending reset email
        mAuth.sendPasswordResetEmail(email).addOnCompleteListener(resetTask -> {
            dismissLoadingDialog(); // Use dismissLoadingDialog() for consistency
            if (resetTask.isSuccessful()) {
                Toast.makeText(this,
                        "Password reset link sent. Check your email.",
                        Toast.LENGTH_LONG).show();
            } else {
                // Look closely at this error message! It will tell you the real problem.
                Toast.makeText(this,
                        "Failed to send reset email: " + resetTask.getException().getMessage(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}