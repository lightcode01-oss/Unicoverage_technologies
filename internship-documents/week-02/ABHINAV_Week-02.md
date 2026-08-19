---
marp: true
theme: default
paginate: true
header: "Weekly Internship Report - Week 02"
footer: "Abhinav Dash | Food Delivery Application"
style: |
  section {
    font-family: 'Inter', 'Segoe UI', sans-serif;
  }
  h1, h2, h3 {
    color: #2c3e50;
  }
  code {
    background-color: #f1f5f9;
    padding: 0.2em 0.4em;
    border-radius: 3px;
  }
  .center {
    display: flex;
    justify-content: center;
    align-items: center;
    flex-direction: column;
  }
---

<!-- _class: lead -->
# Weekly Internship Report
## Week 02
**Student Name:** Abhinav Dash
**Project Title:** Food Delivery Application

---

## Overview

This week focused on establishing a strong foundation in **Java Programming** and **Object-Oriented Programming (OOP) concepts**. Understanding these core principles is crucial for building the robust backend architecture required for the Food Delivery Application.

---

## Learning Topics

### Java Fundamentals
- Syntax, Data Types, and Variables
- Control Flow Statements (Loops, If-Else)
- Basic I/O operations
- Running and debugging Java code in VS Code

### Object-Oriented Programming (OOP)
- **Class & Object:** Blueprints and instances
- **Inheritance:** Reusability and hierarchy
- **Polymorphism:** Method overriding and overloading
- **Encapsulation:** Data hiding using access modifiers
- **Abstraction:** Hiding implementation details

---

## Work Done

- Configured the local development environment (Java JDK, VS Code).
- Studied theoretical concepts of OOP and their practical applications.
- Implemented and tested basic Java programs to solidify understanding.
- Designed the high-level project architecture for the Food Delivery Application.

---

## Project Architecture Diagram

Below is the high-level architecture text diagram for the Food Delivery Application:

```text
+-------------+      +--------------+      +-------------+      +------------+
|             |      |              |      |             |      |            |
|    User     | ---> |   Frontend   | ---> |   Backend   | ---> |  Database  |
| (App/Web)   |      |   (React)    |      | (Java/Node) |      | (SQL/NoSQL)|
|             |      |              |      |             |      |            |
+-------------+      +--------------+      +-------------+      +------------+
```

---

## Java Programs

### 1. Hello World
A foundational program to verify the Java environment setup.

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("Welcome to the Food Delivery App Backend Sandbox.");
    }
}
```

---

### Screenshot: Program Execution
![Hello World Output](screenshots/program1.png)

---

## Java Programs

### 2. Class & Object Example
Modeling a basic `Restaurant` entity.

```java
class Restaurant {
    String name;
    double rating;

    public Restaurant(String name, double rating) {
        this.name = name;
        this.rating = rating;
    }

    public void displayInfo() {
        System.out.println("Restaurant: " + name + " | Rating: " + rating);
    }
}

public class Main {
    public static void main(String[] args) {
        Restaurant myRestaurant = new Restaurant("Spicy Kitchen", 4.5);
        myRestaurant.displayInfo();
    }
}
```

---

### Screenshot: Program Execution
![Class & Object Output](screenshots/program2.png)

---

## Java Programs

### 3. Loop Example
Simulating processing multiple food orders.

```java
public class OrderProcessor {
    public static void main(String[] args) {
        int totalOrders = 5;
        
        System.out.println("Processing daily orders...");
        for (int i = 1; i <= totalOrders; i++) {
            System.out.println("Order #" + i + " is being prepared.");
        }
        System.out.println("All orders processed successfully!");
    }
}
```

---

### Screenshot: Program Execution
![Loop Output](screenshots/program3.png)

---

## Java Programs

### 4. If-Else Example
Validating delivery availability based on distance.

```java
public class DeliveryValidator {
    public static void main(String[] args) {
        double deliveryDistanceKm = 6.5;
        double maxDeliveryRadius = 5.0;

        System.out.println("Checking delivery feasibility...");
        if (deliveryDistanceKm <= maxDeliveryRadius) {
            System.out.println("Delivery Accepted. Driver is on the way!");
        } else {
            System.out.println("Delivery Rejected. Out of service area.");
        }
    }
}
```

---

### Screenshot: Program Execution
![If-Else Output](screenshots/program4.png)

---

## Achievements

- Successfully set up the complete Java development environment in VS Code.
- Grasped core OOP concepts and implemented them through small programs.
- Successfully executed all test programs without compilation errors.
- Clearly mapped out the foundational architecture for the upcoming project.

---

## Challenges & Solutions

**Challenges:**
- Initial confusion regarding setting up environment variables (`JAVA_HOME`) on Windows.
- Understanding the difference between abstract classes and interfaces in Java.

**Solutions:**
- Consulted official Oracle documentation and Stack Overflow to correctly configure system paths.
- Wrote comparative code snippets for both abstract classes and interfaces to visually understand their distinct use cases.

---

## Key Learnings

- **Structured Thinking:** OOP forces you to think about real-world entities (like `User`, `Order`, `Restaurant`) rather than just sequential logic.
- **Strict Typing:** Java's strong typing system helps catch errors at compile-time, which is highly beneficial for large applications like a Food Delivery platform.
- **Workflow:** Writing, compiling, and running code efficiently using VS Code shortcuts and integrated terminal.

---

## Next Week Goals

- Dive deeper into Advanced Java concepts (Collections Framework).
- Start designing the backend database schema for the Food Delivery Application.
- Implement basic CRUD operations using Java.
- Explore Spring Boot basics to prepare for actual backend API development.

---

<!-- _class: lead -->
# Conclusion

Week 02 was highly productive, establishing the essential programming bedrock required for the project. By mastering Java fundamentals and OOP, the transition into building the actual backend services for the Food Delivery Application will be significantly smoother.
