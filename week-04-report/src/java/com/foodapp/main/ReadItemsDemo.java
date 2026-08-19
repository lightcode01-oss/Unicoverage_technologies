package com.foodapp.main;

import java.util.List;
import com.foodapp.dao.MenuItemDAO;
import com.foodapp.dao.MenuItemDAOImpl;
import com.foodapp.model.MenuItem;

public class ReadItemsDemo {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   FOOD DELIVERY APP - DAO READ OPERATION (SELECT)  ");
        System.out.println("==================================================");

        MenuItemDAO dao = new MenuItemDAOImpl();

        System.out.println("\n[Action] Fetching Single Item by ID: 101");
        MenuItem item = dao.getItemById(101);
        if (item != null) {
            System.out.println("[Found] " + item);
        } else {
            System.out.println("[Not Found] Item ID 101 does not exist.");
        }

        System.out.println("\n[Action] Fetching All Menu Items from Catalog:");
        List<MenuItem> allItems = dao.getAllItems();
        int count = 1;
        for (MenuItem m : allItems) {
            System.out.printf("  %d. %s (Cat: %s) - ₹%.2f [Rating: %.1f]\n",
                count++, m.getName(), m.getCategory(), m.getPrice(), m.getRating());
        }
        System.out.println("Total Catalog Size: " + allItems.size() + " items.");
    }
}
