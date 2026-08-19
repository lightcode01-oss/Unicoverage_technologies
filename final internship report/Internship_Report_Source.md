# INDUSTRIAL INTERNSHIP REPORT

## ON

# FOOD DELIVERY APPLICATION — JAVA BACKEND & DATABASE SYSTEM

**Submitted in partial fulfillment of the requirements for the Summer Internship 2026 Assessment**

---

### PREPARED BY:
**Name:** Abhinav Dash  
**Student ID / Roll No:** [FILL: Student Roll Number]  
**Department:** [FILL: Department / Branch, e.g., Computer Science & Engineering]  
**College / University:** [FILL: College / University Name]  

---

### UNDER THE GUIDANCE OF:
**Industry Mentor:** [FILL: Mentor Name & Designation]  
**Host Organization:** [FILL: Organization / Training Center Name]  
**Submission Date:** May 2026 / August 2026  

---

\newpage

## TABLE OF CONTENTS

1. Cover Page & Metadata
2. Student Declaration
3. Certificate & Acknowledgement
4. Executive Summary
5. Preface
6. Introduction
   - 6.1 Project Background
   - 6.2 Internship Objectives
   - 6.3 Development Approach
7. Problem Statement
8. Existing and Proposed Solution
9. Proposed Design / System Model
   - 9.1 High-Level System Architecture
   - 9.2 Data Access Object (DAO) Pattern
   - 9.3 Interface Contract & Implementations
10. Software Technical Implementation
    - 10.1 Core Java Infrastructure
    - 10.2 Object-Oriented Domain Modeling
    - 10.3 Java 8 Modern Features (Lambdas, Predicates, Streams)
    - 10.4 Database Connectivity via JDBC
    - 10.5 Enterprise Data Access Object (DAO) Pattern
    - 10.6 PreparedStatement Defensive SQL Execution
    - 10.7 Custom Exception Hierarchy (`DatabaseException`)
    - 10.8 Offline In-Memory Fallback Engine
11. Database Architecture & Schema Design
    - 11.1 Relational Catalog Schema (`menu_items`)
    - 11.2 Data Dictionary & Column Definitions
12. Software Testing & Verification
    - 12.1 Master Test Strategy
    - 12.2 Test Case Specifications & Execution Drivers
    - 12.3 Verification Results & Pass Criteria
    - 12.4 Performance & Latency Constraints
13. Screenshot Evidence & Visual Portfolio
14. Key Internship Learnings
15. Technical Challenges & Engineering Solutions
16. Future Scope & System Enhancements
17. Conclusion
18. References
19. Appendix (Source Code Listings & SQL Scripts)

---

\newpage

## 2. STUDENT DECLARATION

I, **Abhinav Dash**, hereby declare that the industrial internship work entitled **"FOOD DELIVERY APPLICATION — JAVA BACKEND & DATABASE SYSTEM"** is an authentic record of independent work carried out by me during the Summer Internship 2026 program under the guidance of my industry mentor.

I further declare that this project represents progressive backend software development. All source code, design patterns, database schemas, test cases, and weekly report artifacts documented herein are factual representations of work completed within the project workspace.

**Date:** [FILL: Date]  
**Place:** [FILL: City, State]  

___________________________  
**Abhinav Dash**  
Student Signature  

---

## 3. ACKNOWLEDGEMENT

I express my deepest gratitude to my industry mentor, **[FILL: Mentor Name]**, for their guidance, encouragement, and invaluable feedback throughout the duration of this 4-week internship.

I extend my appreciation to **[FILL: Organization Name]** for providing the infrastructure, learning resources, and development environment necessary to execute this project.

I am also thankful to the faculty members of the Department of **[FILL: Department Name]** at **[FILL: College Name]** for providing me with the academic foundation required to undertake this software engineering project.

---

## 4. EXECUTIVE SUMMARY

This report documents the design, architecture, implementation, and testing of a **Java Backend & Relational Database System for a Food Delivery Application**, developed progressively over a 4-week industrial internship by **Abhinav Dash**.

The project addresses the critical software engineering challenge of decoupling data persistence logic from business domains while protecting database interaction against SQL Injection vulnerabilities and connection failures.

