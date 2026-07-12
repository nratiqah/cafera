package com.example.cafra;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Calendar;

public class UpdateBookingActivity extends AppCompatActivity {

    private ImageButton btnBack;

    private TextView txtTitle;
    private TextView txtCafeName;

    private EditText etDate;
    private EditText etTime;
    private EditText etRequest;

    private Spinner spPerson;
    private Spinner spArea;

    private Button btnContinue;

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    private String cafeName;
    private String bookingId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_booking);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // ==========================
        // Initialize Views
        // ==========================

        btnBack = findViewById(R.id.btnBack);

        txtTitle = findViewById(R.id.txtTitle);
        txtCafeName = findViewById(R.id.txtCafeName);

        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        etRequest = findViewById(R.id.etRequest);

        spPerson = findViewById(R.id.spPerson);
        spArea = findViewById(R.id.spArea);

        btnContinue = findViewById(R.id.btnContinue);

        // ==========================
        // Receive Intent
        // ==========================

        Intent intent = getIntent();

        bookingId = intent.getStringExtra("bookingId");
        cafeName = intent.getStringExtra("cafeName");

        if (cafeName == null) {
            cafeName = "Brew & Beans";
        }

        txtCafeName.setText(cafeName);

        txtTitle.setText("Update Booking");
        btnContinue.setText("Update Booking");

        etDate.setText(intent.getStringExtra("date"));
        etTime.setText(intent.getStringExtra("time"));
        etRequest.setText(intent.getStringExtra("request"));

        // ==========================
        // Back Button
        // ==========================

        btnBack.setOnClickListener(v -> finish());

        // ==========================
        // Person Spinner
        // ==========================

        String[] personList = {
                "1 Person",
                "2 Persons",
                "3 Persons",
                "4 Persons",
                "5 Persons",
                "6 Persons",
                "7 Persons",
                "8 Persons"
        };

        ArrayAdapter<String> personAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        personList
                );

        spPerson.setAdapter(personAdapter);

        String oldPerson = intent.getStringExtra("person");

        if (oldPerson != null) {

            for (int i = 0; i < personAdapter.getCount(); i++) {

                if (personAdapter.getItem(i).equals(oldPerson)) {

                    spPerson.setSelection(i);
                    break;

                }

            }

        }

        // ==========================
        // Area Spinner
        // ==========================

        String[] areaList = {
                "Indoor",
                "Outdoor",
                "Window Seat",
                "VIP Room",
                "Non-Smoking Area"
        };

        ArrayAdapter<String> areaAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        areaList
                );

        spArea.setAdapter(areaAdapter);

        String oldArea = intent.getStringExtra("area");

        if (oldArea != null) {

            for (int i = 0; i < areaAdapter.getCount(); i++) {

                if (areaAdapter.getItem(i).equals(oldArea)) {

                    spArea.setSelection(i);
                    break;

                }

            }

        }

        // ==========================
        // Date Picker
        // ==========================

        etDate.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            DatePickerDialog dialog =
                    new DatePickerDialog(
                            UpdateBookingActivity.this,
                            (view, year, month, day) ->
                                    etDate.setText(day + "/" + (month + 1) + "/" + year),
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                    );

            dialog.show();

        });

        // ==========================
        // Time Picker
        // ==========================

        etTime.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            TimePickerDialog dialog =
                    new TimePickerDialog(
                            UpdateBookingActivity.this,
                            (view, hour, minute) ->
                                    etTime.setText(String.format("%02d:%02d", hour, minute)),
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true
                    );

            dialog.show();

        });

        // ==========================
        // Continue Button
        // ==========================
        btnContinue.setOnClickListener(v -> {

            String date = etDate.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String person = spPerson.getSelectedItem().toString();
            String area = spArea.getSelectedItem().toString();
            String request = etRequest.getText().toString().trim();

            if (date.isEmpty()) {
                etDate.setError("Please select booking date");
                return;
            }

            if (time.isEmpty()) {
                etTime.setError("Please select booking time");
                return;
            }

            String email = "";

            if (mAuth.getCurrentUser() != null) {
                email = mAuth.getCurrentUser().getEmail();
            }

            db.collection("bookings")
                    .document(bookingId)
                    .update(
                            "cafeName", cafeName,
                            "date", date,
                            "time", time,
                            "person", person,
                            "area", area,
                            "request", request,
                            "email", email,
                            "status", "Confirmed"
                    )

                    .addOnSuccessListener(unused -> {

                        Toast.makeText(
                                UpdateBookingActivity.this,
                                "Booking Updated Successfully!",
                                Toast.LENGTH_SHORT
                        ).show();

                        Intent bookingIntent = new Intent(
                                UpdateBookingActivity.this,
                                BookingHistoryActivity.class
                        );

                        bookingIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);

                        startActivity(bookingIntent);
                        finish();

                    })

                    .addOnFailureListener(e ->

                            Toast.makeText(
                                    UpdateBookingActivity.this,
                                    e.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show()

                    );

        });
    }

}