# DAO Pattern Class Diagram

```mermaid
classDiagram
    class MenuItem {
        -int itemId
        -String name
        -String category
        -double price
        -boolean isAvailable
        -double rating
        +getItemId() int
        +setItemId(int) void
        +getName() String
        +setName(String) void
        +getCategory() String
        +getPrice() double
        +isAvailable() boolean
        +getRating() double
        +toString() String
    }

    class MenuItemDAO {
        <<interface>>
        +addItem(MenuItem) boolean
        +getItemById(int) MenuItem
        +getAllItems() List~MenuItem~
        +updateItem(MenuItem) boolean
        +deleteItem(int) boolean
    }

    class MenuItemDAOImpl {
        -String INSERT_QUERY
        -String SELECT_BY_ID_QUERY
        -String SELECT_ALL_QUERY
        -String UPDATE_QUERY
        -String DELETE_QUERY
        -Map~Integer, MenuItem~ memoryStore
        -AtomicInteger idSequence
        +addItem(MenuItem) boolean
        +getItemById(int) MenuItem
        +getAllItems() List~MenuItem~
        +updateItem(MenuItem) boolean
        +deleteItem(int) boolean
    }

    class DBConnection {
        -String URL
        -String USER
        -String PASSWORD
        +getConnection() Connection
        +closeConnection(Connection) void
    }

    class DatabaseException {
        +DatabaseException(String)
        +DatabaseException(String, Throwable)
    }

    MenuItemDAO <|.. MenuItemDAOImpl : Implements
    MenuItemDAOImpl --> MenuItem : Manages
    MenuItemDAOImpl --> DBConnection : Uses
    MenuItemDAOImpl ..> DatabaseException : Throws
    DBConnection ..> DatabaseException : Throws
```