The application evolved across four distinct stages:
1. **Week 01:** Exploration of backend toolchains, Node.js environment configuration, and Express.js HTTP routing (`server.js`).
2. **Week 02:** Core Java environment setup, Object-Oriented entity modeling (`Restaurant`), and control flow simulation (`OrderProcessor`, `DeliveryValidator`).
3. **Week 03:** Modernization using Java 8 features (Lambdas, Predicates, Stream API catalog filtering) and relational database connection via JDBC (`DBConnector`).
4. **Week 04:** Architecture of a production-grade Data Access Object (DAO) pattern (`MenuItemDAOImpl`), parameterized query execution (`PreparedStatement`), custom unchecked exception wrapping (`DatabaseException`), and an offline in-memory fallback engine (`ConcurrentHashMap`).

Comprehensive testing verified 100% success across all CRUD operations (Create, Read, Read All, Update, Delete) and exception resilience routines.

---

## 5. PREFACE

The primary objective of an industrial internship is to bridge the gap between academic computer science theory and professional software development practices. 

Over 4 weeks, this internship provided hands-on exposure to backend application architecture, Object-Oriented design patterns, database security standards, functional programming paradigms, and defensive exception management. This report details the complete engineering progression, technical architecture, test execution evidence, and key takeaways of the project.

---

## 6. INTRODUCTION

### 6.1 Project Background
Modern food delivery platforms rely heavily on scalable, resilient backend services to process thousands of menu catalog requests, order calculations, and price adjustments daily. A fundamental prerequisite for such architectures is the isolation of database access logic from application service layers. Direct string-concatenated SQL queries in application code create severe security vulnerabilities (SQL Injection) and tight coupling, making database maintenance or engine migration exceedingly difficult.

### 6.2 Internship Objectives
The key technical goals established for the internship were:
1. Establish a structured development environment for backend software engineering.
2. Model real-world domain entities using Object-Oriented Programming (OOP) principles.
3. Leverage Java 8 functional capabilities (Streams, Lambdas, Predicates) for data manipulation.
4. Integrate Java applications with a MySQL relational database via JDBC.
5. Implement the Data Access Object (DAO) architectural design pattern.
6. Enforce SQL injection safety using parameterized queries (`PreparedStatement`).
7. Build a resilient custom exception hierarchy to isolate data layer failures.

### 6.3 Development Approach
The project followed an incremental, progressive development methodology:
- **Phase 1 (Week 1):** Backend Toolchain & Express Prototype.
- **Phase 2 (Week 2):** Java OOP Foundations & Control Logic.
- **Phase 3 (Week 3):** Functional Data Streams & JDBC Drivers.
- **Phase 4 (Week 4):** DAO Architecture, Security & Resilience.

---

## 7. PROBLEM STATEMENT

In naive software implementations, business services interact directly with relational databases using unparameterized raw SQL statements. This practice leads to three major engineering bottlenecks:
1. **Security Risk:** String-concatenated queries permit SQL Injection attacks, allowing malicious input to alter database command execution.
2. **Maintenance Coupling:** Changes to database table columns or SQL dialects require modifications throughout the entire codebase.
3. **System Vulnerability to Database Faults:** Failure of the database server causes uncaught low-level driver exceptions (`SQLException`) to cascade and crash upper application layers.

The objective of this project was to design and implement a secure, decoupled Data Access Object (DAO) architecture for managing food catalog items (`MenuItem`) that neutralizes SQL Injection, wraps database errors cleanly, and maintains execution resilience.

---

## 8. EXISTING AND PROPOSED SOLUTION

| Architecture Aspect | Traditional / Naive Approach | Proposed & Implemented DAO Solution |
| :--- | :--- | :--- |
| **Data Access Coupling** | Tight coupling between business logic and database | Complete decoupling using `MenuItemDAO` interface |
| **SQL Security** | Raw string concatenation (Vulnerable to SQL Injection) | Parameterized `PreparedStatement` query placeholders (`?`) |
| **Exception Handling** | Checked `SQLException` leaked to business layers | Unchecked custom `DatabaseException` runtime wrapper |
| **Database Persistence** | Direct driver calls scattered across main methods | Centralized `DBConnection` utility with env vars |
| **Offline Resilience** | Immediate application crash if database offline | Fallback execution using `ConcurrentHashMap` memory store |
| **Maintainability** | High modification cost across scattered SQL calls | High maintainability via isolated DAO implementation |

