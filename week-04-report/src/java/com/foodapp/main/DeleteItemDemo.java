package com.foodapp.main;

import java.util.List;
import com.foodapp.dao.MenuItemDAO;
import com.foodapp.dao.MenuItemDAOImpl;
import com.foodapp.model.MenuItem;

public class DeleteItemDemo {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   FOOD DELIVERY APP - DAO DELETE OPERATION (DELETE)");
        System.out.println("==================================================");

        MenuItemDAO dao = new MenuItemDAOImpl();
        int deleteId = 104;

        System.out.println("\n[Action] Attempting to delete Item ID: " + deleteId);
        boolean deleted = dao.deleteItem(deleteId);
        System.out.println("[Result] Delete Status: " + (deleted ? "SUCCESS" : "FAILED"));

        System.out.println("\n[Verification] Verifying item exists after deletion...");
        MenuItem item = dao.getItemById(deleteId);
        System.out.println("[Result] Fetching ID " + deleteId + ": " + (item == null ? "NULL (Successfully Removed)" : item));

        System.out.println("\n[Current Catalog State]:");
        List<MenuItem> remaining = dao.getAllItems();
        for (MenuItem m : remaining) {
            System.out.println("  - " + m.getName() + " [₹" + m.getPrice() + "]");
        }
    }
}
