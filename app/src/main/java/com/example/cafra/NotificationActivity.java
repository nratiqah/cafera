package com.example.cafra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NotificationActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private RecyclerView rvNotification;

    private ArrayList<NotificationModel> notificationList;
    private NotificationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        btnBack = findViewById(R.id.btnBack);
        rvNotification = findViewById(R.id.rvNotification);

        notificationList = new ArrayList<>();

        adapter = new NotificationAdapter(notificationList);

        rvNotification.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvNotification.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());

        loadNotification();

    }

    private void loadNotification() {

        notificationList.clear();

        notificationList.add(new NotificationModel(
                "Booking Confirmed",
                "Your booking has been confirmed.",
                "Today"
        ));

        adapter.notifyDataSetChanged();

    }

}