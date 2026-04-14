package com.example.btldulichmobile.models;

import com.google.gson.annotations.SerializedName;

public class Booking {
    @SerializedName("id")
    private String id;
    
    @SerializedName("bookingType")
    private String bookingType;
    
    @SerializedName("itemId")
    private String itemId;
    
    @SerializedName("itemName")
    private String itemName;
    
    @SerializedName("image")
    private String image;
    
    @SerializedName("bookingDate")
    private String bookingDate;
    
    @SerializedName("checkInDate")
    private String checkInDate;
    
    @SerializedName("checkOutDate")
    private String checkOutDate;
    
    @SerializedName("totalPrice")
    private double totalPrice;
    
    @SerializedName("status")
    private String status;
    
    @SerializedName("guests")
    private int guests;

    public Booking() {}

    public Booking(String id, String bookingType, String itemId, 
                  String itemName, String image, String bookingDate, 
                  String checkInDate, String checkOutDate, double totalPrice, 
                  String status, int guests) {
        this.id = id;
        this.bookingType = bookingType;
        this.itemId = itemId;
        this.itemName = itemName;
        this.image = image;
        this.bookingDate = bookingDate;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.guests = guests;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getBookingType() { return bookingType; }
    public void setBookingType(String bookingType) { this.bookingType = bookingType; }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }

    public String getCheckInDate() { return checkInDate; }
    public void setCheckInDate(String checkInDate) { this.checkInDate = checkInDate; }

    public String getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(String checkOutDate) { this.checkOutDate = checkOutDate; }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) { this.totalPrice = totalPrice; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public int getGuests() { return guests; }
    public void setGuests(int guests) { this.guests = guests; }
}
