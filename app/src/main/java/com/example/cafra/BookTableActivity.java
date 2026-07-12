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
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.Calendar;
import android.app.PendingIntent;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class BookTableActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView txtTitle;

    private EditText etDate;
    private EditText etTime;
    private EditText etRequest;

    private Spinner spPerson;
    private Spinner spArea;

    private TextView txtCafeName;

    private Button btnContinue;

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    // Cafe Data
    private String cafeName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_table);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        // ==========================
        // Initialize Views
        // ==========================

        btnBack = findViewById(R.id.btnBack);

        etDate = findViewById(R.id.etDate);
        etTime = findViewById(R.id.etTime);
        etRequest = findViewById(R.id.etRequest);

        spPerson = findViewById(R.id.spPerson);
        spArea = findViewById(R.id.spArea);

        txtCafeName = findViewById(R.id.txtCafeName);
        txtTitle = findViewById(R.id.txtTitle);

        btnContinue = findViewById(R.id.btnContinue);

        // ==========================
        // Receive Intent
        // ==========================

        Intent intent = getIntent();
        String bookingId = intent.getStringExtra("bookingId");

        cafeName = intent.getStringExtra("cafeName");

        if (cafeName == null) {
            cafeName = "Brew & Beans";
        }

        txtCafeName.setText(cafeName);

        // Edit Booking

        if (intent.hasExtra("bookingId")) {

            txtTitle.setText("Edit Booking");
            btnContinue.setText("Update Booking");

            etDate.setText(intent.getStringExtra("date"));
            etTime.setText(intent.getStringExtra("time"));
            etRequest.setText(intent.getStringExtra("request"));

        }

        // ==========================
        // Back Button
        // ==========================

        btnBack.setOnClickListener(v -> finish());

        // ==========================
        // Person Spinner
        // ==========================

        String[] personList = {
                "1 - 5 Pax",
                "6 - 10 Pax",
                "11 - 15 Pax",
                "16 - 20 Pax",
                "More than 20 Pax"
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
                "Near Counter",
                "Quiet Area"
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
                            BookTableActivity.this,
                            (view, year, month, day) ->

                                    etDate.setText(
                                            day + "/"
                                                    + (month + 1)
                                                    + "/"
                                                    + year
                                    ),

                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)

                    );

// User hanya boleh pilih hari ini atau tarikh akan datang
            dialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);

            dialog.show();

        });

        // ==========================
        // Time Picker
        // ==========================

        etTime.setOnClickListener(v -> {

            Calendar calendar = Calendar.getInstance();

            TimePickerDialog dialog =
                    new TimePickerDialog(
                            BookTableActivity.this,
                            (view, hour, minute) ->

                                    etTime.setText(
                                            String.format(
                                                    "%02d:%02d",
                                                    hour,
                                                    minute
                                            )
                                    ),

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

            Intent tableIntent = new Intent(
                    BookTableActivity.this,
                    SelectTableActivity.class
            );

            tableIntent.putExtra("cafeName", cafeName);
            tableIntent.putExtra("date", date);
            tableIntent.putExtra("time", time);
            tableIntent.putExtra("guests", person);
            tableIntent.putExtra("area", area);
            tableIntent.putExtra("request", request);

            startActivity(tableIntent);

            finish();
        });
    }
        private void showNotification() {

            Intent intent = new Intent(this, BookingHistoryActivity.class);

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                    Intent.FLAG_ACTIVITY_CLEAR_TASK);

            PendingIntent pendingIntent = PendingIntent.getActivity(
                    this,
                    0,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(this, "booking_channel")
                            .setSmallIcon(R.mipmap.ic_launcher)
                            .setContentTitle("CAFRA")
                            .setContentText("Your booking has been confirmed!")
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

            notificationManager.notify(1, builder.build());;

        }



}