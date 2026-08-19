package com.foodapp.learning;

import java.util.function.Predicate;

public class PremiumOrderCheck {
    public static void main(String[] args) {
        // Predicate to check if order value > 1000
        Predicate<Double> isPremium = (value) -> value > 1000;

        double orderValue = 1250.50;
        
        if (isPremium.test(orderValue)) {
            System.out.println("Order Value: ₹" + orderValue);
            System.out.println("Result: This is a Premium Order!");
        } else {
            System.out.println("Result: Regular Order.");
        }
    }
}