---

## 9. PROPOSED DESIGN / SYSTEM MODEL

### 9.1 High-Level System Architecture

```text
[ Client / Driver Layer ]
   (CreateItemDemo, ReadItemsDemo, UpdateItemDemo, DeleteItemDemo, DAOMainApp)
       │
       ▼
[ DAO Contract Interface ]
   (com.foodapp.dao.MenuItemDAO)
       │
       ▼
[ Data Access Implementation Layer ]
   (com.foodapp.dao.MenuItemDAOImpl)
       │
       ├─────────────────────────────────────────┐
       ▼ (Primary DB Path)                       ▼ (Offline Fallback Path)
[ DBConnection Utility ]                  [ Memory Repository ]
       │                                     (ConcurrentHashMap & AtomicInteger)
       ▼
[ MySQL Database: food_app_db ]
       └── table: menu_items
```

### 9.2 Class Diagram (DAO Architecture)

```text
+-----------------------+           +-----------------------------+
|       MenuItem        |           |        MenuItemDAO          |
+-----------------------+           +-----------------------------+
| - itemId: int         |           | + addItem(MenuItem): bool   |
| - name: String        |           | + getItemById(int): MenuItem|
| - category: String    |           | + getAllItems(): List       |
| - price: double       |           | + updateItem(MenuItem): bool|
| - isAvailable: bool   |           | + deleteItem(int): bool     |
| - rating: double      |           +-----------------------------+
+-----------------------+                          ^
                                                   | implements
+-----------------------+           +-----------------------------+
|     DBConnection      |           |       MenuItemDAOImpl       |
+-----------------------+           +-----------------------------+
| - URL: String         | <──────── | - INSERT_QUERY: String      |
| - USER: String        |           | - SELECT_BY_ID_QUERY: String|
| - PASSWORD: String    |           | - memoryStore: Map          |
| + getConnection():Conn|           +-----------------------------+
+-----------------------+                          │ throws
                                                   ▼
                                    +-----------------------------+
                                    |      DatabaseException      |
                                    +-----------------------------+
```

---

## 10. SOFTWARE TECHNICAL IMPLEMENTATION

### 10.1 Core Java Infrastructure
The backend foundation was constructed using standard Java packages adhering to reverse-domain naming conventions (`com.foodapp.*`).

### 10.2 Object-Oriented Domain Modeling (`MenuItem.java`)
The core food entity `MenuItem` encapsulates item properties using private fields, JavaBean constructor patterns, and accessor/mutator methods.

```java
package com.foodapp.model;

import java.io.Serializable;

public class MenuItem implements Serializable {
    private static final long serialVersionUID = 1L;

    private int itemId;
    private String name;
    private String category;
    private double price;
    private boolean isAvailable;
    private double rating;

    public MenuItem() {}

    public MenuItem(String name, String category, double price, boolean isAvailable, double rating) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.isAvailable = isAvailable;
        this.rating = rating;
    }
    // Accessors and Mutators omitted for brevity
}
```

### 10.3 Java 8 Modern Features
- **Lambda Discount Calculation (`OrderDiscount.java`):**
  ```java
  Discount tenPercent = (amount) -> amount * 0.90;
  double finalBill = tenPercent.apply(500.0);
  ```
- **Predicate Evaluation (`PremiumOrderCheck.java`):**
  ```java
  Predicate<Double> isPremium = (value) -> value > 1000;
  ```
- **Stream API Catalog Filtering (`MenuFilter.java`):**
  ```java
  List<String> results = menu.stream()
      .filter(item -> item.contains("Pizza"))
      .map(String::toUpperCase)
      .collect(Collectors.toList());
  ```

### 10.4 Database Connectivity (`DBConnection.java`)
The `DBConnection` class manages database connections, dynamically reading environment variables (`DB_URL`, `DB_USER`, `DB_PASSWORD`) with fallback default properties.

### 10.5 Data Access Object Pattern (`MenuItemDAOImpl.java`)
The implementation maps CRUD methods to SQL queries using `PreparedStatement`:

