package com.example.cafra;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class BookingConfirmationActivity extends AppCompatActivity {

    private TextView txtCafe;
    private TextView txtDate;
    private TextView txtTime;
    private TextView txtPerson;
    private TextView txtTable;
    private TextView txtBookingId;
    private TextView txtStatus;

    private Button btnMyBooking;
    private Button btnHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_confirmation);

        txtCafe = findViewById(R.id.txtCafe);
        txtDate = findViewById(R.id.txtDate);
        txtTime = findViewById(R.id.txtTime);
        txtPerson = findViewById(R.id.txtPerson);
        txtTable = findViewById(R.id.txtTable);
        txtBookingId = findViewById(R.id.txtBookingId);
        txtStatus = findViewById(R.id.txtStatus);

        btnMyBooking = findViewById(R.id.btnMyBooking);
        btnHome = findViewById(R.id.btnHome);

        Intent intent = getIntent();

        String cafe = intent.getStringExtra("cafeName");
        if (cafe == null) cafe = "-";

        String date = intent.getStringExtra("date");
        if (date == null) date = "-";

        String time = intent.getStringExtra("time");
        if (time == null) time = "-";

        String person = intent.getStringExtra("person");
        if (person == null) person = "-";

        String table = intent.getStringExtra("table");
        if (table == null) table = "-";

        String bookingId = intent.getStringExtra("bookingId");
        if (bookingId == null) bookingId = "-";

        txtCafe.setText("Cafe : " + cafe);
        txtDate.setText("Date : " + date);
        txtTime.setText("Time : " + time);
        txtPerson.setText("People : " + person);
        txtTable.setText("Table : " + table);
        txtBookingId.setText("Booking ID : " + bookingId);
        txtStatus.setText("Status : Confirmed");

        showNotification();

        btnMyBooking.setOnClickListener(v -> {

            Intent bookingIntent = new Intent(
                    BookingConfirmationActivity.this,
                    BookingHistoryActivity.class
            );

            startActivity(bookingIntent);
            finish();

        });

        btnHome.setOnClickListener(v -> {

            Intent homeIntent = new Intent(
                    BookingConfirmationActivity.this,
                    HomeActivity.class
            );

            homeIntent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(homeIntent);
            finish();

        });

    }
    private void showNotification() {

        Intent intent = new Intent(
                this,
                BookingHistoryActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        PendingIntent pendingIntent =
                PendingIntent.getActivity(
                        this,
                        0,
                        intent,
                        PendingIntent.FLAG_UPDATE_CURRENT
                                | PendingIntent.FLAG_IMMUTABLE
                );

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(
                        this,
                        "booking_channel"
                )
                        .setSmallIcon(R.mipmap.ic_launcher)
                        .setContentTitle("🎉 Booking Confirmed")
                        .setContentText("Your table has been successfully reserved.")
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setDefaults(NotificationCompat.DEFAULT_ALL)
                        .setContentIntent(pendingIntent)
                        .setAutoCancel(true);

        NotificationManagerCompat notificationManager =
                NotificationManagerCompat.from(this);

        if (androidx.core.app.ActivityCompat.checkSelfPermission(
                this,
                android.Manifest.permission.POST_NOTIFICATIONS)
                != android.content.pm.PackageManager.PERMISSION_GRANTED) {

            return;
        }

        notificationManager.notify(1, builder.build());

    }

}