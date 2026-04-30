package com.example.travelreview;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.time.LocalDate;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TravelDBHelper  db;
    private TravelAdapter   adapter;
    private List<TravelItem> dataList;

    // 입력 필드
    private EditText etTitle;
    private EditText etLocation;
    private EditText etReview;
    private RatingBar ratingBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // DB 및 리스트 초기화
        db       = new TravelDBHelper(this);
        dataList = db.getAllNotes();

        // RecyclerView 설정
        RecyclerView rv = findViewById(R.id.recycler_view);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TravelAdapter(dataList, this::showItemDialog);
        rv.setAdapter(adapter);

        // 입력 필드 연결
        etTitle    = findViewById(R.id.et_title);
        etLocation = findViewById(R.id.et_location);
        etReview   = findViewById(R.id.et_review);
        ratingBar  = findViewById(R.id.rating_bar);

        // 저장 버튼
        findViewById(R.id.btn_save).setOnClickListener(v -> saveItem());
    }

    // ---------------------------------------------------------------
    // 저장
    // ---------------------------------------------------------------

    private void saveItem() {
        String title = etTitle.getText().toString().trim();
        if (title.isEmpty()) {
            etTitle.setError("관광지 이름을 입력해주세요");
            return;
        }

        String today = LocalDate.now().toString(); // yyyy-MM-dd 형식 자동 생성

        TravelItem item = new TravelItem(
                title,
                etLocation.getText().toString().trim(),
                ratingBar.getRating(),
                today,
                etReview.getText().toString().trim()
        );

        db.addNote(item);
        refreshList();
        clearInputs();
    }

    // ---------------------------------------------------------------
    // 아이템 클릭 → 수정 / 삭제 선택
    // ---------------------------------------------------------------

    private void showItemDialog(TravelItem item) {
        new AlertDialog.Builder(this)
                .setTitle(item.title)
                .setItems(new String[]{"수정", "삭제"}, (dialog, which) -> {
                    if (which == 0) showUpdateDialog(item);
                    else            showDeleteConfirm(item);
                })
                .show();
    }

    // ---------------------------------------------------------------
    // 수정 다이얼로그 (제목 / 지역 / 한줄평 / 별점 모두 수정 가능)
    // ---------------------------------------------------------------

    private void showUpdateDialog(TravelItem item) {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 40, 50, 10);

        EditText etT = new EditText(this);
        etT.setHint("관광지 이름");
        etT.setText(item.title);
        layout.addView(etT);

        EditText etL = new EditText(this);
        etL.setHint("지역");
        etL.setText(item.location);
        layout.addView(etL);

        EditText etR = new EditText(this);
        etR.setHint("한줄평 (140자 이내)");
        etR.setFilters(new android.text.InputFilter[]{
                new android.text.InputFilter.LengthFilter(140)});
        etR.setText(item.review);
        layout.addView(etR);

        RatingBar rb = new RatingBar(this);
        rb.setNumStars(5);
        rb.setStepSize(0.5f);
        rb.setRating(item.rating);
        layout.addView(rb);

        new AlertDialog.Builder(this)
                .setTitle("수정하기")
                .setView(layout)
                .setPositiveButton("저장", (dialog, which) -> {
                    item.title    = etT.getText().toString().trim();
                    item.location = etL.getText().toString().trim();
                    item.review   = etR.getText().toString().trim();
                    item.rating   = rb.getRating();
                    db.updateNote(item);
                    refreshList();
                })
                .setNegativeButton("취소", null)
                .show();
    }

    // ---------------------------------------------------------------
    // 삭제 확인 다이얼로그
    // ---------------------------------------------------------------

    private void showDeleteConfirm(TravelItem item) {
        new AlertDialog.Builder(this)
                .setTitle("삭제 확인")
                .setMessage("\"" + item.title + "\" 기록을 삭제하시겠습니까?")
                .setPositiveButton("삭제", (dialog, which) -> {
                    db.deleteNote(item.id);
                    refreshList();
                })
                .setNegativeButton("취소", null)
                .show();
    }

    // ---------------------------------------------------------------
    // 유틸
    // ---------------------------------------------------------------

    private void refreshList() {
        dataList.clear();
        dataList.addAll(db.getAllNotes());
        adapter.notifyDataSetChanged();
    }

    private void clearInputs() {
        etTitle.setText("");
        etLocation.setText("");
        etReview.setText("");
        ratingBar.setRating(0);
    }
}