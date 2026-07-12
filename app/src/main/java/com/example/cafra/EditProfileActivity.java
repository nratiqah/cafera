package com.example.cafra;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class EditProfileActivity extends AppCompatActivity {

    // Firebase
    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;

    // Views
    private ImageButton btnBack;

    private EditText etName;
    private EditText etEmail;

    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        // ==========================
        // Initialize Views
        // ==========================

        btnBack = findViewById(R.id.btnBack);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);

        btnSave = findViewById(R.id.btnSave);

        // ==========================
        // Load User Information
        // ==========================

        if (currentUser != null) {

            String email = currentUser.getEmail();

            if (email != null) {

                etEmail.setText(email);

                // Temporary username
                String username = email.split("@")[0];
                etName.setText(username);

            }

        }

        // Email cannot be edited
        etEmail.setEnabled(false);

        // ==========================
        // Back Button
        // ==========================

        btnBack.setOnClickListener(v -> finish());

        // ==========================
        // Save Button
        // ==========================

        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();

            if (name.isEmpty()) {

                etName.setError("Please enter your name");
                etName.requestFocus();
                return;

            }

            Toast.makeText(
                    EditProfileActivity.this,
                    "Profile Updated Successfully!",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent = new Intent(
                    EditProfileActivity.this,
                    ProfileActivity.class
            );

            intent.putExtra("name", name);

            startActivity(intent);

            finish();

        });

    }

}