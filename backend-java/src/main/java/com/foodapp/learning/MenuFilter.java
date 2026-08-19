package com.foodapp.learning;

import java.util.*;
import java.util.stream.*;

public class MenuFilter {
    public static void main(String[] args) {
        List<String> menu = Arrays.asList("Margherita Pizza", "Pasta", "Veg Burger", "Pepperoni Pizza");

        System.out.println("Searching for affordable Pizzas...");
        List<String> results = menu.stream()
            .filter(item -> item.contains("Pizza"))
            .map(String::toUpperCase)
            .collect(Collectors.toList());

        results.forEach(System.out::println);
    }
}
