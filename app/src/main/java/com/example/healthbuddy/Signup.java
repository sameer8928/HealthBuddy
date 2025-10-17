package com.example.healthbuddy;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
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
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class Signup extends AppCompatActivity {

    private AlertDialog loadingDialog;
    boolean isVisible = false;
    private TextView logintext;

    private FirebaseAuth mAuth;
    private DatabaseReference reference;

    private EditText registername,registeremail,registerpass,registerphone;
    private LinearLayout signupbtn;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        mAuth = FirebaseAuth.getInstance();

        registerpass = findViewById(R.id.regpassword);
        registername = findViewById(R.id.regname);
        registeremail = findViewById(R.id.regemail);
        registerphone = findViewById(R.id.regcontact);


        signupbtn = findViewById(R.id.signup_btn);

        signupbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                userregistration();
            }
        });
        logintext=findViewById(R.id.logintext);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.signup), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        logintext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(Signup.this,Login.class);
                startActivity(intent);
                finish();
                Toast.makeText(Signup.this,"You are about to Login",Toast.LENGTH_LONG).show();
            }
        });


        registerpass.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    int drawableEnd = 2; // Right drawable index

                    Drawable[] drawables = registerpass.getCompoundDrawables();
                    Drawable drawableEndIcon = drawables[drawableEnd];

                    if (drawableEndIcon != null && event.getRawX() >= (registerpass.getRight() - drawableEndIcon.getBounds().width())) {
                        isVisible = !isVisible;

                        // Preserve left drawable
                        Drawable drawableLeft = drawables[0];

                        if (isVisible) {
                            registerpass.setInputType(InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                            registerpass.setCompoundDrawablesWithIntrinsicBounds(drawableLeft, null,
                                    getResources().getDrawable(R.drawable.show_pass), null);
                        } else {
                            registerpass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                            registerpass.setCompoundDrawablesWithIntrinsicBounds(drawableLeft, null,
                                    getResources().getDrawable(R.drawable.hide_pass), null);
                        }

                        registerpass.setSelection(registerpass.getText().length());
                        return true;
                    }
                }

                return false;
            }
        });

    }

    private void showLoadingDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(Signup.this);
        builder.setCancelable(false); // Prevent dismissing by tapping outside

        // Create a ProgressBar programmatically
        ProgressBar progressBar = new ProgressBar(Signup.this);
        progressBar.setIndeterminate(true);
        progressBar.setPadding(30, 30, 30, 30);

        // Center the ProgressBar in a FrameLayout
        FrameLayout container = new FrameLayout(Signup.this);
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
    private void userregistration() {
        final String bmi="BMI";
        final String name = registername.getText().toString();
        final String email = registeremail.getText().toString();
        final String password = registerpass.getText().toString();
        final String phone=registerphone.getText().toString();

        if (TextUtils.isEmpty(name)) {
            Toast.makeText(this, "Name is Mandatory...", Toast.LENGTH_SHORT).show();
        } else if (TextUtils.isEmpty(email)) {
            Toast.makeText(this, "E-mail is empty...", Toast.LENGTH_SHORT).show();
        } else if(!Patterns.EMAIL_ADDRESS.matcher(email).matches())
        {
            Toast.makeText(Signup.this, "Invalid E-mail", Toast.LENGTH_SHORT).show();
        }
        if (TextUtils.isEmpty(phone)) {
            Toast.makeText(this, "Phone number is empty...", Toast.LENGTH_SHORT).show();
        } else if (phone.length() != 10) {
            Toast.makeText(this, "Phone number must be 10 digits...", Toast.LENGTH_SHORT).show();
        } else if (TextUtils.isEmpty(password) || password.length() < 6) {
            Toast.makeText(this, "Password should not be empty and greater than 6 characters", Toast.LENGTH_SHORT).show();
        }
        else
        {
            showLoadingDialog();
            mAuth.createUserWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if(task.isSuccessful())
                    {
                        FirebaseUser firebaseUser = mAuth.getCurrentUser();
                        String ClientID = firebaseUser.getUid();

                        reference = FirebaseDatabase.getInstance().getReference("Users").child(ClientID);

                        HashMap<String, String> ClientMap = new HashMap();
                        ClientMap.put("Fullname", name);
                        ClientMap.put("Email",email);
                        ClientMap.put("Contact",phone);
                        ClientMap.put("BMI",bmi);
                        ClientMap.put("Height","Height");
                        ClientMap.put("Weight","Weight");
                        ClientMap.put("Body Type","Body Type");


                        reference.setValue(ClientMap).addOnCompleteListener(new OnCompleteListener<Void>()
                        {
                            @Override
                            public void onComplete(@NonNull Task<Void> task)
                            {
                                dismissLoadingDialog();
                                if (task.isSuccessful())
                                {
                                    Intent DashMainIntent = new Intent(Signup.this,Dashboard.class);
                                    DashMainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK | Intent.FLAG_ACTIVITY_NEW_TASK);
                                    startActivity(DashMainIntent);
                                    finish();
                                }
                                else {
                                    Toast.makeText(Signup.this, "Failed to save user data", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });

                        Toast.makeText(Signup.this, "Account Created Successfully...", Toast.LENGTH_SHORT).show();
                    }
                    else
                    {
                        dismissLoadingDialog();
                        String message = task.getException().getMessage();
                        Toast.makeText(Signup.this, "Error Occurred ;" + message, Toast.LENGTH_SHORT).show();
                    }
                }
            });

        }

    }



}