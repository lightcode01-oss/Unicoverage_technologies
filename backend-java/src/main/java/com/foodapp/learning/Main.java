package com.foodapp.learning;

class Restaurant {
    String name;
    double rating;

    public Restaurant(String name, double rating) {
        this.name = name;
        this.rating = rating;
    }

    public void displayInfo() {
        System.out.println("Restaurant: " + name + " | Rating: " + rating);
    }
}

public class Main {
    public static void main(String[] args) {
        Restaurant myRestaurant = new Restaurant("Spicy Kitchen", 4.5);
        myRestaurant.displayInfo();
    }
}
