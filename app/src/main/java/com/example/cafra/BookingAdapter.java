package com.example.cafra;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.TextView;
import android.graphics.Color;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private List<BookingModel> bookingList;

    private boolean isPastBooking;

    public BookingAdapter(List<BookingModel> bookingList, boolean isPastBooking) {

        this.bookingList = bookingList;
        this.isPastBooking = isPastBooking;

    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);

        return new BookingViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {

        BookingModel booking = bookingList.get(position);

        holder.btnViewDetails.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(),
                    BookingDetailsActivity.class
            );

            intent.putExtra("bookingId", booking.getId());
            intent.putExtra("cafeName", booking.getCafeName());
            intent.putExtra("date", booking.getDate());
            intent.putExtra("time", booking.getTime());
            intent.putExtra("person", booking.getPerson());
            intent.putExtra("table", booking.getTable());
            intent.putExtra("area", booking.getArea());
            intent.putExtra("request", booking.getRequest());
            intent.putExtra("status", booking.getStatus());

            v.getContext().startActivity(intent);

        });

        holder.txtCafeName.setText(booking.getCafeName());
        holder.txtAddress.setText(booking.getArea());
        holder.txtDate.setText(booking.getDate());
        holder.txtTime.setText(booking.getTime());
        holder.txtPerson.setText(booking.getPerson());
        holder.txtTable.setText(booking.getTable());
        if (isPastBooking) {

            holder.txtStatus.setText("Expired");
            holder.txtStatus.setTextColor(Color.GRAY);

        } else {

            holder.txtStatus.setText("Confirmed");
            holder.txtStatus.setTextColor(Color.parseColor("#2E7D32"));

        }

        switch (booking.getCafeName()) {

            case "Cafe Deli":
                holder.imgCafe.setImageResource(R.drawable.cafe_deli);
                break;

            case "Arest":
                holder.imgCafe.setImageResource(R.drawable.cafe_arest);
                break;

            case "Cafe Pokok":
                holder.imgCafe.setImageResource(R.drawable.cafe_pokok);
                break;

            case "2Block":
                holder.imgCafe.setImageResource(R.drawable.two_block);
                break;

            case "Brew & Beans":
                holder.imgCafe.setImageResource(R.drawable.brew_and_beans);
                break;

            case "Starbucks":
                holder.imgCafe.setImageResource(R.drawable.starbucks);
                break;

            case "ZUS Coffee":
                holder.imgCafe.setImageResource(R.drawable.zus_coffee);
                break;

            default:
                holder.imgCafe.setImageResource(R.drawable.kopi_pokok);
                break;

        }

    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {

        ImageView imgCafe;

        TextView txtCafeName;
        TextView txtAddress;
        TextView txtDate;
        TextView txtTime;
        TextView txtPerson;
        TextView txtTable;
        TextView txtStatus;

        Button btnViewDetails;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);

            imgCafe = itemView.findViewById(R.id.imgCafe);

            txtCafeName = itemView.findViewById(R.id.txtCafeName);
            txtAddress = itemView.findViewById(R.id.txtAddress);
            txtDate = itemView.findViewById(R.id.txtDate);
            txtTime = itemView.findViewById(R.id.txtTime);
            txtPerson = itemView.findViewById(R.id.txtPerson);
            txtTable = itemView.findViewById(R.id.txtTable);
            txtStatus = itemView.findViewById(R.id.txtStatus);

            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
        }

    }

}