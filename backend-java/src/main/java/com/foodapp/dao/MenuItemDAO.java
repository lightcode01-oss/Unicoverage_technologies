package com.foodapp.dao;

import java.util.List;
import com.foodapp.model.MenuItem;
import com.foodapp.exception.DatabaseException;

/**
 * Data Access Object (DAO) Interface defining CRUD operations
 * for MenuItem entity in the Food Delivery Application.
 */
public interface MenuItemDAO {

    /**
     * CREATE: Inserts a new MenuItem into the database.
     * @param item MenuItem object to insert
     * @return true if insertion was successful, false otherwise
     * @throws DatabaseException on database failure
     */
    boolean addItem(MenuItem item) throws DatabaseException;

    /**
     * READ: Retrieves a MenuItem by its unique item ID.
     * @param itemId Unique identifier of the menu item
     * @return MenuItem object if found, null otherwise
     * @throws DatabaseException on database failure
     */
    MenuItem getItemById(int itemId) throws DatabaseException;

    /**
     * READ ALL: Retrieves all MenuItems from the catalog.
     * @return List of all MenuItem objects
     * @throws DatabaseException on database failure
     */
    List<MenuItem> getAllItems() throws DatabaseException;

    /**
     * UPDATE: Updates existing MenuItem details in the database.
     * @param item MenuItem object containing updated values
     * @return true if update was successful, false otherwise
     * @throws DatabaseException on database failure
     */
    boolean updateItem(MenuItem item) throws DatabaseException;

    /**
     * DELETE: Removes a MenuItem from the database by ID.
     * @param itemId Unique identifier of item to delete
     * @return true if deletion was successful, false otherwise
     * @throws DatabaseException on database failure
     */
    boolean deleteItem(int itemId) throws DatabaseException;
}
