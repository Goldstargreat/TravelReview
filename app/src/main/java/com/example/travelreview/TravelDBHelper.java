package com.example.travelreview;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class TravelDBHelper extends SQLiteOpenHelper {
    public TravelDBHelper(Context context) {
        super(context, "TravelLog.db", null, 2); // 버전 2 업그레이드 반영[cite: 9]
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // review 컬럼을 포함한 테이블 생성[cite: 9]
        db.execSQL("CREATE TABLE travel_notes (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, location TEXT, rating REAL, date TEXT, review TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int old, int n) {
        db.execSQL("DROP TABLE IF EXISTS travel_notes");
        onCreate(db);
    }

    public void addNote(TravelItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues v = new ContentValues();
        v.put("title", item.title);
        v.put("location", item.location);
        v.put("rating", item.rating);
        v.put("date", item.date);
        v.put("review", item.review); // review 데이터 추가[cite: 9]
        db.insert("travel_notes", null, v);
    }

    public List<TravelItem> getAllNotes() {
        List<TravelItem> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM travel_notes ORDER BY id DESC", null);
        if (c.moveToFirst()) {
            do {
                TravelItem item = new TravelItem();
                item.id = c.getInt(0);
                item.title = c.getString(1);
                item.location = c.getString(2);
                item.rating = c.getFloat(3);
                item.date = c.getString(4);
                item.review = c.getString(5); // review 데이터 로드[cite: 9]
                list.add(item);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public void deleteNote(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("travel_notes", "id=?", new String[]{String.valueOf(id)});
    }
}