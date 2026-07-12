package com.example.cafra;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BookingDetailsActivity extends AppCompatActivity {

    private ImageButton btnBack;

    private TextView txtCafe;
    private TextView txtDate;
    private TextView txtTime;
    private TextView txtPerson;
    private TextView txtTable;
    private TextView txtArea;
    private TextView txtRequest;
    private TextView txtStatus;
    private TextView txtBookingId;
    private Button btnEditBooking;
    private Button btnDeleteBooking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_details);

        btnBack = findViewById(R.id.btnBack);

        txtCafe = findViewById(R.id.txtCafe);
        txtDate = findViewById(R.id.txtDate);
        txtTime = findViewById(R.id.txtTime);
        txtPerson = findViewById(R.id.txtPerson);
        txtTable = findViewById(R.id.txtTable);
        txtArea = findViewById(R.id.txtArea);
        txtRequest = findViewById(R.id.txtRequest);
        txtStatus = findViewById(R.id.txtStatus);
        txtBookingId = findViewById(R.id.txtBookingId);
        btnEditBooking = findViewById(R.id.btnEditBooking);
        btnDeleteBooking = findViewById(R.id.btnDeleteBooking);

        btnBack.setOnClickListener(v -> finish());

        txtCafe.setText(getIntent().getStringExtra("cafeName"));
        txtDate.setText(getIntent().getStringExtra("date"));
        txtTime.setText(getIntent().getStringExtra("time"));
        txtPerson.setText(getIntent().getStringExtra("person"));
        txtTable.setText(getIntent().getStringExtra("table"));
        txtArea.setText(getIntent().getStringExtra("area"));
        txtRequest.setText(getIntent().getStringExtra("request"));
        txtStatus.setText(getIntent().getStringExtra("status"));
        txtBookingId.setText(getIntent().getStringExtra("bookingId"));

        btnEditBooking.setOnClickListener(v -> {

            Intent intent = new Intent(
                    BookingDetailsActivity.this,
                    UpdateBookingActivity.class
            );

            intent.putExtra("bookingId", getIntent().getStringExtra("bookingId"));
            intent.putExtra("cafeName", getIntent().getStringExtra("cafeName"));
            intent.putExtra("date", getIntent().getStringExtra("date"));
            intent.putExtra("time", getIntent().getStringExtra("time"));
            intent.putExtra("person", getIntent().getStringExtra("person"));
            intent.putExtra("table", getIntent().getStringExtra("table"));
            intent.putExtra("area", getIntent().getStringExtra("area"));
            intent.putExtra("request", getIntent().getStringExtra("request"));

            startActivity(intent);

        });

        btnDeleteBooking.setOnClickListener(v -> {

            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Cancel Booking")
                    .setMessage("Are you sure you want to cancel this booking?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        String bookingId = getIntent().getStringExtra("bookingId");

                        com.google.firebase.firestore.FirebaseFirestore.getInstance()
                                .collection("bookings")
                                .document(bookingId)
                                .delete()
                                .addOnSuccessListener(unused -> {

                                    android.widget.Toast.makeText(
                                            this,
                                            "Booking Deleted",
                                            android.widget.Toast.LENGTH_SHORT
                                    ).show();

                                    finish();

                                });

                    })
                    .setNegativeButton("No", null)
                    .show();

        });
    }
}