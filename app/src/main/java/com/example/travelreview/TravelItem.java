package com.example.travelreview;

public class TravelItem {
    int id;
    String title;
    String location;
    float rating;
    String date;

    public TravelItem() {}
    public TravelItem(String title, String location, float rating, String date) {
        this.title = title;
        this.location = location;
        this.rating = rating;
        this.date = date;
    }
}