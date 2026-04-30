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
        super(context, "TravelLog.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE travel_notes (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT, location TEXT, rating REAL, date TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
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
        db.insert("travel_notes", null, v);
        db.close();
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
                list.add(item);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }
}