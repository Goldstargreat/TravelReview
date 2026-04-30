package com.example.travelreview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class TravelAdapter extends RecyclerView.Adapter<TravelAdapter.VH> {

    private final List<TravelItem>    items;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(TravelItem item);
    }

    public TravelAdapter(List<TravelItem> items, OnItemClickListener listener) {
        this.items    = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_travel, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        TravelItem item = items.get(position);
        holder.tvTitle.setText(item.title);
        holder.tvLocation.setText(item.location);
        holder.tvReview.setText(item.review != null ? item.review : "");
        holder.ratingBar.setRating(item.rating);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    // ---------------------------------------------------------------
    // ViewHolder
    // ---------------------------------------------------------------

    static class VH extends RecyclerView.ViewHolder {
        final TextView  tvTitle;
        final TextView  tvLocation;
        final TextView  tvReview;
        final RatingBar ratingBar;

        VH(View v) {
            super(v);
            tvTitle    = v.findViewById(R.id.tv_list_title);
            tvLocation = v.findViewById(R.id.tv_list_location);
            tvReview   = v.findViewById(R.id.tv_list_review);
            ratingBar  = v.findViewById(R.id.list_rating_bar);
        }
    }
}