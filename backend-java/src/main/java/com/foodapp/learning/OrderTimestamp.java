package com.foodapp.learning;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrderTimestamp {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String formattedDate = now.format(formatter);
        System.out.println("Order placed successfully!");
        System.out.println("Current Timestamp: " + formattedDate);
    }
}
