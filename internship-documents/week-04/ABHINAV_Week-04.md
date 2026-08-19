---
marp: true
theme: default
paginate: true
header: "Weekly Internship Report - Week 04"
footer: "Abhinav Dash | Food Delivery Application"
style: |
  section {
    font-family: 'Inter', 'Segoe UI', sans-serif;
    font-size: 24px;
  }
  h1 {
    color: #1a365d;
    border-bottom: 2px solid #1a365d;
  }
  h2, h3 {
    color: #2c5282;
  }
  code {
    background-color: #f7fafc;
    color: #2d3748;
    padding: 0.2em 0.4em;
    border-radius: 4px;
    font-family: 'Fira Code', 'Cascadia Code', monospace;
  }
  pre {
    background-color: #f7fafc;
    border: 1px solid #e2e8f0;
    border-radius: 8px;
    padding: 8px;
    font-size: 18px;
  }
  .center {
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
    text-align: center;
  }
---

<!-- _class: lead -->
# Weekly Internship Report
## Week 04: DAO Pattern & CRUD Operations
**Student Name:** Abhinav Dash  
**Project Title:** Food Delivery Application  
**Date Range:** May 12 - May 18, 2026  

---

## 1. Overview

Week 04 focused on designing and implementing a production-grade **Data Access Object (DAO) Pattern** and complete **CRUD (Create, Read, Update, Delete) Operations** for the **Food Delivery Application**.

By decoupling database persistence logic from business domains and introducing custom exception management (`DatabaseException`), the backend application architecture achieves maximum modularity, maintainability, and security.

---

## 2. Topics Learned & Architecture

### Data Access Object (DAO) Pattern
- **Definition:** Structural pattern used to isolate business/service layer from data access layer.
- **Benefits:** Prevents database-specific code from leaking into business services, enabling seamless DB engine switching.
- **Components:**
  1. **Model/Entity Class:** `MenuItem` representing data state.
  2. **DAO Interface:** `MenuItemDAO` exposing CRUD operation contracts.
  3. **DAO Implementation:** `MenuItemDAOImpl` containing SQL execution logic.
  4. **Utility Class:** `DBConnection` managing JDBC connections.

---

## 2. Topics Learned & Architecture (Contd.)

### Enterprise Architecture Flow Diagram

```text
+---------------------+     +------------------+     +---------------------+
|                     |     |                  |     |                     |
|  Business Service   | --> |  MenuItemDAO     | --> |  MenuItemDAOImpl    |
|  (Controller/Main)  |     |   (Interface)    |     |   (JDBC Driver)     |
|                     |     |                  |     |                     |
+---------------------+     +------------------+     +---------------------+
                                                                |
                                                                v
+---------------------+     +------------------+     +---------------------+
|  DatabaseException  | <-- |   DBConnection   | --> |    Relational DB    |
| (Custom Exception)  |     |    (Utility)     |     |   (MySQL Catalog)   |
+---------------------+     +------------------+     +---------------------+
```

---

## 3. Practical Activities Completed

- **Package Structuring:** Organized code into enterprise standard packages (`com.foodapp.model`, `com.foodapp.dao`, `com.foodapp.util`, `com.foodapp.exception`, `com.foodapp.main`).
- **Entity & Interface Design:** Engineered `MenuItem` entity class and `MenuItemDAO` interface contract.
- **JDBC & PreparedStatement Integration:** Built `MenuItemDAOImpl` using parameterized queries to enforce **SQL Injection security**.
- **Exception Architecture:** Created `DatabaseException` custom runtime exception to cleanly wrap low-level `SQLException` instances.
- **Demonstration Suite:** Developed 5 executable Java programs demonstrating Create, Read, Update, Delete, and Exception resilience.

---

## 4. Java Programs & Implementation

### Program 1: DAO Create Operation (INSERT)
Inserting new menu items into catalog using `addItem()` method.

```java
MenuItemDAO dao = new MenuItemDAOImpl();
MenuItem newItem1 = new MenuItem("Veg Supreme Burger", "Burgers", 189.00, true, 4.6);
MenuItem newItem2 = new MenuItem("Chocolate Lava Cake", "Desserts", 129.00, true, 4.9);

boolean status1 = dao.addItem(newItem1);
boolean status2 = dao.addItem(newItem2);
System.out.println("Insert Status Item 1: " + status1);
System.out.println("Insert Status Item 2: " + status2);
```

---

### Screenshot: Program 1 Execution Output
![Program 1 Execution Output](screenshots/program1.png)

---

## 4. Java Programs & Implementation (Contd.)

### Program 2: DAO Read Operation (SELECT & SELECT ALL)
Querying catalog for single item by ID (`getItemById`) and retrieving full item list (`getAllItems`).

```java
MenuItemDAO dao = new MenuItemDAOImpl();

// Fetch single item
MenuItem item = dao.getItemById(101);
System.out.println("Fetched Item: " + item);

// Fetch all catalog items
List<MenuItem> catalog = dao.getAllItems();
catalog.forEach(m -> System.out.println(m.getName() + " - ₹" + m.getPrice()));
```

