package com.example.baitaplon.models;

import java.io.Serializable;

public class AdminService implements Serializable {
    private String id;
    private String name;
    private String supplier;
    private double price;
    private int currentSlots;
    private int maxSlots;
    private String type; // TOUR, HOTEL, FLIGHT, TRAIN
    private String imageUrl;
    private boolean isActive;

    public AdminService(String id, String name, String supplier, double price, int currentSlots, int maxSlots, String type, String imageUrl, boolean isActive) {
        this.id = id;
        this.name = name;
        this.supplier = supplier;
        this.price = price;
        this.currentSlots = currentSlots;
        this.maxSlots = maxSlots;
        this.type = type;
        this.imageUrl = imageUrl;
        this.isActive = isActive;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getSupplier() { return supplier; }
    public double getPrice() { return price; }
    public int getCurrentSlots() { return currentSlots; }
    public int getMaxSlots() { return maxSlots; }
    public String getType() { return type; }
    public String getImageUrl() { return imageUrl; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
