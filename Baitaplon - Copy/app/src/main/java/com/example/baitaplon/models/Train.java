package com.example.baitaplon.models;

import java.io.Serializable;

public class Train implements Serializable {
    private int id;
    private String name;
    private String type; // e.g., "SE1", "Thống Nhất"
    private String departureTime;
    private String arrivalTime;
    private String duration;
    private String departureStation;
    private String arrivalStation;
    private double price;
    private double rating;
    private String seatType;
    private int availableSeats;
    private boolean active;

    public Train() {}

    public Train(String name, String type, String departureTime, String arrivalTime, String duration, String departureStation, String arrivalStation, double price, double rating, String seatType, int availableSeats) {
        this.name = name;
        this.type = type;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.duration = duration;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.price = price;
        this.rating = rating;
        this.seatType = seatType;
        this.availableSeats = availableSeats;
        this.active = true;
    }

    public Train(int id, String name, String type, String departureTime, String arrivalTime, String duration, String departureStation, String arrivalStation, double price, double rating, String seatType, int availableSeats, boolean active) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.duration = duration;
        this.departureStation = departureStation;
        this.arrivalStation = arrivalStation;
        this.price = price;
        this.rating = rating;
        this.seatType = seatType;
        this.availableSeats = availableSeats;
        this.active = active;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }

    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }

    public String getDepartureStation() { return departureStation; }
    public void setDepartureStation(String departureStation) { this.departureStation = departureStation; }

    public String getArrivalStation() { return arrivalStation; }
    public void setArrivalStation(String arrivalStation) { this.arrivalStation = arrivalStation; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getSeatType() { return seatType; }
    public void setSeatType(String seatType) { this.seatType = seatType; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
