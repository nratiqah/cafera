package com.example.cafra;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.io.File;
import java.io.IOException;

public class ProfileActivity extends AppCompatActivity {

    // Firebase
    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;

    // Header
    private ImageView imgSettings;
    private ImageView imgProfile;
    private ImageButton btnCamera;
    // Camera
    private Uri imageUri;
    private SharedPreferences sharedPreferences;

    private static final String PREF_NAME = "ProfileImage";
    private static final String KEY_IMAGE_PATH = "imagePath";

    private ActivityResultLauncher<Uri> cameraLauncher;
    private ActivityResultLauncher<String> galleryLauncher;

    // Text
    private TextView txtName;
    private TextView txtEmail;

    // Menu
    private LinearLayout layoutEditProfile;
    private LinearLayout layoutFavourite;
    private LinearLayout layoutNotification;
    private LinearLayout layoutSettings;
    private LinearLayout layoutHelp;
    private LinearLayout layoutLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

// Firebase
        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();
        sharedPreferences = getSharedPreferences(
                PREF_NAME,
                MODE_PRIVATE
        );

// Camera Launcher
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicture(),
                result -> {

                    if (result) {

                        imgProfile.setImageURI(imageUri);

                        try {

                            Bitmap bitmap =
                                    ((BitmapDrawable) imgProfile.getDrawable()).getBitmap();

                            String imagePath = ImageStorageHelper.saveImage(
                                    ProfileActivity.this,
                                    bitmap,
                                    "profile_image.png"
                            );

                            sharedPreferences.edit()
                                    .putString(KEY_IMAGE_PATH, imagePath)
                                    .apply();

                        } catch (Exception e) {

                            e.printStackTrace();

                        }

                    }

                });

// Gallery Launcher
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {

                    if (uri != null) {

                        try {

                            imgProfile.setImageURI(uri);

                            Bitmap bitmap =
                                    ((BitmapDrawable) imgProfile.getDrawable()).getBitmap();

                            String imagePath = ImageStorageHelper.saveImage(
                                    ProfileActivity.this,
                                    bitmap,
                                    "profile_image.png"
                            );

                            sharedPreferences.edit()
                                    .putString(KEY_IMAGE_PATH, imagePath)
                                    .apply();

                        } catch (Exception e) {

                            e.printStackTrace();

                        }

                    }

                });

        // Initialize Views
        imgSettings = findViewById(R.id.imgSettings);
        imgProfile = findViewById(R.id.imgProfile);
        btnCamera = findViewById(R.id.btnCamera);

        txtName = findViewById(R.id.txtName);
        txtEmail = findViewById(R.id.txtEmail);

        layoutEditProfile = findViewById(R.id.layoutEditProfile);
        layoutFavourite = findViewById(R.id.layoutFavourite);
        layoutNotification = findViewById(R.id.layoutNotification);
        layoutSettings = findViewById(R.id.layoutSettings);
        layoutHelp = findViewById(R.id.layoutHelp);
        layoutLogout = findViewById(R.id.layoutLogout);

        String savedImagePath = sharedPreferences.getString(KEY_IMAGE_PATH, null);

        if (savedImagePath != null) {

            Bitmap bitmap = ImageStorageHelper.loadImage(savedImagePath);

            if (bitmap != null) {

                imgProfile.setImageBitmap(bitmap);

            }

        }

        // ==========================
        // Display User Information
        // ==========================
        if(currentUser != null){

            String email = currentUser.getEmail();

            txtEmail.setText(email);

            if(email != null){

                String username = email.split("@")[0];

                txtName.setText(username);

            }

        }

        String updatedName = getIntent().getStringExtra("name");

        if(updatedName != null){

            txtName.setText(updatedName);

        }

        // ==========================
        // Camera
        // ==========================

        btnCamera.setOnClickListener(v -> {

            String[] options = {"Camera", "Gallery"};

            new AlertDialog.Builder(ProfileActivity.this)
                    .setTitle("Choose Photo")
                    .setItems(options, (dialog, which) -> {

                        if (which == 0) {

                            Toast.makeText(ProfileActivity.this,
                                    "Camera option selected",
                                    Toast.LENGTH_SHORT).show();

                            try {

                                File imageFile = createImageFile();

                                Toast.makeText(ProfileActivity.this,
                                        "File created",
                                        Toast.LENGTH_SHORT).show();

                                imageUri = FileProvider.getUriForFile(
                                        ProfileActivity.this,
                                        getPackageName() + ".provider",
                                        imageFile
                                );

                                Toast.makeText(ProfileActivity.this,
                                        "URI created",
                                        Toast.LENGTH_SHORT).show();

                                cameraLauncher.launch(imageUri);

                            } catch (Exception e) {

                                Toast.makeText(ProfileActivity.this,
                                        e.getMessage(),
                                        Toast.LENGTH_LONG).show();

                                e.printStackTrace();
                            }

                        } else {

                            galleryLauncher.launch("image/*");

                        }

                    })
                    .show();

        });

        // ==========================
        // Edit Profile
        // ==========================

        layoutEditProfile.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    EditProfileActivity.class
            );

            startActivity(intent);

        });

        // ==========================
        // Favourite
        // ==========================

        layoutFavourite.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    FavouriteCafeActivity.class
            );

            startActivity(intent);

        });

        // ==========================
        // Notification
        // ==========================

        layoutNotification.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    NotificationActivity.class
            );

            startActivity(intent);

        });

        // ==========================
        // Settings
        // ==========================

        layoutSettings.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    SettingsActivity.class
            );

            startActivity(intent);

        });

        // ==========================
        // Help
        // ==========================

        layoutHelp.setOnClickListener(v ->

                new AlertDialog.Builder(ProfileActivity.this)
                        .setTitle("Help & Support")
                        .setMessage(
                                "Email : support@cafera.com\n\n" +
                                        "Phone : +60 12-3456789"
                        )
                        .setPositiveButton("OK", null)
                        .show()

        );

        // ==========================
        // Logout
        // ==========================

        layoutLogout.setOnClickListener(v -> {

            new AlertDialog.Builder(ProfileActivity.this)
                    .setTitle("Logout")
                    .setMessage("Are you sure you want to logout?")

                    .setPositiveButton("Logout", (dialog, which) -> {

                        mAuth.signOut();

                        Intent intent = new Intent(
                                ProfileActivity.this,
                                LoginActivity.class
                        );

                        intent.setFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK |
                                        Intent.FLAG_ACTIVITY_CLEAR_TASK
                        );

                        startActivity(intent);
                        finish();

                    })

                    .setNegativeButton("Cancel", null)
                    .show();

        });
    }
    // ==========================
// Create Image File
// ==========================

    private File createImageFile() throws IOException {

        String fileName = "profile_" + System.currentTimeMillis();

        File storageDir = getExternalFilesDir(
                android.os.Environment.DIRECTORY_PICTURES
        );

        return File.createTempFile(
                fileName,
                ".jpg",
                storageDir
        );

    }
}