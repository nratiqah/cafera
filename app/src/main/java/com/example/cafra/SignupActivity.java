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

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.firestore.FirebaseFirestore;

public class SignupActivity extends AppCompatActivity {

    // Firebase
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    // Views
    private ImageButton btnBack;
    private ImageButton btnEyePassword;
    private ImageButton btnEyeConfirm;

    private EditText etName;
    private EditText etEmail;
    private EditText etPassword;
    private EditText etConfirmPassword;

    private Button btnSignup;

    private TextView txtLogin;

    // Password Toggle
    private boolean passwordVisible = false;
    private boolean confirmVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // =========================
        // Initialize Views
        // =========================

        btnBack = findViewById(R.id.btnBack);
        btnEyePassword = findViewById(R.id.btnEyePassword);
        btnEyeConfirm = findViewById(R.id.btnEyeConfirm);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);

        btnSignup = findViewById(R.id.btnSignup);

        txtLogin = findViewById(R.id.txtLogin);
        // =========================
        // Back Button
        // =========================

        btnBack.setOnClickListener(v -> finish());

        // =========================
        // Go To Login
        // =========================

        txtLogin.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SignupActivity.this,
                    LoginActivity.class
            );

            startActivity(intent);
            finish();

        });

        // =========================
        // Password Eye Toggle
        // =========================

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

        // =========================
        // Confirm Password Eye Toggle
        // =========================

        btnEyeConfirm.setOnClickListener(v -> {

            if (confirmVisible) {

                etConfirmPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_PASSWORD);

                btnEyeConfirm.setImageResource(R.drawable.ic_visibility_off);

                confirmVisible = false;

            } else {

                etConfirmPassword.setInputType(
                        InputType.TYPE_CLASS_TEXT |
                                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);

                btnEyeConfirm.setImageResource(R.drawable.ic_visibility);

                confirmVisible = true;

            }

            etConfirmPassword.setSelection(
                    etConfirmPassword.getText().length());

        });
        // ==========================
        // Real Time Name Validation
        // ==========================

        etName.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String name = s.toString().trim();

                if (name.isEmpty()) {

                    etName.setError(null);

                } else if (name.length() < 3) {

                    etName.setError("Name must be at least 3 characters");

                } else {

                    etName.setError(null);

                }

            }

            @Override
            public void afterTextChanged(Editable s) {
            }

        });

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

                if (email.isEmpty()) {

                    etEmail.setError(null);

                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {

                    etEmail.setError("Invalid email address");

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

                if (password.isEmpty()) {

                    etPassword.setError(null);

                } else if (password.length() < 6) {

                    etPassword.setError("Password must be at least 6 characters");

                } else {

                    etPassword.setError(null);

                }

            }

            @Override
            public void afterTextChanged(Editable s) {
            }

        });

        // ==========================
        // Confirm Password Validation
        // ==========================

        etConfirmPassword.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String password = etPassword.getText().toString();
                String confirm = s.toString();

                if (confirm.isEmpty()) {

                    etConfirmPassword.setError(null);

                } else if (!confirm.equals(password)) {

                    etConfirmPassword.setError("Passwords do not match");

                } else {

                    etConfirmPassword.setError(null);

                }

            }

            @Override
            public void afterTextChanged(Editable s) {
            }

        });
        // ==========================
        // Firebase Sign Up
        // ==========================

        btnSignup.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            // Validation

            if (name.isEmpty()) {
                etName.setError("Please enter your full name");
                etName.requestFocus();
                return;
            }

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

            if (confirmPassword.isEmpty()) {
                etConfirmPassword.setError("Please confirm your password");
                etConfirmPassword.requestFocus();
                return;
            }

            if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Passwords do not match");
                etConfirmPassword.requestFocus();
                return;
            }

            btnSignup.setEnabled(false);

            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(SignupActivity.this, task -> {

                        btnSignup.setEnabled(true);

                        if (task.isSuccessful()) {

                            Toast.makeText(
                                    SignupActivity.this,
                                    "Registration Successful!",
                                    Toast.LENGTH_SHORT
                            ).show();

                            Intent intent = new Intent(
                                    SignupActivity.this,
                                    LoginActivity.class
                            );

                            startActivity(intent);
                            finish();

                        } else {

                            Exception exception = task.getException();

                            if (exception instanceof FirebaseAuthUserCollisionException) {

                                etEmail.setError("This email is already registered");
                                etEmail.requestFocus();

                            } else if (exception instanceof FirebaseAuthWeakPasswordException) {

                                etPassword.setError("Password is too weak");
                                etPassword.requestFocus();

                            } else if (exception instanceof FirebaseAuthInvalidCredentialsException) {

                                etEmail.setError("Invalid email format");
                                etEmail.requestFocus();

                            } else {

                                if (exception != null) {

                                    exception.printStackTrace();

                                    Toast.makeText(
                                            SignupActivity.this,
                                            exception.getClass().getSimpleName()
                                                    + "\n"
                                                    + exception.getMessage(),
                                            Toast.LENGTH_LONG
                                    ).show();

                                } else {

                                    Toast.makeText(
                                            SignupActivity.this,
                                            "Registration Failed",
                                            Toast.LENGTH_LONG
                                    ).show();

                                }

                            }

                        }

                    });

        });
    }
}