package com.example.travelreview;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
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
        dataList = db.getAllNotes(); // DB에서 데이터 로드[cite: 7]

        RecyclerView rv = findViewById(R.id.recycler_view);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new TravelAdapter(dataList, item -> {
            new AlertDialog.Builder(this)
                    .setTitle(item.title)
                    .setItems(new String[]{"수정", "삭제"}, (dialog, which) -> {
                        if (which == 0) showUpdateDialog(item);
                        else {
                            db.deleteNote(item.id);
                            refreshList(); // UI 갱신[cite: 7]
                        }
                    }).show();
        });
        rv.setAdapter(adapter);

        EditText etTitle = findViewById(R.id.et_title);
        EditText etLoc = findViewById(R.id.et_location);
        EditText etReview = findViewById(R.id.et_review);
        RatingBar rb = findViewById(R.id.rating_bar);

        findViewById(R.id.btn_save).setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String review = etReview.getText().toString();
            if(!title.isEmpty()){
                // 5개 인자를 받는 수정된 생성자 호출[cite: 7]
                db.addNote(new TravelItem(title, etLoc.getText().toString(), rb.getRating(), "2026-04-30", review));
                refreshList();
                // 입력 필드 초기화[cite: 7]
                etTitle.setText(""); etLoc.setText(""); etReview.setText(""); rb.setRating(0);
            }
        });
    }

    private void refreshList() {
        dataList.clear();
        dataList.addAll(db.getAllNotes());
        adapter.notifyDataSetChanged(); // 변경 사항 반영[cite: 7]
    }

    private void showUpdateDialog(TravelItem item) {
        Toast.makeText(this, "수정 모드: " + item.title, Toast.LENGTH_SHORT).show();
    }
}