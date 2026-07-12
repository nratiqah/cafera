package com.example.cafra;

public class BookingModel {

    private String id;
    private String cafeName;
    private String date;
    private String time;
    private String person;
    private String table;
    private String area;
    private String request;
    private String status;
    private String email;
    private int image;
    private String address;

    // Empty constructor (Required by Firestore)
    public BookingModel() {
    }

    public BookingModel(String id,
                        String cafeName,
                        String date,
                        String time,
                        String person,
                        String table,
                        String area,
                        String request,
                        String status,
                        String email,
                        int image,
                        String address) {

        this.id = id;
        this.cafeName = cafeName;
        this.date = date;
        this.time = time;
        this.person = person;
        this.table = table;
        this.area = area;
        this.request = request;
        this.status = status;
        this.email = email;
        this.image = image;
        this.address = address;
    }

    // Getter & Setter

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCafeName() {
        return cafeName;
    }

    public void setCafeName(String cafeName) {
        this.cafeName = cafeName;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPerson() {
        return person;
    }

    public void setPerson(String person) {
        this.person = person;
    }

    public String getTable() {
        return table;
    }

    public void setTable(String table) {
        this.table = table;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

}