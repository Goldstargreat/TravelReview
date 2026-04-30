package com.example.travelreview;

public class TravelItem {
    int id;
    String title;
    String location;
    float rating;
    String date;
    String review;

    public TravelItem() {}

    public TravelItem(String title, String location, float rating, String date, String review) {
        this.title = title;
        this.location = location;
        this.rating = rating;
        this.date = date;
        this.review = review;
    }
}