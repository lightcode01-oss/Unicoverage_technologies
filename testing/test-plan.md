# Software Test Plan — Food Delivery Application

## 1. Introduction
This Test Plan defines the verification strategy for the **Food Delivery Application** backend. Testing focuses on functional verification of the **Data Access Object (DAO)** pattern, JDBC database integration, parameterized query safety, custom exception handling, and in-memory offline fallback behavior.

## 2. Test Approach
Manual execution-based verification was conducted using dedicated Java demonstration drivers (`CreateItemDemo`, `ReadItemsDemo`, `UpdateItemDemo`, `DeleteItemDemo`, `DAOMainApp`). Automated test frameworks (JUnit/Mockito) were not implemented during the 4-week internship timeline.

## 3. Scope of Testing

### In Scope:
- **DAO CREATE (INSERT):** Verifying database insertion of new `MenuItem` entities with auto-generated primary keys.
- **DAO READ (SELECT):** Fetching single items by ID and retrieving complete catalog lists.
- **DAO UPDATE (UPDATE):** Modifying existing item fields (price, rating).
- **DAO DELETE (DELETE):** Removing menu items by ID and verifying post-deletion queries return null.
- **Exception Handling:** Verifying wrapped `DatabaseException` throwing during database fault scenarios.
- **Resilience Fallback:** Verifying operations failover to `ConcurrentHashMap` when MySQL is offline.
- **Java 8 Logic:** Verifying Stream API catalog filtering and Lambda discount evaluation.

### Out of Scope:
- Automated REST API testing (Servlets not implemented).
- UI/Browser testing (Frontend web interface not implemented).
- User authentication and authorization testing.
