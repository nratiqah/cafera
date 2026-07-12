package com.example.cafra;

public class FavouriteModel {

    private String id;
    private String email;
    private String cafeName;
    private String rating;
    private String address;

    private int image;

    private double latitude;
    private double longitude;

    // Empty constructor (Required for Firestore)
    public FavouriteModel() {
    }

    // Full constructor
    public FavouriteModel(String id,
                          String email,
                          String cafeName,
                          String rating,
                          String address,
                          int image,
                          double latitude,
                          double longitude) {

        this.id = id;
        this.email = email;
        this.cafeName = cafeName;
        this.rating = rating;
        this.address = address;
        this.image = image;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // ==========================
    // Getter
    // ==========================

    public String getId() {
        return id;
    }

    public String getEmail() {
        return email;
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

    // ==========================
    // Setter
    // ==========================

    public void setId(String id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCafeName(String cafeName) {
        this.cafeName = cafeName;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

}