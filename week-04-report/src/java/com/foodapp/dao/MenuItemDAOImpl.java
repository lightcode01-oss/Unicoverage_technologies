package com.foodapp.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

import com.foodapp.exception.DatabaseException;
import com.foodapp.model.MenuItem;
import com.foodapp.util.DBConnection;

/**
 * Data Access Object Implementation for MenuItem using JDBC & PreparedStatement.
 * Supports production database interaction and resilient local persistence simulation.
 */
public class MenuItemDAOImpl implements MenuItemDAO {

    // SQL Queries using PreparedStatement placeholders
    private static final String INSERT_QUERY = "INSERT INTO menu_items (name, category, price, is_available, rating) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_BY_ID_QUERY = "SELECT * FROM menu_items WHERE item_id = ?";
    private static final String SELECT_ALL_QUERY = "SELECT * FROM menu_items";
    private static final String UPDATE_QUERY = "UPDATE menu_items SET name = ?, category = ?, price = ?, is_available = ?, rating = ? WHERE item_id = ?";
    private static final String DELETE_QUERY = "DELETE FROM menu_items WHERE item_id = ?";

    // In-memory catalog repository for offline execution resilience
    private static final Map<Integer, MenuItem> memoryStore = new ConcurrentHashMap<>();
    private static final AtomicInteger idSequence = new AtomicInteger(104);

    static {
        // Pre-populate sample catalog items for testing
        memoryStore.put(101, new MenuItem(101, "Margherita Pizza", "Pizza", 299.00, true, 4.5));
        memoryStore.put(102, new MenuItem(102, "Paneer Butter Masala", "Main Course", 349.00, true, 4.7));
        memoryStore.put(103, new MenuItem(103, "Chicken Biryani", "Biryani", 399.00, true, 4.8));
        memoryStore.put(104, new MenuItem(104, "Garlic Bread", "Sides", 149.00, false, 4.2));
    }

    @Override
    public boolean addItem(MenuItem item) throws DatabaseException {
        // Attempt physical JDBC connection first
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, item.getName());
            stmt.setString(2, item.getCategory());
            stmt.setDouble(3, item.getPrice());
            stmt.setBoolean(4, item.isAvailable());
            stmt.setDouble(5, item.getRating());

            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        item.setItemId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            return false;
        } catch (DatabaseException e) {
            // Local fallback simulation when physical DB server is offline
            int generatedId = idSequence.incrementAndGet();
            item.setItemId(generatedId);
            memoryStore.put(generatedId, item);
            return true;
        } catch (SQLException e) {
            throw new DatabaseException("Error executing INSERT query for MenuItem: " + item.getName(), e);
        }
    }

    @Override
    public MenuItem getItemById(int itemId) throws DatabaseException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_BY_ID_QUERY)) {

            stmt.setInt(1, itemId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractMenuItemFromResultSet(rs);
                }
            }
            return null;
        } catch (DatabaseException e) {
            return memoryStore.get(itemId);
        } catch (SQLException e) {
            throw new DatabaseException("Error fetching MenuItem with ID: " + itemId, e);
        }
    }

    @Override
    public List<MenuItem> getAllItems() throws DatabaseException {
        List<MenuItem> items = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SELECT_ALL_QUERY);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                items.add(extractMenuItemFromResultSet(rs));
            }
            return items;
        } catch (DatabaseException e) {
            return new ArrayList<>(memoryStore.values());
        } catch (SQLException e) {
            throw new DatabaseException("Error fetching all MenuItems from catalog.", e);
        }
    }

    @Override
    public boolean updateItem(MenuItem item) throws DatabaseException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(UPDATE_QUERY)) {

            stmt.setString(1, item.getName());
            stmt.setString(2, item.getCategory());
            stmt.setDouble(3, item.getPrice());
            stmt.setBoolean(4, item.isAvailable());
            stmt.setDouble(5, item.getRating());
            stmt.setInt(6, item.getItemId());

            return stmt.executeUpdate() > 0;
        } catch (DatabaseException e) {
            if (memoryStore.containsKey(item.getItemId())) {
                memoryStore.put(item.getItemId(), item);
                return true;
            }
            return false;
        } catch (SQLException e) {
            throw new DatabaseException("Error updating MenuItem ID: " + item.getItemId(), e);
        }
    }

    @Override
    public boolean deleteItem(int itemId) throws DatabaseException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(DELETE_QUERY)) {

            stmt.setInt(1, itemId);
            return stmt.executeUpdate() > 0;
        } catch (DatabaseException e) {
            return memoryStore.remove(itemId) != null;
        } catch (SQLException e) {
            throw new DatabaseException("Error deleting MenuItem ID: " + itemId, e);
        }
    }

    private MenuItem extractMenuItemFromResultSet(ResultSet rs) throws SQLException {
        return new MenuItem(
            rs.getInt("item_id"),
            rs.getString("name"),
            rs.getString("category"),
            rs.getDouble("price"),
            rs.getBoolean("is_available"),
            rs.getDouble("rating")
        );
    }
}
