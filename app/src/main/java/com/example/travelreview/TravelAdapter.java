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
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(TravelItem item);
    }

    public TravelAdapter(List<TravelItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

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
        h.tr.setText(item.review); // 한줄평 세팅[cite: 8]
        h.rb.setRating(item.rating);
        h.itemView.setOnClickListener(v -> listener.onItemClick(item));
    }

    @Override
    public int getItemCount() { return items.size(); }

    class VH extends RecyclerView.ViewHolder {
        TextView t1, t2, tr; // tr 변수 사용[cite: 8]
        RatingBar rb;
        VH(View v) {
            super(v);
            t1 = v.findViewById(R.id.tv_list_title);
            t2 = v.findViewById(R.id.tv_list_location);
            tr = v.findViewById(R.id.tv_list_review); // 레이아웃 ID 연결[cite: 8]
            rb = v.findViewById(R.id.list_rating_bar);
        }
    }
}