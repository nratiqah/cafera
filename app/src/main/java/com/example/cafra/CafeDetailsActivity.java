package com.example.cafra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class CafeDetailsActivity extends AppCompatActivity {

    // Header
    private ImageButton btnBack;
    private ImageButton btnFavorite;
    private ImageButton btnShare;

    // Image
    private ImageView imgCafe;

    // Text
    private TextView txtCafeName;
    private TextView txtLocation;
    private TextView txtRating;
    private TextView txtAbout;

    // Buttons
    private Button btnBookNow;
    private Button btnViewMap;

    // Bottom Navigation
    private LinearLayout navHome;
    private LinearLayout navBooking;
    private LinearLayout navProfile;

    // Favourite
    private boolean isFavorite = false;
    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    // Cafe Data
    private String cafeName;
    private String rating;
    private String address;
    private String about;

    private int image;

    private double latitude;
    private double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cafe_details);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // ==========================
        // Initialize Views
        // ==========================

        btnBack = findViewById(R.id.btnBack);
        btnFavorite = findViewById(R.id.btnFavorite);
        btnShare = findViewById(R.id.btnShare);

        imgCafe = findViewById(R.id.imgCafe);

        txtCafeName = findViewById(R.id.txtCafeName);
        txtLocation = findViewById(R.id.txtLocation);
        txtRating = findViewById(R.id.txtRating);
        txtAbout = findViewById(R.id.txtAbout);

        btnBookNow = findViewById(R.id.btnBookNow);
        btnViewMap = findViewById(R.id.btnViewMap);

        navHome = findViewById(R.id.navHome);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        // ==========================
        // Receive Data From Homepage
        // ==========================

        Intent intent = getIntent();

        cafeName = intent.getStringExtra("cafeName");
        rating = intent.getStringExtra("rating");
        address = intent.getStringExtra("address");

        image = intent.getIntExtra("image", R.drawable.cafe_deli);

        latitude = intent.getDoubleExtra("latitude", 0);
        longitude = intent.getDoubleExtra("longitude", 0);
        if (mAuth.getCurrentUser() != null) {

            String email = mAuth.getCurrentUser().getEmail();

            db.collection("favorites")
                    .whereEqualTo("email", email)
                    .whereEqualTo("cafeName", cafeName)
                    .get()
                    .addOnSuccessListener(queryDocumentSnapshots -> {

                        if (!queryDocumentSnapshots.isEmpty()) {

                            isFavorite = true;

                            btnFavorite.setImageResource(
                                    android.R.drawable.btn_star_big_on
                            );

                        }

                    });

        }

        // ==========================
        // Display Cafe Details
        // ==========================

        imgCafe.setImageResource(image);

        txtCafeName.setText(cafeName);

        txtLocation.setText(address);

        txtRating.setText("⭐ " + rating);

        // About (Dynamic)

        if (cafeName.equals("Brew & Beans")) {

            about = "A cozy café with premium coffee, desserts and a relaxing environment suitable for studying and meetings.";

        } else if (cafeName.equals("Cafe Deli")) {

            about = "Cafe Deli serves delicious breakfast, pastries and coffee with a peaceful atmosphere.";

        } else if (cafeName.equals("Arest")) {

            about = "Arest Café is a modern café with specialty coffee and comfortable seating for students.";

        } else if (cafeName.equals("Cafe Pokok")) {

            about = "Cafe Pokok offers a natural garden concept with fresh food and handcrafted beverages.";

        } else if (cafeName.equals("Starbucks")) {

            about = "Starbucks provides handcrafted beverages, snacks and a comfortable place to work or relax.";

        } else if (cafeName.equals("ZUS Coffee")) {

            about = "ZUS Coffee serves affordable premium coffee with a modern café experience.";

        } else {

            about = "Welcome to CAFERA.";

        }

        txtAbout.setText(about);

        // ==========================
        // Back Button
        // ==========================

        btnBack.setOnClickListener(v -> finish());

        // ==========================
        // Favourite
        // ==========================

        btnFavorite.setOnClickListener(v -> {

            if (mAuth.getCurrentUser() == null)
                return;

            String email = mAuth.getCurrentUser().getEmail();

            if (!isFavorite) {

                Map<String, Object> favorite = new HashMap<>();

                favorite.put("email", email);
                favorite.put("cafeName", cafeName);
                favorite.put("rating", rating);
                favorite.put("address", address);
                favorite.put("image", image);
                favorite.put("latitude", latitude);
                favorite.put("longitude", longitude);

                db.collection("favorites")
                        .add(favorite)
                        .addOnSuccessListener(documentReference -> {

                            isFavorite = true;

                            btnFavorite.setImageResource(
                                    android.R.drawable.btn_star_big_on
                            );

                            Toast.makeText(
                                    CafeDetailsActivity.this,
                                    "Added to Favourite",
                                    Toast.LENGTH_SHORT
                            ).show();

                        });

            } else {

                db.collection("favorites")
                        .whereEqualTo("email", email)
                        .whereEqualTo("cafeName", cafeName)
                        .get()
                        .addOnSuccessListener(queryDocumentSnapshots -> {

                            queryDocumentSnapshots.getDocuments()
                                    .forEach(documentSnapshot ->
                                            documentSnapshot.getReference().delete());

                            isFavorite = false;

                            btnFavorite.setImageResource(
                                    android.R.drawable.btn_star_big_off
                            );

                            Toast.makeText(
                                    CafeDetailsActivity.this,
                                    "Removed from Favourite",
                                    Toast.LENGTH_SHORT
                            ).show();

                        });

            }

        });

        // ==========================
        // Share
        // ==========================

        btnShare.setOnClickListener(v -> {

            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Check out " + cafeName + " on CAFERA!"
            );

            startActivity(Intent.createChooser(
                    shareIntent,
                    "Share via"
            ));

        });

        // ==========================
        // Book Now
        // ==========================

        btnBookNow.setOnClickListener(v -> {

            Intent bookIntent = new Intent(
                    CafeDetailsActivity.this,
                    BookTableActivity.class
            );

            bookIntent.putExtra("cafeName", cafeName);
            bookIntent.putExtra("rating", rating);
            bookIntent.putExtra("address", address);
            bookIntent.putExtra("image", image);
            bookIntent.putExtra("latitude", latitude);
            bookIntent.putExtra("longitude", longitude);

            startActivity(bookIntent);

        });

        // ==========================
        // View on Map
        // ==========================

        btnViewMap.setOnClickListener(v -> {

            Intent mapIntent = new Intent(
                    CafeDetailsActivity.this,
                    MapsActivity.class
            );

            mapIntent.putExtra("cafeName", cafeName);
            mapIntent.putExtra("address", address);
            mapIntent.putExtra("rating", rating);
            mapIntent.putExtra("latitude", latitude);
            mapIntent.putExtra("longitude", longitude);

            startActivity(mapIntent);

        });
        // ==========================
        // Bottom Navigation
        // ==========================

        navHome.setOnClickListener(v -> {

            startActivity(new Intent(
                    CafeDetailsActivity.this,
                    HomeActivity.class
            ));

            finish();

        });

        navBooking.setOnClickListener(v -> {

            startActivity(new Intent(
                    CafeDetailsActivity.this,
                    BookingHistoryActivity.class
            ));

        });

        navProfile.setOnClickListener(v -> {

            startActivity(new Intent(
                    CafeDetailsActivity.this,
                    ProfileActivity.class
            ));

        });

    }

}