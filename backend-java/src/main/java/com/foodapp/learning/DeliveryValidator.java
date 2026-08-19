package com.foodapp.learning;

public class DeliveryValidator {
    public static void main(String[] args) {
        double deliveryDistanceKm = 6.5;
        double maxDeliveryRadius = 5.0;

        System.out.println("Checking delivery feasibility...");
        if (deliveryDistanceKm <= maxDeliveryRadius) {
            System.out.println("Delivery Accepted. Driver is on the way!");
        } else {
            System.out.println("Delivery Rejected. Out of service area.");
        }
    }
}
