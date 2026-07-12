package com.example.cafra;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {


    private ImageButton btnEyePassword;

    private EditText etEmail;
    private EditText etPassword;

    private Button btnLogin;
    private Button btnGoogle;

    private TextView txtSignup;
    private TextView txtForgot;
    private FirebaseAuth mAuth;

    private boolean passwordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        mAuth = FirebaseAuth.getInstance();

        // ==========================
        // Initialize Views
        // ==========================


        btnEyePassword = findViewById(R.id.btnEyePassword);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        btnLogin = findViewById(R.id.btnLogin);
        btnGoogle = findViewById(R.id.btnGoogle);

        txtSignup = findViewById(R.id.txtSignup);
        txtForgot = findViewById(R.id.txtForgot);

        // ==========================
        // Real Time Email Validation
        // ==========================

        etEmail.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String email = s.toString().trim();

                if (!email.isEmpty() &&
                        !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                    etEmail.setError("Invalid email format");

                } else {

                    etEmail.setError(null);

                }

            }

            @Override
            public void afterTextChanged(Editable s) {
            }

        });

        // ==========================
        // Real Time Password Validation
        // ==========================

        etPassword.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String password = s.toString();

                if (!password.isEmpty() && password.length() < 8) {

                    etPassword.setError("Minimum 6 characters");

                } else {

                    etPassword.setError(null);

                }

            }

            @Override
            public void afterTextChanged(Editable s) {
            }



        });

        // ==========================
        // Navigation
        // ==========================



        txtSignup.setOnClickListener(v -> {

            Intent intent = new Intent(
                    LoginActivity.this,
                    SignupActivity.class);

            startActivity(intent);

        });

        // ==========================
        // Forgot Password (UI)
        // ==========================

        txtForgot.setOnClickListener(v -> {

            EditText resetEmail = new EditText(LoginActivity.this);
            resetEmail.setHint("Enter your registered email");

            new AlertDialog.Builder(LoginActivity.this)
                    .setTitle("Reset Password")
                    .setMessage("Please enter your registered email address.")
                    .setView(resetEmail)

                    .setPositiveButton("Send", (dialog, which) -> {

                        String email = resetEmail.getText().toString().trim();

                        if (email.isEmpty()) {

                            Toast.makeText(
                                    LoginActivity.this,
                                    "Please enter your email.",
                                    Toast.LENGTH_SHORT
                            ).show();

                            return;
                        }

                        mAuth.sendPasswordResetEmail(email)
                                .addOnSuccessListener(unused ->

                                        Toast.makeText(
                                                LoginActivity.this,
                                                "Password reset link has been sent to your email.",
                                                Toast.LENGTH_LONG
                                        ).show()

                                )

                                .addOnFailureListener(e ->

                                        Toast.makeText(
                                                LoginActivity.this,
                                                e.getMessage(),
                                                Toast.LENGTH_LONG
                                        ).show()

                                );

                    })

                    .setNegativeButton("Cancel", null)
                    .show();

        });
        // ==========================
        // Google Login (UI)
        // ==========================

        btnGoogle.setOnClickListener(v -> {

            Toast.makeText(
                    LoginActivity.this,
                    "Google Sign-In will be added with Firebase.",
                    Toast.LENGTH_SHORT
            ).show();

        });

        // ==========================
        // Password Eye Toggle
        // ==========================

        btnEyePassword.setOnClickListener(v -> {

            if (passwordVisible) {

                etPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_PASSWORD);

                btnEyePassword.setImageResource(R.drawable.ic_visibility_off);

                passwordVisible = false;

            } else {

                etPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);

                btnEyePassword.setImageResource(R.drawable.ic_visibility);

                passwordVisible = true;

            }

            etPassword.setSelection(etPassword.getText().length());

        });

        // ==========================
        // Login Button
        // ==========================

        btnLogin.setOnClickListener(v -> {

            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty()) {
                etEmail.setError("Please enter your email");
                etEmail.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Please enter a valid email");
                etEmail.requestFocus();
                return;
            }

            if (password.isEmpty()) {
                etPassword.setError("Please enter your password");
                etPassword.requestFocus();
                return;
            }

            if (password.length() < 6) {
                etPassword.setError("Password must be at least 6 characters");
                etPassword.requestFocus();
                return;
            }

            btnLogin.setEnabled(false);

            mAuth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(LoginActivity.this, task -> {

                        btnLogin.setEnabled(true);

                        if (task.isSuccessful()) {

                            Toast.makeText(
                                    LoginActivity.this,
                                    "Login Successful!",
                                    Toast.LENGTH_SHORT
                            ).show();

                            // Nanti tukar ke HomeActivity
                            Intent intent = new Intent(
                                    LoginActivity.this,
                                    HomeActivity.class
                            );

                            startActivity(intent);
                            finish();

                        } else {

                            Exception exception = task.getException();

                            if (exception != null) {
                                exception.printStackTrace();
                            }

                            Toast.makeText(
                                    LoginActivity.this,
                                    exception == null ? "Unknown Error" : exception.toString(),
                                    Toast.LENGTH_LONG
                            ).show();

                        }


                    });

        });


    }
}