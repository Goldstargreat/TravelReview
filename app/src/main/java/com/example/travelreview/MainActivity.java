package com.example.travelreview;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    TravelDBHelper db;
    TravelAdapter adapter;
    List<TravelItem> dataList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new TravelDBHelper(this);
        dataList = db.getAllNotes();

        RecyclerView rv = findViewById(R.id.recycler_view);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TravelAdapter(dataList);
        rv.setAdapter(adapter);

        EditText etTitle = findViewById(R.id.et_title);
        EditText etLoc = findViewById(R.id.et_location);
        RatingBar rb = findViewById(R.id.rating_bar);
        Button btn = findViewById(R.id.btn_save);

        btn.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            if(!title.isEmpty()){
                db.addNote(new TravelItem(title, etLoc.getText().toString(), rb.getRating(), "2026-04-30"));
                dataList.clear();
                dataList.addAll(db.getAllNotes());
                adapter.notifyDataSetChanged();
                etTitle.setText(""); etLoc.setText(""); rb.setRating(0);
            }
        });
    }
}