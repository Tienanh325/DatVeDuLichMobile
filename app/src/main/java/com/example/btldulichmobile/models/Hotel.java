package com.example.btldulichmobile.models;

import com.google.gson.annotations.SerializedName;

public class Hotel {
    @SerializedName("id")
    private String id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("location")
    private String location;
    
    @SerializedName("image")
    private String image;
    
    @SerializedName("description")
    private String description;
    
    @SerializedName("originalPrice")
    private double originalPrice;
    
    @SerializedName("price")
    private double price;
    
    @SerializedName("discount")
    private int discount;
    
    @SerializedName("rating")
    private double rating;
    
    @SerializedName("reviews")
    private int reviewCount;
    
    @SerializedName("address")
    private String address;

    public Hotel() {}

    public Hotel(String id, String name, String location, String image, 
                 String description, double originalPrice, double price, 
                 int discount, double rating, int reviewCount, String address) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.image = image;
        this.description = description;
        this.originalPrice = originalPrice;
        this.price = price;
        this.discount = discount;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.address = address;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(double originalPrice) { this.originalPrice = originalPrice; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getReviewCount() { return reviewCount; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
