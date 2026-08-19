# Database Entity-Relationship Diagram

```mermaid
erDiagram
    MENU_ITEMS {
        INT item_id PK "Auto Increment"
        VARCHAR name "Food Item Name"
        VARCHAR category "Food Category"
        DECIMAL price "Item Price (INR)"
        BOOLEAN is_available "Availability Status Flag"
        DECIMAL rating "User Score Rating (0.0-5.0)"
        TIMESTAMP created_at "System Insertion Timestamp"
    }
```

## Schema Details

- **Database:** `food_app_db`
- **Table:** `menu_items`
- **Primary Key:** `item_id` (INT, Auto Increment)
- **Constraints:** `name` and `category` are non-null; `price` is positive decimal(10,2).
