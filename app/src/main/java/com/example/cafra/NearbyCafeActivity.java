package com.example.cafra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import java.util.ArrayList;

public class NearbyCafeActivity extends AppCompatActivity
        implements OnMapReadyCallback {

    // Header
    private ImageButton btnBack;

    private EditText etSearch;

    // Button
    private Button btnViewMap;

    // RecyclerView
    private RecyclerView rvNearbyCafe;

    // Bottom Navigation
    private LinearLayout navHome;
    private LinearLayout navBooking;
    private LinearLayout navProfile;

    // Google Map
    private GoogleMap mMap;

    // Adapter
    private CafeAdapter nearbyAdapter;

    // List
    private ArrayList<CafeModel> nearbyCafeList;
    private ArrayList<CafeModel> nearbyCafeListFull;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nearby_cafe);

        btnBack = findViewById(R.id.btnBack);

        etSearch = findViewById(R.id.etSearch);

        btnViewMap = findViewById(R.id.btnViewMap);

        rvNearbyCafe = findViewById(R.id.rvNearbyCafe);

        navHome = findViewById(R.id.navHome);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        nearbyCafeList = new ArrayList<>();

        rvNearbyCafe.setLayoutManager(
                new LinearLayoutManager(this)
        );

        nearbyCafeList.add(new CafeModel(
                "Brew & Beans",
                "4.8",
                "Shah Alam",
                R.drawable.brew_and_beans,
                3.0738,
                101.5183
        ));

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

        nearbyCafeList.add(new CafeModel(
                "Starbucks",
                "4.8",
                "Shah Alam",
                R.drawable.starbucks,
                3.0745,
                101.5205
        ));

        nearbyCafeList.add(new CafeModel(
                "ZUS Coffee",
                "4.8",
                "Shah Alam",
                R.drawable.zus_coffee,
                3.0725,
                101.5218
        ));

        nearbyCafeListFull = new ArrayList<>(nearbyCafeList);

        nearbyAdapter = new CafeAdapter(this, nearbyCafeList);

        rvNearbyCafe.setAdapter(nearbyAdapter);

        btnBack.setOnClickListener(v -> finish());


        btnViewMap.setOnClickListener(v -> {

            Intent intent = new Intent(
                    NearbyCafeActivity.this,
                    MapsActivity.class
            );

            startActivity(intent);

        });

        navHome.setOnClickListener(v -> {

            startActivity(new Intent(
                    NearbyCafeActivity.this,
                    HomeActivity.class
            ));

            finish();

        });

        navBooking.setOnClickListener(v -> {

            startActivity(new Intent(
                    NearbyCafeActivity.this,
                    BookingHistoryActivity.class
            ));

        });

        navProfile.setOnClickListener(v -> {

            startActivity(new Intent(
                    NearbyCafeActivity.this,
                    ProfileActivity.class
            ));

        });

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

        SupportMapFragment mapFragment =
                (SupportMapFragment)
                        getSupportFragmentManager()
                                .findFragmentById(R.id.map);

        if (mapFragment != null) {

            mapFragment.getMapAsync(this);

        }

    }
    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {

        mMap = googleMap;

        // Default Location (Shah Alam)
        LatLng shahAlam = new LatLng(3.0738, 101.5183);

        mMap.moveCamera(
                CameraUpdateFactory.newLatLngZoom(
                        shahAlam,
                        14f
                )
        );

        // Brew & Beans
        mMap.addMarker(
                new MarkerOptions()
                        .position(new LatLng(3.0738,101.5183))
                        .title("Brew & Beans")
        );

        // Cafe Deli
        mMap.addMarker(
                new MarkerOptions()
                        .position(new LatLng(3.0720,101.5160))
                        .title("Cafe Deli")
        );

        // Arest
        mMap.addMarker(
                new MarkerOptions()
                        .position(new LatLng(3.0732,101.5170))
                        .title("Arest")
        );

        // Cafe Pokok
        mMap.addMarker(
                new MarkerOptions()
                        .position(new LatLng(3.0740,101.5190))
                        .title("Cafe Pokok")
        );

        // Starbucks
        mMap.addMarker(
                new MarkerOptions()
                        .position(new LatLng(3.0745,101.5205))
                        .title("Starbucks")
        );

        // ZUS Coffee
        mMap.addMarker(
                new MarkerOptions()
                        .position(new LatLng(3.0725,101.5218))
                        .title("ZUS Coffee")
        );

    }

    // ==========================
    // Search
    // ==========================

    private void filterCafe(String text) {

        ArrayList<CafeModel> filteredList = new ArrayList<>();

        for (CafeModel cafe : nearbyCafeListFull) {

            if (cafe.getCafeName()
                    .toLowerCase()
                    .contains(text.toLowerCase())) {

                filteredList.add(cafe);

            }

        }

        nearbyAdapter.updateList(filteredList);

    }

}