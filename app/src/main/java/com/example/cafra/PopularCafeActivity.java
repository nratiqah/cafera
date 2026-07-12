package com.example.cafra;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PopularCafeActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private RecyclerView rvPopularCafe;

    private ArrayList<CafeModel> cafeList;
    private PopularCafeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_popular_cafe);

        btnBack = findViewById(R.id.btnBack);
        rvPopularCafe = findViewById(R.id.rvPopularCafe);

        btnBack.setOnClickListener(v -> finish());

        rvPopularCafe.setLayoutManager(new LinearLayoutManager(this));

        cafeList = new ArrayList<>();

        cafeList.add(new CafeModel(
                "Brew & Beans",
                "4.8",
                "Shah Alam",
                R.drawable.brew_and_beans,
                3.0738,
                101.5183
        ));

        cafeList.add(new CafeModel(
                "Starbucks",
                "4.7",
                "Shah Alam",
                R.drawable.starbucks,
                3.0745,
                101.5205
        ));

        cafeList.add(new CafeModel(
                "ZUS Coffee",
                "4.8",
                "Shah Alam",
                R.drawable.zus_coffee,
                3.0725,
                101.5218
        ));

        cafeList.add(new CafeModel(
                "Cafe Deli",
                "4.6",
                "UiTM Shah Alam",
                R.drawable.cafe_deli,
                3.0720,
                101.5160
        ));

        cafeList.add(new CafeModel(
                "Cafe Pokok",
                "4.7",
                "Seksyen U10",
                R.drawable.cafe_pokok,
                3.0740,
                101.5190
        ));

        adapter = new PopularCafeAdapter(this, cafeList);

        rvPopularCafe.setAdapter(adapter);
    }
}