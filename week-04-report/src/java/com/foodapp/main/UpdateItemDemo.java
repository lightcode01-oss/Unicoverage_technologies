package com.foodapp.main;

import com.foodapp.dao.MenuItemDAO;
import com.foodapp.dao.MenuItemDAOImpl;
import com.foodapp.model.MenuItem;

public class UpdateItemDemo {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   FOOD DELIVERY APP - DAO UPDATE OPERATION (UPDATE)");
        System.out.println("==================================================");

        MenuItemDAO dao = new MenuItemDAOImpl();
        int targetId = 101;

        System.out.println("\n[Action] Fetching original item details for ID: " + targetId);
        MenuItem item = dao.getItemById(targetId);
        System.out.println("[Before Update] " + item);

        if (item != null) {
            System.out.println("\n[Action] Modifying price to ₹329.00 and rating to 4.8...");
            item.setPrice(329.00);
            item.setRating(4.8);

            boolean updated = dao.updateItem(item);
            System.out.println("[Result] Update Status: " + (updated ? "SUCCESS" : "FAILED"));

            MenuItem updatedItem = dao.getItemById(targetId);
            System.out.println("[After Update]  " + updatedItem);
        }
    }
}
