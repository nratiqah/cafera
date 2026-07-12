package com.example.cafra;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class SettingsActivity extends AppCompatActivity {

    private ImageButton btnBack;

    private Switch switchDarkMode;
    private Switch switchNotification;

    private LinearLayout layoutLanguage;
    private LinearLayout layoutAbout;
    private LinearLayout layoutPrivacy;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Initialize Views
        btnBack = findViewById(R.id.btnBack);

        switchDarkMode = findViewById(R.id.switchDarkMode);
        switchNotification = findViewById(R.id.switchNotification);

        layoutLanguage = findViewById(R.id.layoutLanguage);
        layoutAbout = findViewById(R.id.layoutAbout);
        layoutPrivacy = findViewById(R.id.layoutPrivacy);

        preferences = getSharedPreferences("Settings", MODE_PRIVATE);

        // ==========================
        // Load Saved Settings
        // ==========================

        boolean darkMode =
                preferences.getBoolean("darkMode", false);

        boolean notification =
                preferences.getBoolean("notification", true);

        switchDarkMode.setChecked(darkMode);

        switchNotification.setChecked(notification);

        // ==========================
        // Back Button
        // ==========================

        btnBack.setOnClickListener(v -> finish());

        // ==========================
        // Dark Mode
        // ==========================

        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {

            preferences.edit()
                    .putBoolean("darkMode", isChecked)
                    .apply();

            if (isChecked) {

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                );

            } else {

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO
                );

            }

        });

        // ==========================
        // Notification
        // ==========================

        switchNotification.setOnCheckedChangeListener((buttonView, isChecked) -> {

            preferences.edit()
                    .putBoolean("notification", isChecked)
                    .apply();

            if (isChecked) {

                Toast.makeText(
                        SettingsActivity.this,
                        "Notification Enabled",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        SettingsActivity.this,
                        "Notification Disabled",
                        Toast.LENGTH_SHORT
                ).show();

            }

        });

        // ==========================
        // Language
        // ==========================

        layoutLanguage.setOnClickListener(v -> {

            String[] language = {
                    "English",
                    "Bahasa Melayu"
            };

            new AlertDialog.Builder(SettingsActivity.this)
                    .setTitle("Choose Language")
                    .setItems(language, (dialog, which) -> {

                        Toast.makeText(
                                SettingsActivity.this,
                                language[which] + " Selected",
                                Toast.LENGTH_SHORT
                        ).show();

                    })
                    .show();

        });

        // ==========================
        // About
        // ==========================

        layoutAbout.setOnClickListener(v ->

                new AlertDialog.Builder(SettingsActivity.this)
                        .setTitle("About CAFERA")
                        .setMessage(
                                "CAFERA\n\n" +
                                        "Version 1.0\n\n" +
                                        "Developed by:\n" +
                                        "Atiqah Nabila\n\n" +
                                        "UiTM Shah Alam"
                        )
                        .setPositiveButton("OK", null)
                        .show()

        );

        // ==========================
        // Privacy Policy
        // ==========================

        layoutPrivacy.setOnClickListener(v ->

                new AlertDialog.Builder(SettingsActivity.this)
                        .setTitle("Privacy Policy")
                        .setMessage(
                                "Your personal information is only used for booking purposes.\n\n" +
                                        "CAFERA does not share your information with third parties."
                        )
                        .setPositiveButton("OK", null)
                        .show()

        );

    }

}