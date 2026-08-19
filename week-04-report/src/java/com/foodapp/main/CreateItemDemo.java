package com.foodapp.main;

import com.foodapp.dao.MenuItemDAO;
import com.foodapp.dao.MenuItemDAOImpl;
import com.foodapp.model.MenuItem;

public class CreateItemDemo {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   FOOD DELIVERY APP - DAO CREATE OPERATION (INSERT)  ");
        System.out.println("==================================================");

        MenuItemDAO dao = new MenuItemDAOImpl();

        MenuItem newItem1 = new MenuItem("Veg Supreme Burger", "Burgers", 189.00, true, 4.6);
        MenuItem newItem2 = new MenuItem("Chocolate Lava Cake", "Desserts", 129.00, true, 4.9);

        System.out.println("\n[Action] Inserting new menu item: " + newItem1.getName());
        boolean success1 = dao.addItem(newItem1);
        System.out.println("[Result] Insert Status: " + (success1 ? "SUCCESS" : "FAILED"));
        System.out.println("[Details] " + newItem1);

        System.out.println("\n[Action] Inserting new menu item: " + newItem2.getName());
        boolean success2 = dao.addItem(newItem2);
        System.out.println("[Result] Insert Status: " + (success2 ? "SUCCESS" : "FAILED"));
        System.out.println("[Details] " + newItem2);
    }
}
