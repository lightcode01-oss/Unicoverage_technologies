package com.foodapp.learning;

public class OrderProcessor {
    public static void main(String[] args) {
        int totalOrders = 5;
        
        System.out.println("Processing daily orders...");
        for (int i = 1; i <= totalOrders; i++) {
            System.out.println("Order #" + i + " is being prepared.");
        }
        System.out.println("All orders processed successfully!");
    }
}
