package com.example.btldulichmobile.models;

import com.google.gson.annotations.SerializedName;

public class Deal {
    @SerializedName("id")
    private String id;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("image")
    private String image;
    
    @SerializedName("discount")
    private int discount;
    
    @SerializedName("dealType")
    private String dealType;
    
    @SerializedName("description")
    private String description;
    
    @SerializedName("code")
    private String code;
    
    @SerializedName("maxSavings")
    private String maxSavings;
    
    @SerializedName("validUntil")
    private String validUntil;

    public Deal() {}

    public Deal(String id, String title, String image, int discount, 
               String dealType, String description, String code, 
               String maxSavings, String validUntil) {
        this.id = id;
        this.title = title;
        this.image = image;
        this.discount = discount;
        this.dealType = dealType;
        this.description = description;
        this.code = code;
        this.maxSavings = maxSavings;
        this.validUntil = validUntil;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }

    public String getDealType() { return dealType; }
    public void setDealType(String dealType) { this.dealType = dealType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getMaxSavings() { return maxSavings; }
    public void setMaxSavings(String maxSavings) { this.maxSavings = maxSavings; }

    public String getValidUntil() { return validUntil; }
    public void setValidUntil(String validUntil) { this.validUntil = validUntil; }
}