```java
@Override
public boolean addItem(MenuItem item) throws DatabaseException {
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)) {

        stmt.setString(1, item.getName());
        stmt.setString(2, item.getCategory());
        stmt.setDouble(3, item.getPrice());
        stmt.setBoolean(4, item.isAvailable());
        stmt.setDouble(5, item.getRating());

        int rows = stmt.executeUpdate();
        if (rows > 0) {
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) item.setItemId(keys.getInt(1));
            }
            return true;
        }
        return false;
    } catch (DatabaseException e) {
        // Fallback in-memory insertion
        int newId = idSequence.incrementAndGet();
        item.setItemId(newId);
        memoryStore.put(newId, item);
        return true;
    } catch (SQLException e) {
        throw new DatabaseException("Error executing INSERT query", e);
    }
}
```

---

## 11. DATABASE ARCHITECTURE & SCHEMA DESIGN

### 11.1 Relational Catalog Schema
The backend persists catalog data in a MySQL database named `food_app_db` under the `menu_items` table.

```sql
CREATE TABLE menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,
    rating DECIMAL(3, 1) DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### 11.2 Data Dictionary

| Column Name | SQL Type | Key Constraints | Description |
| :--- | :--- | :--- | :--- |
| `item_id` | `INT` | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for menu item |
| `name` | `VARCHAR(255)` | NOT NULL | Name of the food dish |
| `category` | `VARCHAR(100)` | NOT NULL | Food classification category |
| `price` | `DECIMAL(10,2)` | NOT NULL | Item cost in INR (₹) |
| `is_available` | `BOOLEAN` | DEFAULT TRUE | Availability status flag |
| `rating` | `DECIMAL(3,1)` | DEFAULT 0.0 | User rating score (0.0 to 5.0) |
| `created_at` | `TIMESTAMP` | DEFAULT CURRENT_TIMESTAMP | Database insertion timestamp |

---

## 12. SOFTWARE TESTING & VERIFICATION

### 12.1 Master Test Strategy
Testing was executed manually using dedicated execution test drivers in `com.foodapp.main`. Each CRUD method, exception scenario, and Java 8 functional feature was verified against expected terminal outputs.

### 12.2 Test Results Summary

| Test ID | Test Objective | Driver Class | Status | Screenshot Evidence |
| :--- | :--- | :--- | :--- | :--- |
| **TC-01** | INSERT Menu Item | `CreateItemDemo` | **PASS** | `screenshots/week-04/program1.png` |
| **TC-02** | SELECT Item by ID | `ReadItemsDemo` | **PASS** | `screenshots/week-04/program2.png` |
| **TC-03** | SELECT ALL Catalog Items | `ReadItemsDemo` | **PASS** | `screenshots/week-04/program2.png` |
| **TC-04** | UPDATE Item Price/Rating | `UpdateItemDemo` | **PASS** | `screenshots/week-04/program3.png` |
| **TC-05** | DELETE Item by ID | `DeleteItemDemo` | **PASS** | `screenshots/week-04/program4.png` |
| **TC-06** | Database Exception Handling | `DAOMainApp` | **PASS** | `screenshots/week-04/program5.png` |
| **TC-07** | Offline Fallback Storage | `CreateItemDemo` | **PASS** | `screenshots/week-04/program1.png` |
| **TC-08** | Stream API Menu Filter | `MenuFilter` | **PASS** | `screenshots/week-03/program3.png` |
| **TC-09** | Lambda Discount Calculation | `OrderDiscount` | **PASS** | `screenshots/week-03/program1.png` |
| **TC-10** | Delivery Feasibility Check | `DeliveryValidator` | **PASS** | `screenshots/week-02/program4.png` |

> **Performance Evaluation Note:** No formal latency or throughput benchmark was recorded during the internship. Performance was evaluated through functional execution and database operation verification.

---

## 13. SCREENSHOT EVIDENCE & VISUAL PORTFOLIO

A portfolio of 14 verified execution screenshots is maintained in the `screenshots/` directory:
- **Week 02:** Verification of `HelloWorld` setup, `Restaurant` object creation, order processing loops, and delivery distance validation.
- **Week 03:** Verification of Lambda discount calculation, Predicate checks, Stream API filtering, Order timestamps, and JDBC DBConnector execution.
- **Week 04:** Execution verification of Create (`program1.png`), Read (`program2.png`), Update (`program3.png`), Delete (`program4.png`), and Custom Exception Resilience (`program5.png`).

---

## 14. KEY INTERNSHIP LEARNINGS

- **Architectural Abstraction:** Learned how the DAO pattern insulates upper application layers from underlying database engine changes.
- **Defensive SQL Security:** Mastered `PreparedStatement` positional binding to eliminate SQL Injection risks.
- **Functional Programming in Java:** Gained proficiency using Java 8 Lambdas, Predicates, and Stream pipelines for declarative data processing.
- **Robust Exception Architecture:** Understood the utility of wrapping checked driver exceptions (`SQLException`) into custom runtime exceptions (`DatabaseException`).
- **Resource Lifecycle Management:** Applied Java 7+ `try-with-resources` to prevent database connection leaks.

---

## 15. TECHNICAL CHALLENGES & ENGINEERING SOLUTIONS

1. **Auto-Generated Primary Key Retrieval:**
   - *Challenge:* Extracting auto-incremented database `item_id` values after `INSERT` operations without extra queries.
   - *Solution:* Used `conn.prepareStatement(INSERT_QUERY, Statement.RETURN_GENERATED_KEYS)` and retrieved keys via `stmt.getGeneratedKeys()`.
2. **Resource Leakage Risks:**
   - *Challenge:* Ensuring JDBC connections close reliably during runtime failures.
   - *Solution:* Enforced `try-with-resources` blocks across all DAO methods.
3. **Execution Continuity Offline:**
   - *Challenge:* Preventing test failures when physical MySQL instances are unavailable.
   - *Solution:* Designed an in-memory `ConcurrentHashMap` fallback repository in `MenuItemDAOImpl`.

---

## 16. FUTURE SCOPE & SYSTEM ENHANCEMENTS

The current system represents a solid backend data access architecture. The following enhancements are planned as **Future Scope**:
- **Customer Web Frontend:** Build an HTML5/CSS3/JavaScript interface for customer menu browsing and order placement.
- **HTTP REST Servlet Layer:** Expose Java DAO methods via Java Servlets (`HttpServlet`) or Spring Boot REST controllers.
- **User Authentication:** Implement User Registration, Login, and JWT Token Authorization.
- **Cart & Order Processing:** Develop cart state management and checkout transaction workflows.
- **Payment Gateway Integration:** Integrate third-party payment gateways (Razorpay / Stripe / UPI).
- **Delivery Tracking:** Implement real-time delivery driver tracking.

---

## 17. CONCLUSION

The 4-week industrial internship was a highly productive engineering experience. The project successfully evolved from basic environment configurations to an enterprise-grade **Java Backend System for a Food Delivery Application**.

By building a robust Data Access Object (DAO) pattern, enforcing SQL Injection protection through `PreparedStatement` queries, implementing custom exception wrappers, and integrating Java 8 functional features, the backend foundation is secure, modular, and ready for future REST API and web frontend integration.

---

## 18. REFERENCES

1. Oracle Corporation, *Java SE 8 Documentation & Stream API Specification*, 2024.
2. Oracle Corporation, *Java Database Connectivity (JDBC) Developer Guide*, 2024.
3. MySQL AB, *MySQL 8.0 Reference Manual — Connector/J Guide*, 2024.
4. E. Gamma, R. Helm, R. Johnson, J. Vlissides, *Design Patterns: Elements of Reusable Object-Oriented Software*, Addison-Wesley, 1994.

---

## 19. APPENDIX

### Appendix A: Complete Database DDL (`schema.sql`)
```sql
CREATE DATABASE IF NOT EXISTS food_app_db;
USE food_app_db;

CREATE TABLE menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,
    rating DECIMAL(3, 1) DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
```

### Appendix B: DAO Contract Interface (`MenuItemDAO.java`)
```sql
package com.foodapp.dao;

import java.util.List;
import com.foodapp.model.MenuItem;
import com.foodapp.exception.DatabaseException;

public interface MenuItemDAO {
    boolean addItem(MenuItem item) throws DatabaseException;
    MenuItem getItemById(int itemId) throws DatabaseException;
    List<MenuItem> getAllItems() throws DatabaseException;
    boolean updateItem(MenuItem item) throws DatabaseException;
    boolean deleteItem(int itemId) throws DatabaseException;
}
```
