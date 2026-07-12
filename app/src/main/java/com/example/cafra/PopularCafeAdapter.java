package com.example.cafra;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PopularCafeAdapter extends RecyclerView.Adapter<PopularCafeAdapter.CafeViewHolder> {

    private Context context;
    private List<CafeModel> cafeList;

    public PopularCafeAdapter(Context context, List<CafeModel> cafeList) {
        this.context = context;
        this.cafeList = cafeList;
    }

    @NonNull
    @Override
    public CafeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_popular_cafe, parent, false);

        return new CafeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CafeViewHolder holder, int position) {

        CafeModel cafe = cafeList.get(position);

        holder.imgCafe.setImageResource(cafe.getImage());
        holder.txtCafeName.setText(cafe.getCafeName());
        holder.txtAddress.setText(cafe.getAddress());
        holder.txtRating.setText("⭐ " + cafe.getRating());

        View.OnClickListener openDetails = v -> {

            Intent intent = new Intent(context, CafeDetailsActivity.class);

            intent.putExtra("cafeName", cafe.getCafeName());
            intent.putExtra("rating", cafe.getRating());
            intent.putExtra("address", cafe.getAddress());
            intent.putExtra("image", cafe.getImage());
            intent.putExtra("latitude", cafe.getLatitude());
            intent.putExtra("longitude", cafe.getLongitude());

            context.startActivity(intent);

        };

        holder.layoutCafe.setOnClickListener(openDetails);

        holder.btnBookNow.setOnClickListener(openDetails);

    }

    @Override
    public int getItemCount() {
        return cafeList.size();
    }

    public static class CafeViewHolder extends RecyclerView.ViewHolder {

        CardView layoutCafe;

        ImageView imgCafe;
        TextView txtCafeName;
        TextView txtAddress;
        TextView txtRating;

        Button btnBookNow;

        public CafeViewHolder(@NonNull View itemView) {
            super(itemView);

            layoutCafe = itemView.findViewById(R.id.layoutCafe);

            imgCafe = itemView.findViewById(R.id.imgCafe);

            txtCafeName = itemView.findViewById(R.id.txtCafeName);
            txtAddress = itemView.findViewById(R.id.txtAddress);
            txtRating = itemView.findViewById(R.id.txtRating);

            btnBookNow = itemView.findViewById(R.id.btnBookNow);
        }
    }
}