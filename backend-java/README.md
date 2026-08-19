# Food Delivery Application — Java Backend Module

## Overview

This module represents the core **Java Backend & Database Persistence Architecture** developed during Weeks 2 through 4 of the Summer Internship 2026 by **Abhinav Dash**.

It features an enterprise **Data Access Object (DAO) Pattern** implementation for food catalog management, wrapping JDBC operations behind clean java interfaces and parameterized queries (`PreparedStatement`) to enforce SQL injection security.

## Package Architecture

```text
com.foodapp
├── dao/
│   ├── MenuItemDAO.java          # DAO Contract Interface exposing CRUD operations
│   └── MenuItemDAOImpl.java      # JDBC Implementation with PreparedStatement & Fallback
├── exception/
│   └── DatabaseException.java    # Custom runtime exception wrapping low-level SQLExceptions
├── model/
│   └── MenuItem.java             # Entity class representing food item state
├── util/
│   └── DBConnection.java         # JDBC Connection manager with env variable support
├── main/
│   ├── CreateItemDemo.java       # INSERT CRUD demo driver
│   ├── ReadItemsDemo.java        # SELECT & SELECT ALL CRUD demo driver
│   ├── UpdateItemDemo.java       # UPDATE CRUD demo driver
│   ├── DeleteItemDemo.java       # DELETE CRUD demo driver
│   └── DAOMainApp.java           # Exception & Resilience demonstration driver
└── learning/                     # Preserved learning progression code
    ├── HelloWorld.java           # Environment verification
    ├── Main.java                 # Restaurant OOP class modeling
    ├── OrderProcessor.java       # Control flow order processing loop
    ├── DeliveryValidator.java    # Delivery radius feasibility validation
    ├── OrderDiscount.java        # Java 8 Lambda discount calculator
    ├── PremiumOrderCheck.java    # Java 8 Predicate order tier validation
    ├── MenuFilter.java           # Java 8 Stream API menu catalog filter
    ├── OrderTimestamp.java       # Java Date/Time formatting
    └── DBConnector.java          # Standalone JDBC connection verification
```

## Features

- **Decoupled Architecture:** Data Access Object pattern isolates data persistence from application services.
- **SQL Security Standard:** Parameterized `PreparedStatement` query binding prevents SQL Injection attacks.
- **Unchecked Exception Hierarchy:** Low-level `SQLException` instances are wrapped inside `DatabaseException` runtime exception.
- **Resilient Fallback Mode:** In-memory `ConcurrentHashMap` repository provides offline execution when physical MySQL instance is disconnected.
- **Java 8 Functional Capabilities:** Lambda expressions, Predicates, and Stream API filtering.

## Setup & Execution

### 1. Database Setup (Optional for DB Mode)
Run the SQL DDL and DML scripts in MySQL:
```bash
mysql -u root -p < sql/schema.sql
mysql -u root -p < sql/sample-data.sql
```

### 2. Environment Variables Configuration
Set database connection parameters via environment variables:
```bash
export DB_URL="jdbc:mysql://localhost:3306/food_app_db"
export DB_USER="root"
export DB_PASSWORD="your_secure_password"
```

### 3. Compilation & Running Demos
Using Java 8+:
```bash
# Compile
javac -d target/classes src/main/java/com/foodapp/*/*.java

# Run Create Demo
java -cp target/classes com.foodapp.main.CreateItemDemo

# Run Read Demo
java -cp target/classes com.foodapp.main.ReadItemsDemo

# Run Update Demo
java -cp target/classes com.foodapp.main.UpdateItemDemo

# Run Delete Demo
java -cp target/classes com.foodapp.main.DeleteItemDemo

# Run Exception Resilience Demo
java -cp target/classes com.foodapp.main.DAOMainApp
```
