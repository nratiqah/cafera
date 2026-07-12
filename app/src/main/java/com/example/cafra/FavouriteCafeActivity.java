package com.example.cafra;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class FavouriteCafeActivity extends AppCompatActivity {

    private RecyclerView rvFavourite;
    private ImageButton btnBack;
    private TextView txtEmpty;

    private ArrayList<CafeModel> favouriteList;

    private CafeAdapter adapter;

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourite_cafe);

        // ==========================
        // Initialize Views
        // ==========================

        rvFavourite = findViewById(R.id.rvFavourite);
        btnBack = findViewById(R.id.btnBack);
        txtEmpty = findViewById(R.id.txtEmpty);

        // ==========================
        // Firebase
        // ==========================

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // ==========================
        // RecyclerView
        // ==========================

        favouriteList = new ArrayList<>();

        adapter = new CafeAdapter(this, favouriteList);

        rvFavourite.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvFavourite.setAdapter(adapter);

        // ==========================
        // Back Button
        // ==========================

        btnBack.setOnClickListener(v -> finish());

        // ==========================
        // Load Favourite
        // ==========================

        loadFavourite();

    }

    // ==========================
    // Load Favourite Cafes
    // ==========================

    private void loadFavourite() {

        if (mAuth.getCurrentUser() == null) {
            return;
        }

        String email = mAuth.getCurrentUser().getEmail();

        db.collection("favourites")
                .whereEqualTo("email", email)
                .get()

                .addOnSuccessListener(queryDocumentSnapshots -> {

                    favouriteList.clear();

                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {

                        FavouriteModel favourite =
                                document.toObject(FavouriteModel.class);

                        CafeModel cafe = new CafeModel(

                                favourite.getCafeName(),
                                favourite.getRating(),
                                favourite.getAddress(),
                                favourite.getImage(),
                                favourite.getLatitude(),
                                favourite.getLongitude()

                        );

                        favouriteList.add(cafe);

                    }

                    adapter.notifyDataSetChanged();

                    if (favouriteList.isEmpty()) {

                        txtEmpty.setVisibility(View.VISIBLE);
                        rvFavourite.setVisibility(View.GONE);

                    } else {

                        txtEmpty.setVisibility(View.GONE);
                        rvFavourite.setVisibility(View.VISIBLE);

                    }

                });

    }

}