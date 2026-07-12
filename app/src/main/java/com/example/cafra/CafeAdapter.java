package com.example.cafra;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CafeAdapter extends RecyclerView.Adapter<CafeAdapter.CafeViewHolder> {

    private Context context;
    private List<CafeModel> cafeList;

    public CafeAdapter(Context context, List<CafeModel> cafeList) {
        this.context = context;
        this.cafeList = cafeList;
    }

    @NonNull
    @Override
    public CafeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_cafe, parent, false);

        return new CafeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CafeViewHolder holder, int position) {

        CafeModel cafe = cafeList.get(position);

        holder.imgCafe.setImageResource(cafe.getImage());

        holder.txtCafeName.setText(cafe.getCafeName());

        holder.txtAddress.setText(cafe.getAddress());

        holder.txtRating.setText("⭐ " + cafe.getRating());

        holder.layoutCafe.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    CafeDetailsActivity.class
            );

            intent.putExtra("cafeName", cafe.getCafeName());
            intent.putExtra("rating", cafe.getRating());
            intent.putExtra("address", cafe.getAddress());
            intent.putExtra("image", cafe.getImage());
            intent.putExtra("latitude", cafe.getLatitude());
            intent.putExtra("longitude", cafe.getLongitude());

            context.startActivity(intent);

        });

    }

    @Override
    public int getItemCount() {
        return cafeList.size();
    }

    public void updateList(List<CafeModel> newList) {

        cafeList.clear();

        cafeList.addAll(newList);

        notifyDataSetChanged();

    }

    static class CafeViewHolder extends RecyclerView.ViewHolder {

        ImageView imgCafe;

        TextView txtCafeName;
        TextView txtAddress;
        TextView txtRating;

        LinearLayout layoutCafe;

        public CafeViewHolder(@NonNull View itemView) {
            super(itemView);

            imgCafe = itemView.findViewById(R.id.imgCafe);

            txtCafeName = itemView.findViewById(R.id.txtCafeName);
            txtAddress = itemView.findViewById(R.id.txtAddress);
            txtRating = itemView.findViewById(R.id.txtRating);

            layoutCafe = (LinearLayout) itemView;

        }

    }

}