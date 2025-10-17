package com.example.healthbuddy;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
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
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;

public class Login extends AppCompatActivity {

    boolean isVisible = false;
    private AlertDialog loadingDialog;

    private TextView registertext,forgotpasswordtext;
    private LinearLayout LoginButton;
    private FirebaseAuth mAuth;
    private EditText UserEmail,UserPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        UserPassword = findViewById(R.id.usrpassword);
        UserEmail = findViewById(R.id.usremail);

        forgotpasswordtext=findViewById(R.id.textforgotpwd);
        registertext=findViewById(R.id.regtext);
        LoginButton=findViewById(R.id.login_btn);

        mAuth = FirebaseAuth.getInstance();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        LoginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                LoginUser();
            }
        });

        registertext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Login.this,Signup.class);
                startActivity(intent);
                Toast.makeText(Login.this,"You are about to register",Toast.LENGTH_LONG).show();
            }
        });

        forgotpasswordtext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Login.this,ForgotPassword.class);
                startActivity(intent);
                Toast.makeText(Login.this,"Lets Recover your account",Toast.LENGTH_LONG).show();
            }
        });




        UserPassword.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    int drawableEnd = 2; // Right drawable index

                    Drawable[] drawables = UserPassword.getCompoundDrawables();
                    Drawable drawableEndIcon = drawables[drawableEnd];

                    if (drawableEndIcon != null && event.getRawX() >= (UserPassword.getRight() - drawableEndIcon.getBounds().width())) {
                        isVisible = !isVisible;

                        // Preserve left drawable
                        Drawable drawableLeft = drawables[0];

                        if (isVisible) {
                            UserPassword.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                            UserPassword.setCompoundDrawablesWithIntrinsicBounds(drawableLeft, null,
                                    getResources().getDrawable(R.drawable.show_pass), null);
                        } else {
                            UserPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                            UserPassword.setCompoundDrawablesWithIntrinsicBounds(drawableLeft, null,
                                    getResources().getDrawable(R.drawable.hide_pass), null);
                        }

                        UserPassword.setSelection(UserPassword.getText().length());
                        return true;
                    }
                }

                return false;
            }
        });


    }

    private void showLoadingDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Login.this);
        builder.setCancelable(false); // Prevent dismissing by tapping outside

        // Create a ProgressBar programmatically
        ProgressBar progressBar = new ProgressBar(Login.this);
        progressBar.setIndeterminate(true);
        progressBar.setPadding(30, 30, 30, 30);

        // Center the ProgressBar in a FrameLayout
        FrameLayout container = new FrameLayout(Login.this);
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
    private void LoginUser() {

        String email = UserEmail.getText().toString().trim();
        String password = UserPassword.getText().toString().trim();

        // --- Input Validation (Excellent, keep this) ---
        if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Email is required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Enter a valid email", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            Toast.makeText(this, "Password is required", Toast.LENGTH_SHORT).show();
            return;
        }

        showLoadingDialog();
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(Login.this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        dismissLoadingDialog();
                        if (task.isSuccessful()) {
                            // Login successful
                            Toast.makeText(Login.this, "Login Successful 🎉", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(Login.this, Dashboard.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                            startActivity(intent);
                            finish();
                        } else {
                            // Login failed - Use stable error codes
                            String msg = task.getException().getMessage();

                            if (msg.equals("There is no user record corresponding to this identifier. The user may have been deleted.")){
                                Toast.makeText(Login.this, "No user Found", Toast.LENGTH_LONG).show();

                            }


                            else if (msg.equals("The password is invalid or the user does not have a password.")){
                                Toast.makeText(Login.this, "Invalid Email or Password", Toast.LENGTH_LONG).show();
                            }

                            else {
                                Toast.makeText(Login.this, "Incorrect email or password", Toast.LENGTH_LONG).show();

                            }

                        }
                    }
                });
    }



}