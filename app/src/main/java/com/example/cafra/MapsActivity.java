package com.example.cafra;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.SupportMapFragment;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

import com.google.android.gms.maps.model.Marker;

public class MapsActivity extends AppCompatActivity
        implements OnMapReadyCallback {

    private GoogleMap mMap;

    private FusedLocationProviderClient fusedLocationClient;

    private ImageButton btnBack;
    private Button btnDirection;

    private TextView txtCafeName;
    private TextView txtAddress;
    private TextView txtRating;
    private TextView txtDistance;
    private TextView txtHour;

    private String cafeName;
    private String address;
    private String rating;

    private double latitude;
    private double longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        btnBack = findViewById(R.id.btnBack);
        btnDirection = findViewById(R.id.btnDirection);

        txtCafeName = findViewById(R.id.txtCafeName);
        txtAddress = findViewById(R.id.txtAddress);
        txtRating = findViewById(R.id.txtRating);
        txtDistance = findViewById(R.id.txtDistance);
        txtHour = findViewById(R.id.txtHour);

        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(this);

        // =========================
        // Receive Data
        // =========================

        Intent intent = getIntent();

        cafeName = intent.getStringExtra("cafeName");
        address = intent.getStringExtra("address");
        rating = intent.getStringExtra("rating");

        latitude = intent.getDoubleExtra("latitude", 3.0738);
        longitude = intent.getDoubleExtra("longitude", 101.5183);

        if (cafeName == null)
            cafeName = "Cafe";

        if (address == null)
            address = "Shah Alam, Selangor";

        if (rating == null)
            rating = "4.8";

        txtCafeName.setText(cafeName);
        txtAddress.setText(address);
        txtRating.setText("⭐ " + rating);
        txtDistance.setText("1.2 km from your location");
        txtHour.setText("Daily : 8:00 AM - 11:00 PM");

        // =========================
        // Back Button
        // =========================

        btnBack.setOnClickListener(v -> finish());

        // =========================
        // Get Direction
        // =========================

        btnDirection.setOnClickListener(v -> {

            Uri uri = Uri.parse(
                    "google.navigation:q=" +
                            latitude +
                            "," +
                            longitude
            );

            Intent mapIntent =
                    new Intent(Intent.ACTION_VIEW, uri);

            mapIntent.setPackage(
                    "com.google.android.apps.maps"
            );

            if (mapIntent.resolveActivity(
                    getPackageManager()) != null) {

                startActivity(mapIntent);

            }

        });

        // =========================
        // Google Map
        // =========================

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

        LatLng cafeLocation = new LatLng(latitude, longitude);

        // Clear previous marker
        mMap.clear();

        // Add Marker
        Marker marker = mMap.addMarker(
                new MarkerOptions()
                        .position(cafeLocation)
                        .title(cafeName)
                        .snippet(address)
        );

        if (marker != null) {
            marker.showInfoWindow();
        }

        // Zoom Camera
        mMap.animateCamera(
                CameraUpdateFactory.newLatLngZoom(
                        cafeLocation,
                        17f
                )
        );

        // Enable My Location
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED ||

                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_COARSE_LOCATION)
                        == PackageManager.PERMISSION_GRANTED) {

            mMap.setMyLocationEnabled(true);

        } else {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    100
            );

        }

    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == 100 &&
                grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {

            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED ||

                    ActivityCompat.checkSelfPermission(
                            this,
                            Manifest.permission.ACCESS_COARSE_LOCATION)
                            == PackageManager.PERMISSION_GRANTED) {

                mMap.setMyLocationEnabled(true);

            }

        }

    }
}