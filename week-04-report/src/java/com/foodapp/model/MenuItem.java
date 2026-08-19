package com.foodapp.model;

import java.io.Serializable;

/**
 * MenuItem entity representing a food item in the Food Delivery Application catalog.
 * Week 04 - Data Access Object (DAO) Pattern implementation.
 */
public class MenuItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private int itemId;
    private String name;
    private String category;
    private double price;
    private boolean isAvailable;
    private double rating;

    // Default Constructor
    public MenuItem() {}

    // Parameterized Constructor (without ID for auto-increment inserts)
    public MenuItem(String name, String category, double price, boolean isAvailable, double rating) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.isAvailable = isAvailable;
        this.rating = rating;
    }

    // Full Parameterized Constructor
    public MenuItem(int itemId, String name, String category, double price, boolean isAvailable, double rating) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.isAvailable = isAvailable;
        this.rating = rating;
    }

    // Getters and Setters
    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    @Override
    public String toString() {
        return String.format("MenuItem [ID=%d, Name='%s', Category='%s', Price=₹%.2f, Available=%b, Rating=%.1f]",
                itemId, name, category, price, isAvailable, rating);
    }
}
