package com.example.travelreview;

public class TravelItem {
    int id;
    String title;
    String location;
    float rating;
    String date;
    String review; // 한줄평 필드[cite: 10]

    public TravelItem() {}

    // 매개변수에 review를 추가하고 올바르게 할당하도록 수정[cite: 10]
    public TravelItem(String title, String location, float rating, String date, String review) {
        this.title = title;
        this.location = location;
        this.rating = rating;
        this.date = date;
        this.review = review;
    }
}