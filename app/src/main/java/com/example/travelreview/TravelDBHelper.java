package com.example.travelreview;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class TravelDBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME    = "TravelLog.db";
    private static final int    DB_VERSION = 2;
    private static final String TABLE      = "travel_notes";

    public TravelDBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (" +
                "id       INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title    TEXT, " +
                "location TEXT, " +
                "rating   REAL, " +
                "date     TEXT, " +
                "review   TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    /** 새 여행 기록 추가 */
    public void addNote(TravelItem item) {
        SQLiteDatabase db = getWritableDatabase();
        db.insert(TABLE, null, toContentValues(item, false));
    }

    /** 기존 여행 기록 수정 */
    public void updateNote(TravelItem item) {
        SQLiteDatabase db = getWritableDatabase();
        db.update(TABLE, toContentValues(item, false), "id=?",
                new String[]{String.valueOf(item.id)});
    }

    /** 전체 여행 기록 조회 (최신순) */
    public List<TravelItem> getAllNotes() {
        List<TravelItem> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.rawQuery("SELECT * FROM " + TABLE + " ORDER BY id DESC", null);
        while (c.moveToNext()) {
            TravelItem item = new TravelItem();
            item.id       = c.getInt(c.getColumnIndexOrThrow("id"));
            item.title    = c.getString(c.getColumnIndexOrThrow("title"));
            item.location = c.getString(c.getColumnIndexOrThrow("location"));
            item.rating   = c.getFloat(c.getColumnIndexOrThrow("rating"));
            item.date     = c.getString(c.getColumnIndexOrThrow("date"));
            item.review   = c.getString(c.getColumnIndexOrThrow("review"));
            list.add(item);
        }
        c.close();
        return list;
    }

    /** 여행 기록 삭제 */
    public void deleteNote(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE, "id=?", new String[]{String.valueOf(id)});
    }

    // ---------------------------------------------------------------
    // 내부 헬퍼
    // ---------------------------------------------------------------

    /** TravelItem → ContentValues 변환 (id 제외) */
    private ContentValues toContentValues(TravelItem item, boolean includeId) {
        ContentValues cv = new ContentValues();
        if (includeId) cv.put("id", item.id);
        cv.put("title",    item.title);
        cv.put("location", item.location);
        cv.put("rating",   item.rating);
        cv.put("date",     item.date);
        cv.put("review",   item.review);
        return cv;
    }
}