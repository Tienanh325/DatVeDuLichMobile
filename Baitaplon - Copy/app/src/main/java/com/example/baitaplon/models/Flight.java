package com.example.baitaplon.models;

import com.google.gson.annotations.SerializedName;

public class Flight {
    @SerializedName("id")
    private String id;

    @SerializedName("airlineName")
    private String airlineName;

    @SerializedName("departureCity")
    private String departureCity;

    @SerializedName("arrivalCity")
    private String arrivalCity;

    @SerializedName("departureTime")
    private String departureTime;

    @SerializedName("arrivalTime")
    private String arrivalTime;

    @SerializedName("duration")
    private String duration;

    @SerializedName("originalPrice")
    private double originalPrice;

    @SerializedName("price")
    private double price;

    @SerializedName("discount")
    private int discount;

    @SerializedName("departureDate")
    private String departureDate;

    @SerializedName("stops")
    private int stops;

    @SerializedName("isActive")
    private boolean active;

    public Flight() {}

    public Flight(String id, String airlineName, String departureCity,
                  String arrivalCity, String departureTime, String arrivalTime,
                  String duration, double originalPrice, double price,
                  int discount, String departureDate, int stops) {
        this(id, airlineName, departureCity, arrivalCity, departureTime, arrivalTime,
                duration, originalPrice, price, discount, departureDate, stops, true);
    }

    public Flight(String id, String airlineName, String departureCity,
                  String arrivalCity, String departureTime, String arrivalTime,
                  String duration, double originalPrice, double price,
                  int discount, String departureDate, int stops, boolean active) {
        this.id = id;
        this.airlineName = airlineName;
        this.departureCity = departureCity;
        this.arrivalCity = arrivalCity;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.duration = duration;
        this.originalPrice = originalPrice;
        this.price = price;
        this.discount = discount;
        this.departureDate = departureDate;
        this.stops = stops;
        this.active = active;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAirlineName() { return airlineName; }
    public void setAirlineName(String airlineName) { this.airlineName = airlineName; }

    public String getDepartureCity() { return departureCity; }
    public void setDepartureCity(String departureCity) { this.departureCity = departureCity; }

    public String getArrivalCity() { return arrivalCity; }
    public void setArrivalCity(String arrivalCity) { this.arrivalCity = arrivalCity; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public double getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(double originalPrice) { this.originalPrice = originalPrice; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }

    public String getDepartureDate() { return departureDate; }
    public void setDepartureDate(String departureDate) { this.departureDate = departureDate; }

    public int getStops() { return stops; }
    public void setStops(int stops) { this.stops = stops; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
