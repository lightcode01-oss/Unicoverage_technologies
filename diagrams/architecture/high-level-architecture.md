# High-Level System Architecture Diagram

```mermaid
graph TD
    Client[Application Client / Execution Driver] --> DAO_Interface[MenuItemDAO Interface]
    DAO_Interface --> DAO_Impl[MenuItemDAOImpl Implementation]
    
    DAO_Impl --> PrimaryPath[Primary Database Path]
    DAO_Impl -. Fallback .-> SecondaryPath[Offline Fallback Path]
    
    PrimaryPath --> DB_Util[DBConnection Utility]
    DB_Util --> MySQL[(MySQL Database: food_app_db)]
    MySQL --> Table[(menu_items Table)]
    
    SecondaryPath --> MemoryStore[ConcurrentHashMap Repository]
    SecondaryPath --> IDSeq[AtomicInteger Sequence]
```

## Description
The architecture demonstrates strict decoupling:
1. **Client / Driver Layer:** Triggers business actions (`CreateItemDemo`, `ReadItemsDemo`, etc.).
2. **Interface Layer:** Defines `MenuItemDAO` contract without exposing database details.
3. **Data Access Layer:** `MenuItemDAOImpl` executes parameterized SQL queries against MySQL.
4. **Resilience Layer:** Automatically routes request to in-memory `ConcurrentHashMap` if MySQL connection fails.
