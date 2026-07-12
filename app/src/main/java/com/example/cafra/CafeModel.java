package com.example.cafra;

public class CafeModel {

    private String cafeName;
    private String rating;
    private String address;

    private int image;

    private double latitude;
    private double longitude;

    public CafeModel() {
    }

    public CafeModel(String cafeName,
                     String rating,
                     String address,
                     int image,
                     double latitude,
                     double longitude) {

        this.cafeName = cafeName;
        this.rating = rating;
        this.address = address;
        this.image = image;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getCafeName() {
        return cafeName;
    }

    public String getRating() {
        return rating;
    }

    public String getAddress() {
        return address;
    }

    public int getImage() {
        return image;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

}