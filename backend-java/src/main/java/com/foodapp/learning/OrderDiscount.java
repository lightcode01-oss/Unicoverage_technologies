package com.foodapp.learning;

interface Discount {
    double apply(double amount);
}

public class OrderDiscount {
    public static void main(String[] args) {
        // Lambda implementation of Discount interface
        Discount tenPercent = (amount) -> amount * 0.90;

        double billAmount = 500.0;
        double finalAmount = tenPercent.apply(billAmount);

        System.out.println("Original Bill: ₹" + billAmount);
        System.out.println("After 10% Discount: ₹" + finalAmount);
    }
}