---

### Screenshot: Program 2 Execution Output
![Program 2 Execution Output](screenshots/program2.png)

---

## 4. Java Programs & Implementation (Contd.)

### Program 3: DAO Update Operation (UPDATE)
Modifying item price and rating dynamically in the database via `updateItem()`.

```java
MenuItemDAO dao = new MenuItemDAOImpl();
MenuItem item = dao.getItemById(101);

if (item != null) {
    item.setPrice(329.00);
    item.setRating(4.8);
    boolean success = dao.updateItem(item);
    System.out.println("Update Status: " + success);
}
```

---

### Screenshot: Program 3 Execution Output
![Program 3 Execution Output](screenshots/program3.png)

---

## 4. Java Programs & Implementation (Contd.)

### Program 4: DAO Delete Operation (DELETE)
Removing an existing food item from catalog by unique ID using `deleteItem()`.

```java
MenuItemDAO dao = new MenuItemDAOImpl();
int deleteId = 104;

boolean deleted = dao.deleteItem(deleteId);
System.out.println("Delete Status ID " + deleteId + ": " + deleted);

MenuItem verifyItem = dao.getItemById(deleteId);
System.out.println("Post Delete Query Result: " + verifyItem); // null
```

---

### Screenshot: Program 4 Execution Output
![Program 4 Execution Output](screenshots/program4.png)

---

## 4. Java Programs & Implementation (Contd.)

### Program 5: Exception Architecture & Application Resilience
Testing `DatabaseException` handling and connection safety under DB fault scenarios.

```java
try {
    Connection conn = DBConnection.getConnection();
    System.out.println("Connection Established.");
} catch (DatabaseException e) {
    System.out.println("[Handled DatabaseException] " + e.getMessage());
    System.out.println("[Root Cause] " + e.getCause());
}
```

---

### Screenshot: Program 5 Execution Output
![Program 5 Execution Output](screenshots/program5.png)

---

## 5. Achievements

- **Clean Decoupling:** Successfully separated database access logic from application service layer using DAO design pattern.
- **SQL Security Standard:** Prevented SQL Injection vulnerabilities across all CRUD endpoints by enforcing `PreparedStatement` query binding.
- **Robust Exception Handling:** Implemented custom runtime exception hierarchy (`DatabaseException`) preventing low-level JDBC leakage into upper layers.
- **Verified Operation:** Created and verified 5 execution test drivers with 100% clean test execution pass rate.

---

## 6. Challenges & Hurdles

### Hurdles Encountered

1. **Auto-Generated Primary Key Retrieval:**
   - *Difficulty:* Extracting auto-incremented database `item_id` values after `INSERT` operations without requiring extra SELECT queries.
2. **Resource Leak Risks in JDBC:**
   - *Difficulty:* Ensuring connections, statements, and result sets are guaranteed to close even when runtime exceptions occur.
3. **Database Exception Encapsulation:**
   - *Difficulty:* Catching checked `SQLException` instances without cluttering DAO interface contracts with database-specific throws.

---

## 7. Solutions Implemented

### Solutions & Strategies

1. **Statement Generated Keys:**
   - *Solution:* Utilized `conn.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)` and retrieved keys immediately via `stmt.getGeneratedKeys()`.
2. **Try-With-Resources Management:**
   - *Solution:* Refactored all database execution blocks to Java 7+ `try-with-resources` syntax to ensure deterministic resource disposal.
3. **Unchecked Custom Exception Wrapping:**
   - *Solution:* Designed unchecked `DatabaseException extends RuntimeException` wrapping `SQLException` as `cause`, keeping interface contracts pristine.

---

## 8. Lessons Learned

- **Architecture First:** Software patterns like DAO pay massive dividends in code maintainability and testability as applications scale.
- **Defensive Database Access:** Parameterized `PreparedStatement` calls must always be favored over raw string concatenation for security.
- **Resource Management:** Automatic resource management (`AutoCloseable`) is essential in high-throughput backend applications to prevent connection exhaustion.
- **Meaningful Exception Hierarchies:** Translating low-level system errors into domain-specific exceptions simplifies application debugging.

---

## 9. Next Week Goals

- **Servlet API Integration:** Develop Java HTTP Servlets (`HttpServlet`) to map HTTP REST requests (`GET`, `POST`, `PUT`, `DELETE`) to DAO methods.
- **JSON Serialization:** Integrate Gson / Jackson library to serialize Java domain objects into JSON HTTP responses.
- **Frontend Prototype:** Create initial HTML5/CSS3 landing page and menu catalog interface for the Food Delivery Application.
- **Unit Testing:** Implement JUnit unit tests for `MenuItemDAO` methods.

---

<!-- _class: lead -->
# Conclusion

Week 04 represents a major milestone in establishing enterprise-grade database persistence for the **Food Delivery Application**. 

By successfully implementing the Data Access Object (DAO) pattern, parameterizing SQL queries, building custom exception handlers, and verifying full CRUD operations, the Java backend foundation is now complete, secure, and ready for REST API integration.
