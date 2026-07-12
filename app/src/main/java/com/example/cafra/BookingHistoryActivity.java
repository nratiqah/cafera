package com.example.cafra;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;
import android.widget.TextView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Calendar;

public class BookingHistoryActivity extends AppCompatActivity {

    private RecyclerView rvBooking;

    private BookingAdapter adapter;
    private TextView txtUpcoming;
    private TextView txtPast;

    private List<BookingModel> upcomingList;
    private List<BookingModel> pastList;

    private FirebaseFirestore db;

    private FirebaseAuth mAuth;

    // Bottom Navigation
    private LinearLayout navHome;
    private LinearLayout navBooking;
    private LinearLayout navProfile;
    private LinearLayout layoutEmpty;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_history);


        // ==========================
        // Initialize Views
        // ==========================

        rvBooking = findViewById(R.id.rvBooking);
        txtUpcoming = findViewById(R.id.txtUpcoming);
        txtPast = findViewById(R.id.txtPast);
        layoutEmpty = findViewById(R.id.layoutEmpty);

        navHome = findViewById(R.id.navHome);
        navBooking = findViewById(R.id.navBooking);
        navProfile = findViewById(R.id.navProfile);

        upcomingList = new ArrayList<>();
        pastList = new ArrayList<>();

        adapter = new BookingAdapter(upcomingList, false);

        rvBooking.setLayoutManager(new LinearLayoutManager(this));

        rvBooking.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        mAuth = FirebaseAuth.getInstance();

        // ==========================
        // Bottom Navigation
        // ==========================

        navHome.setOnClickListener(v -> {

            startActivity(new Intent(
                    BookingHistoryActivity.this,
                    HomeActivity.class
            ));

            finish();

        });

        navBooking.setOnClickListener(v -> {

            // Already here

        });

        navProfile.setOnClickListener(v -> {

            startActivity(new Intent(
                    BookingHistoryActivity.this,
                    ProfileActivity.class
            ));

        });

        // ==========================
// Load Booking
// ==========================

        loadBookings();

        txtUpcoming.setOnClickListener(v -> {

            adapter = new BookingAdapter(upcomingList, false);
            rvBooking.setAdapter(adapter);

            if (upcomingList.isEmpty()) {

                layoutEmpty.setVisibility(View.VISIBLE);
                rvBooking.setVisibility(View.GONE);

            } else {

                layoutEmpty.setVisibility(View.GONE);
                rvBooking.setVisibility(View.VISIBLE);

            }

        });

        txtPast.setOnClickListener(v -> {

            adapter = new BookingAdapter(pastList, true);
            rvBooking.setAdapter(adapter);

            if (pastList.isEmpty()) {

                layoutEmpty.setVisibility(View.VISIBLE);
                rvBooking.setVisibility(View.GONE);

            } else {

                layoutEmpty.setVisibility(View.GONE);
                rvBooking.setVisibility(View.VISIBLE);

            }

        });
    }
        private void loadBookings() {

            if (mAuth.getCurrentUser() == null)
                return;

            String email = mAuth.getCurrentUser().getEmail();

            db.collection("bookings")
                    .whereEqualTo("email", email)
                    .get()
                    .addOnSuccessListener(queryDocumentSnapshots -> {

                        upcomingList.clear();
                        pastList.clear();

                        for (QueryDocumentSnapshot document : queryDocumentSnapshots) {

                            BookingModel booking =
                                    document.toObject(BookingModel.class);

                            booking.setId(document.getId());

                            try {

                                SimpleDateFormat sdf =
                                        new SimpleDateFormat(
                                                "d/M/yyyy",
                                                Locale.getDefault()
                                        );

                                Date bookingDate = sdf.parse(booking.getDate());

                                Calendar bookingCalendar = Calendar.getInstance();
                                bookingCalendar.setTime(bookingDate);
                                bookingCalendar.set(Calendar.HOUR_OF_DAY, 0);
                                bookingCalendar.set(Calendar.MINUTE, 0);
                                bookingCalendar.set(Calendar.SECOND, 0);
                                bookingCalendar.set(Calendar.MILLISECOND, 0);

                                Calendar todayCalendar = Calendar.getInstance();
                                todayCalendar.set(Calendar.HOUR_OF_DAY, 0);
                                todayCalendar.set(Calendar.MINUTE, 0);
                                todayCalendar.set(Calendar.SECOND, 0);
                                todayCalendar.set(Calendar.MILLISECOND, 0);

                                Date today = todayCalendar.getTime();

                                if (bookingDate.before(today)) {

                                    pastList.add(booking);

                                } else {

                                    upcomingList.add(booking);

                                }

                            } catch (ParseException e) {

                                upcomingList.add(booking);

                            }

                        }

                        adapter = new BookingAdapter(upcomingList, false);
                        rvBooking.setAdapter(adapter);
                        adapter.notifyDataSetChanged();
                        txtUpcoming.performClick();

                    });

        }

}