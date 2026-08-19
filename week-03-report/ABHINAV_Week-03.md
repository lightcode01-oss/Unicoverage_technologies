---
marp: true
theme: default
paginate: true
header: "Weekly Internship Report - Week 03"
footer: "Abhinav Dash | Food Delivery Application"
style: |
  section {
    font-family: 'Inter', 'Segoe UI', sans-serif;
    font-size: 25px;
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
    padding: 10px;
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
## Week 03: Advanced Java & JDBC
**Student Name:** Abhinav Dash
**Project Title:** Food Delivery Application
**Date Range:** May 05 - May 11, 2026

---

## 1. Overview

Week 03 focused on modernizing my Java skills using **Java 8 Features** and establishing a bridge between the application and the database using **JDBC (Java Database Connectivity)**. 

These concepts are vital for the **Food Delivery Application** to handle complex data streams (like menu items) and persist user/order data in a relational database.

---

## 2. Topics Learned

### Java 8 Features
- **Lambda Expressions:** Concise way to represent functional interfaces.
- **Functional Interfaces:** Interfaces with exactly one abstract method (e.g., `Predicate`, `Consumer`).
- **Stream API:** Efficient processing of collections (Filtering, Mapping, Sorting).
- **Optional Class:** Handling null values safely without `NullPointerException`.
- **Date & Time API:** Modernized handling of dates (e.g., `LocalDateTime`).

---

## 2. Topics Learned (Contd.)

### JDBC (Java Database Connectivity)
- **JDBC Introduction:** Standard API for database-independent connectivity.
- **Architecture:** Understanding the role of `DriverManager`, `Connection`, `Statement`, and `ResultSet`.
- **JDBC Statements:** Difference between `Statement`, `PreparedStatement`, and `CallableStatement`.
- **PreparedStatement:** Benefits of pre-compilation and prevention of SQL Injection.

---

## 3. Practical Activities

- **Refactoring Code:** Updated Week 02 logic using Lambda expressions for cleaner code.
- **Menu Filtering:** Implemented Stream API to filter food items by category and price.
- **Database Setup:** Installed and configured a local database (MySQL) for connectivity testing.
- **JDBC Integration:** Wrote a standalone Java utility to test connection success with the database.

---

## 4. Java Programs

### Program 1: Lambda Expression Example
Using Lambda to calculate a 10% discount on food orders.

```java
interface Discount {
    double apply(double amount);
}

public class OrderDiscount {
    public static void main(String[] args) {
        // Lambda implementation of Discount interface
        Discount tenPercent = (amount) -> amount * 0.90;

        double billAmount = 500.0;
        double finalAmount = tenPercent.apply(billAmount);

        System.out.println("Original Bill: ₹" + billAmount);
        System.out.println("After 10% Discount: ₹" + finalAmount);
    }
}
```

---

### Screenshot: Program 1 Execution
![Program Screenshot](./screenshots/program1.png)

---

## 4. Java Programs

### Program 2: Functional Interface Example
Using the built-in `Predicate` functional interface to check if an order is "Premium".

```java
import java.util.function.Predicate;

public class PremiumOrderCheck {
    public static void main(String[] args) {
        // Predicate to check if order value > 1000
        Predicate<Double> isPremium = (value) -> value > 1000;

        double orderValue = 1250.50;
        
        if (isPremium.test(orderValue)) {
            System.out.println("Order Value: ₹" + orderValue);
            System.out.println("Result: This is a Premium Order!");
        } else {
            System.out.println("Result: Regular Order.");
        }
    }
}
```

---

### Screenshot: Program 2 Execution
![Program Screenshot](./screenshots/program2.png)

---

## 4. Java Programs

### Program 3: Stream API Example
Filtering a list of food items to find "Pizza" category items under ₹300.

```java
import java.util.*;
import java.util.stream.*;

public class MenuFilter {
    public static void main(String[] args) {
        List<String> menu = Arrays.asList("Margherita Pizza", "Pasta", "Veg Burger", "Pepperoni Pizza");

        System.out.println("Searching for affordable Pizzas...");
        List<String> results = menu.stream()
            .filter(item -> item.contains("Pizza"))
            .map(String::toUpperCase)
            .collect(Collectors.toList());

        results.forEach(System.out::println);
    }
}
```

---

### Screenshot: Program 3 Execution
![Program Screenshot](./screenshots/program3.png)

---

## 4. Java Programs

### Program 4: Date & Time API Example
Recording the exact timestamp when a food order is placed.

```java
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OrderTimestamp {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        String formattedDate = now.format(formatter);
        System.out.println("Order placed successfully!");
        System.out.println("Current Timestamp: " + formattedDate);
    }
}
```

---

### Screenshot: Program 4 Execution
![Program Screenshot](./screenshots/program4.png)

---

## 5. JDBC Section

### JDBC Architecture
JDBC acts as an abstraction layer between the Java code and the physical database.

**Architecture Flow:**
`User → Java Application → JDBC API → JDBC Driver → Database`

### Types of JDBC Statements
1. **Statement:** Used for general-purpose SQL queries (suitable for static SQL).
2. **PreparedStatement:** Used for parameterized queries; pre-compiled for performance.
3. **CallableStatement:** Used to execute stored procedures.

---

## 5. JDBC Section (Contd.)

### Advantages of PreparedStatement
- **Performance:** SQL queries are pre-compiled by the database, making repetitive execution faster.
- **Security:** Prevents **SQL Injection** attacks by automatically escaping input parameters.
- **Readability:** Clean code structure using `?` placeholders instead of string concatenation.

---

## 6. JDBC Connection Example

### Program 5: Basic JDBC Connection
A simple template to establish a connection to a database.

```java
import java.sql.*;

public class DBConnector {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/food_app_db";
        String user = "root";
        String password = "password123";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            if (conn != null) {
                System.out.println("Connected to the database successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Connection Failed! Check credentials.");
            e.printStackTrace();
        }
    }
}
```

---

### Screenshot: Program 5 Execution
![Program Screenshot](./screenshots/program5.png)

---

## 7. Reflections

### Challenges Faced
- **Stream API Complexity:** Initially struggled with understanding the difference between intermediate operations (like `filter`) and terminal operations (like `collect`).
- **JDBC Driver Configuration:** Encountered a `ClassNotFoundException` while trying to load the MySQL driver.

### Solutions Implemented
- **Visual Mapping:** Drew a flow diagram of how data passes through a Stream pipeline.
- **Dependency Management:** Manually added the `mysql-connector-java.jar` to the project classpath and verified the connection string format.

---

## 8. Key Learnings

- **Functional Programming:** Learned how to write more readable and maintainable code using functional interfaces.
- **Database Interaction:** Understood the importance of separating database logic from business logic using JDBC.
- **Resource Management:** Used **try-with-resources** in JDBC to ensure connections are closed automatically, preventing memory leaks.

---

## 9. Next Week Goals

- **CRUD Operations:** Implement Create, Read, Update, and Delete operations for the `Menu` table.
- **Exception Handling:** Develop a robust global exception handler for database errors.
- **Project Structure:** Organize the code into DAO (Data Access Object) patterns.
- **UI Research:** Start exploring basic HTML/CSS to design the landing page of the application.

---

<!-- _class: lead -->
# Conclusion

Week 03 has been a significant leap from basic syntax to professional-grade Java development. By mastering Java 8 features and JDBC, I now have the tools to build a data-driven **Food Delivery Application**. The focus for next week will shift from learning to active implementation of project features.
