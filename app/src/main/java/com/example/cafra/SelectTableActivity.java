package com.example.cafra;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class SelectTableActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private Button btnConfirmBooking;

    private TextView txtCafeName;
    private TextView txtSelectedTable;

    private Button[] tableButtons;

    private final String[] tableIds = {
            "T1","T2","T3","T4",
            "T5","T6","T7","T8",
            "T9","T10","T11","T12",
            "T13","T14","T15","T16"
    };

    private String selectedTable = "";

    private String cafeName;
    private String bookingDate;
    private String bookingTime;
    private String guests;
    private String area;
    private String request;

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_select_table);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        btnBack = findViewById(R.id.btnBack);
        btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        txtCafeName = findViewById(R.id.txtCafeName);
        txtSelectedTable = findViewById(R.id.txtSelectedTable);

        Intent intent = getIntent();

        cafeName = intent.getStringExtra("cafeName");
        bookingDate = intent.getStringExtra("date");
        bookingTime = intent.getStringExtra("time");
        guests = intent.getStringExtra("guests");
        area = intent.getStringExtra("area");
        request = intent.getStringExtra("request");

        txtCafeName.setText(cafeName);

        tableButtons = new Button[]{

                findViewById(R.id.btnT1),
                findViewById(R.id.btnT2),
                findViewById(R.id.btnT3),
                findViewById(R.id.btnT4),
                findViewById(R.id.btnT5),
                findViewById(R.id.btnT6),
                findViewById(R.id.btnT7),
                findViewById(R.id.btnT8),
                findViewById(R.id.btnT9),
                findViewById(R.id.btnT10),
                findViewById(R.id.btnT11),
                findViewById(R.id.btnT12),
                findViewById(R.id.btnT13),
                findViewById(R.id.btnT14),
                findViewById(R.id.btnT15),
                findViewById(R.id.btnT16)

        };

        // ==========================
        // CHECK RESERVED TABLE
        // ==========================

        db.collection("bookings")
                .whereEqualTo("date", bookingDate)
                .whereEqualTo("time", bookingTime)
                .whereEqualTo("status", "Confirmed")
                .get()

                .addOnSuccessListener(queryDocumentSnapshots -> {

                    for (QueryDocumentSnapshot document : queryDocumentSnapshots) {

                        String reservedTable = document.getString("table");

                        if (reservedTable == null)
                            continue;

                        for (int i = 0; i < tableIds.length; i++) {

                            if (reservedTable.equals(tableIds[i])) {

                                tableButtons[i].setEnabled(false);

                                tableButtons[i].setBackgroundResource(
                                        R.drawable.table_reserved
                                );

                                tableButtons[i].setText("Reserved");

                                tableButtons[i].setTextColor(Color.RED);

                                tableButtons[i].setTextSize(10);

                            }

                        }

                    }

                });
        // ==========================
        // SELECT TABLE
        // ==========================

        for (int i = 0; i < tableButtons.length; i++) {

            Button button = tableButtons[i];
            String tableId = tableIds[i];

            button.setOnClickListener(v -> {

                // Jangan pilih meja yang dah reserved
                if (!button.isEnabled()) {
                    return;
                }

                // Reset semua meja yang masih available
                for (Button b : tableButtons) {

                    if (b.isEnabled()) {

                        b.setBackgroundResource(R.drawable.table_available);
                        b.setTextColor(Color.BLACK);

                        // Kembalikan text asal T1, T2, T3...
                        for (int j = 0; j < tableButtons.length; j++) {

                            if (tableButtons[j] == b) {
                                b.setText(tableIds[j]);
                                break;
                            }

                        }

                    }

                }

                // Highlight meja yang dipilih
                button.setBackgroundResource(R.drawable.table_selected);
                button.setTextColor(Color.WHITE);
                button.setText(tableId);

                selectedTable = tableId;

                txtSelectedTable.setText(
                        "You selected : " + selectedTable
                );

            });

        }

        // ==========================
        // BACK BUTTON
        // ==========================

        btnBack.setOnClickListener(v -> finish());
        // ==========================
        // CONFIRM BOOKING
        // ==========================

        btnConfirmBooking.setOnClickListener(v -> {

            if (selectedTable.isEmpty()) {

                Toast.makeText(
                        SelectTableActivity.this,
                        "Please select a table",
                        Toast.LENGTH_SHORT
                ).show();

                return;

            }

            BookingModel booking = new BookingModel();

            booking.setCafeName(cafeName);
            booking.setDate(bookingDate);
            booking.setTime(bookingTime);
            booking.setPerson(guests);
            booking.setTable(selectedTable);
            booking.setArea(area);
            booking.setRequest(request);
            booking.setStatus("Confirmed");

            if (mAuth.getCurrentUser() != null) {

                booking.setEmail(
                        mAuth.getCurrentUser().getEmail()
                );

            }

            db.collection("bookings")
                    .add(booking)

                    .addOnSuccessListener(documentReference -> {

                        Intent confirmationIntent =
                                new Intent(
                                        SelectTableActivity.this,
                                        BookingConfirmationActivity.class
                                );

                        confirmationIntent.putExtra(
                                "bookingId",
                                documentReference.getId()
                        );

                        confirmationIntent.putExtra(
                                "cafeName",
                                cafeName
                        );

                        confirmationIntent.putExtra(
                                "date",
                                bookingDate
                        );

                        confirmationIntent.putExtra(
                                "time",
                                bookingTime
                        );

                        confirmationIntent.putExtra(
                                "person",
                                guests
                        );

                        confirmationIntent.putExtra(
                                "table",
                                selectedTable
                        );

                        startActivity(confirmationIntent);

                        finish();

                    })

                    .addOnFailureListener(e ->

                            Toast.makeText(
                                    SelectTableActivity.this,
                                    e.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show()

                    );

        });

    }

}