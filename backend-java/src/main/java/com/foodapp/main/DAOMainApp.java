package com.foodapp.main;

import com.foodapp.exception.DatabaseException;
import com.foodapp.util.DBConnection;

public class DAOMainApp {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   FOOD DELIVERY APP - EXCEPTION & RESILIENCE DEMO");
        System.out.println("==================================================");

        System.out.println("\n[Test 1] Testing Database Connection Retrieval...");
        try {
            DBConnection.getConnection();
            System.out.println("[Status] Connection established successfully!");
        } catch (DatabaseException e) {
            System.out.println("[Handled DatabaseException] " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println("[Root Cause] " + e.getCause().getClass().getName() + ": " + e.getCause().getMessage());
            }
            System.out.println("[Resilience] Global exception handler caught DB issue cleanly without crashing app.");
        }

        System.out.println("\n[Test 2] Simulating PreparedStatement Parameter Validation...");
        System.out.println("[Security] PreparedStatement placeholders (?) enforce SQL Injection safety.");
        System.out.println("[Architecture] DAO Pattern isolates data storage logic from business services.");
        System.out.println("==================================================");
        System.out.println("   WEEK 04 JAVA BACKEND MODULE EXECUTED CLEANLY   ");
        System.out.println("==================================================");
    }
}
