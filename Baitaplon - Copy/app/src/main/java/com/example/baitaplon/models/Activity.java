package com.example.baitaplon.models;

import com.google.gson.annotations.SerializedName;

public class Activity {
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

    @SerializedName("category")
    private String category;

    @SerializedName("originalPrice")
    private double originalPrice;

    @SerializedName("price")
    private double price;

    @SerializedName("discount")
    private int discount;

    @SerializedName("duration")
    private String duration;

    @SerializedName("rating")
    private double rating;

    @SerializedName("reviews")
    private int reviewCount;

    private boolean active = true;

    public Activity() {}

    public Activity(String id, String name, String location, String image,
                    String description, String category, double originalPrice,
                    double price, int discount, String duration,
                    double rating, int reviewCount) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.image = image;
        this.description = description;
        this.category = category;
        this.originalPrice = originalPrice;
        this.price = price;
        this.discount = discount;
        this.duration = duration;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.active = true;
    }

    // Getters and Setters
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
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

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(double originalPrice) { this.originalPrice = originalPrice; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public int getReviewCount() { return reviewCount; }
    public void setReviewCount(int reviewCount) { this.reviewCount = reviewCount; }

    @Override
    public String toString() {
        return "Activity{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", category='" + category + '\'' +
                ", price=" + price +
                ", originalPrice=" + originalPrice +
                ", discount=" + discount +
                ", duration='" + duration + '\'' +
                ", rating=" + rating +
                ", reviewCount=" + reviewCount +
                ", active=" + active +
                '}';
    }
}
