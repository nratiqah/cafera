package com.example.cafra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;

import android.Manifest;
import android.content.pm.PackageManager;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

public class HomeActivity extends AppCompatActivity {

    // Firebase
    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;

    // Header
    private TextView txtGreeting;
    private TextView txtSeeAllPopular;
    private TextView txtSeeAllNearby;

    private EditText etSearch;

    private ImageButton btnNotification;

    // RecyclerView
    private RecyclerView rvPopularCafe;
    private RecyclerView rvNearbyCafe;

    // Bottom Navigation
    private LinearLayout navHome;
    private LinearLayout navBooking;
    private LinearLayout navProfile;

    // List
    private ArrayList<CafeModel> popularCafeList;
    private ArrayList<CafeModel> nearbyCafeList;

    // Backup List (untuk Search)
    private ArrayList<CafeModel> popularCafeListFull;
    private ArrayList<CafeModel> nearbyCafeListFull;

    // Adapter
    private CafeAdapter popularAdapter;
    private CafeAdapter nearbyAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        // Request Notification Permission (Android 13+)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {

            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        100
                );

            }

        }
        // Create Notification Channel
        createNotificationChannel();

        // Firebase
        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();

        // Initialize Views
        txtGreeting = findViewById(R.id.txtGreeting);
        txtSeeAllPopular = findViewById(R.id.txtSeeAllPopular);
        txtSeeAllNearby = findViewById(R.id.txtSeeAllNearby);

        etSearch = findViewById(R.id.etSearch);

        btnNotification = findViewById(R.id.btnNotification);


        rvPopularCafe = findViewById(R.id.rvPopularCafe);
        rvNearbyCafe = findViewById(R.id.rvNearbyCafe);

        navHome = findViewById(R.id.navHome);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        // Greeting
        if (currentUser != null) {

            String email = currentUser.getEmail();

            if (email != null) {

                String username = email.split("@")[0];

                txtGreeting.setText("Hi, " + username + " 👋");
            }
        }

        // Create Lists
        popularCafeList = new ArrayList<>();
        nearbyCafeList = new ArrayList<>();

        // RecyclerView Popular
        rvPopularCafe.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.HORIZONTAL,
                        false
                )
        );

        rvPopularCafe.setNestedScrollingEnabled(false);

        // RecyclerView Nearby
        rvNearbyCafe.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvNearbyCafe.setNestedScrollingEnabled(false);

        // Notification
        btnNotification.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    NotificationActivity.class
            );

            startActivity(intent);

        });


        // ==========================
        // Popular Cafes
        // ==========================

        popularCafeList.add(new CafeModel(
                "Brew & Beans",
                "4.8",
                "Shah Alam",
                R.drawable.brew_and_beans,
                3.0738,
                101.5183
        ));

        popularCafeList.add(new CafeModel(
                "Starbucks",
                "4.7",
                "Shah Alam",
                R.drawable.starbucks,
                3.0745,
                101.5205
        ));

        popularCafeList.add(new CafeModel(
                "ZUS Coffee",
                "4.8",
                "Shah Alam",
                R.drawable.zus_coffee,
                3.0725,
                101.5218
        ));

        // ==========================
        // Nearby Cafes
        // ==========================

        nearbyCafeList.add(new CafeModel(
                "Cafe Deli",
                "4.5",
                "Shah Alam",
                R.drawable.cafe_deli,
                3.0720,
                101.5160
        ));

        nearbyCafeList.add(new CafeModel(
                "Arest",
                "4.6",
                "Shah Alam",
                R.drawable.cafe_arest,
                3.0732,
                101.5170
        ));

        nearbyCafeList.add(new CafeModel(
                "Cafe Pokok",
                "4.7",
                "Shah Alam",
                R.drawable.cafe_pokok,
                3.0740,
                101.5190
        ));

        // Backup List for Search
        popularCafeListFull = new ArrayList<>(popularCafeList);
        nearbyCafeListFull = new ArrayList<>(nearbyCafeList);

        // ==========================
        // Adapter
        // ==========================

        popularAdapter = new CafeAdapter(this, popularCafeList);
        nearbyAdapter = new CafeAdapter(this, nearbyCafeList);

        rvPopularCafe.setAdapter(popularAdapter);
        rvNearbyCafe.setAdapter(nearbyAdapter);

        // ==========================
// See All Popular
// ==========================

        txtSeeAllPopular.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            HomeActivity.this,
                            PopularCafeActivity.class
                    )
            );

        });
// ==========================
// See All Nearby
// ==========================

        txtSeeAllNearby.setOnClickListener(v -> {

            Intent intent = new Intent(
                    HomeActivity.this,
                    NearbyCafeActivity.class
            );

            startActivity(intent);

        });

        // ==========================
        // Bottom Navigation
        // ==========================

        navHome.setOnClickListener(v -> {

        });

        navBooking.setOnClickListener(v -> {

            startActivity(new Intent(
                    HomeActivity.this,
                    BookingHistoryActivity.class
            ));

        });

        navProfile.setOnClickListener(v -> {

            startActivity(new Intent(
                    HomeActivity.this,
                    ProfileActivity.class
            ));

        });

        //Search
        etSearch.addTextChangedListener(new android.text.TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                filterCafe(s.toString());

            }

            @Override
            public void afterTextChanged(android.text.Editable s) {

            }

        });

    }

// TAMBAH DEKAT SINI

    private void filterCafe(String text) {

        ArrayList<CafeModel> filteredPopular = new ArrayList<>();
        ArrayList<CafeModel> filteredNearby = new ArrayList<>();

        for (CafeModel cafe : popularCafeListFull) {

            if (cafe.getCafeName().toLowerCase().contains(text.toLowerCase())) {

                filteredPopular.add(cafe);

            }

        }

        for (CafeModel cafe : nearbyCafeListFull) {

            if (cafe.getCafeName().toLowerCase().contains(text.toLowerCase())) {

                filteredNearby.add(cafe);

            }

        }

        popularAdapter.updateList(filteredPopular);
        nearbyAdapter.updateList(filteredNearby);

    }
    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(
                    "booking_channel",
                    "Booking Notification",
                    NotificationManager.IMPORTANCE_HIGH
            );

            channel.setDescription("Notification for booking confirmation");

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            if (manager != null) {
                manager.createNotificationChannel(channel);
            }

        }

    }


}

