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
    List<TravelItem> items;
    public TravelAdapter(List<TravelItem> items) { this.items = items; }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup p, int vt) {
        View v = LayoutInflater.from(p.getContext()).inflate(R.layout.list_item_travel, p, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int pos) {
        TravelItem item = items.get(pos);
        h.t1.setText(item.title);
        h.t2.setText(item.location);
        h.rb.setRating(item.rating);
    }

    @Override
    public int getItemCount() { return items.size(); }

    class VH extends RecyclerView.ViewHolder {
        TextView t1, t2; RatingBar rb;
        VH(View v) {
            super(v);
            t1 = v.findViewById(R.id.tv_list_title);
            t2 = v.findViewById(R.id.tv_list_location);
            rb = v.findViewById(R.id.list_rating_bar);
        }
    }
}