# Unicoverage Technologies — Food Delivery Application Backend

[![Organization: Unicoverage Technologies](https://img.shields.io/badge/Organization-Unicoverage%20Technologies-0052CC.svg?style=for-the-badge&logo=github)](https://github.com/lightcode01-oss/Unicoverage_technologies)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](LICENSE)
[![Java: 8+](https://img.shields.io/badge/Java-8%2B-ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)](backend-java/)
[![Node.js: Express](https://img.shields.io/badge/Node.js-Express_v5-339933.svg?style=for-the-badge&logo=nodedotjs&logoColor=white)](backend-node/)
[![Database: MySQL](https://img.shields.io/badge/Database-MySQL-4479A1.svg?style=for-the-badge&logo=mysql&logoColor=white)](backend-java/sql/)

> **Industrial Internship 2026 Deliverable Submission**  
> **Organization:** Unicoverage Technologies  
> **Student / Engineer:** Abhinav Dash  
> **Track / Focus:** Full-Stack Java Backend Architecture, Data Access Object (DAO) Pattern, JDBC Persistence, MySQL Relational Database, Java 8 Functional Capabilities & Express.js Prototyping.  
> **Target Repository:** [`https://github.com/lightcode01-oss/Unicoverage_technologies.git`](https://github.com/lightcode01-oss/Unicoverage_technologies.git)

---

## 📋 Table of Contents

- [📌 Executive Summary](#-executive-summary)
- [🛠️ Technology Stack Matrix](#️-technology-stack-matrix)
- [🏗️ Repository Architecture & Directory Tree](#️-repository-architecture--directory-tree)
- [✨ Core Features & Technical Highlights](#-core-features--technical-highlights)
  - [1. Enterprise DAO Architecture & Database Layer](#1-enterprise-dao-architecture--database-layer)
  - [2. Java 8 Functional Paradigms](#2-java-8-functional-paradigms)
  - [3. Defensive Security & Exception Handling](#3-defensive-security--exception-handling)
  - [4. Express.js Server Prototype](#4-expressjs-server-prototype)
- [📊 Database Schema (`food_app_db`)](#-database-schema-food_app_db)
- [🚀 Setup & Quickstart Execution Guide](#-setup--quickstart-execution-guide)
  - [Prerequisites](#prerequisites)
  - [Step 1: Database Initialization](#step-1-database-initialization)
  - [Step 2: Environment Configuration](#step-2-environment-configuration)
  - [Step 3: Compile & Run Java DAO Demos](#step-3-compile--run-java-dao-demos)
  - [Step 4: Run Node.js Server Prototype](#step-4-run-nodejs-server-prototype)
- [🧪 Testing & Quality Assurance Suite](#-testing--quality-assurance-suite)
- [📅 4-Week Development Roadmap](#-4-week-development-roadmap)
- [⚠️ Current Scope & Limitations](#️-current-scope--limitations)
- [📜 License & Author Attributions](#-license--author-attributions)

---

## 📌 Executive Summary

This repository contains the complete 4-week industrial engineering project submitted to **Unicoverage Technologies** for the **Food Delivery Application Backend**.

The system demonstrates a production-grade software engineering progression:
1. **Week 1 (Research & Prototyping):** Environment configuration, Node.js npm package management, Express.js server initialization, and HTTP endpoint modeling.
2. **Week 2 (Core OOP Architecture):** Domain modeling using Object-Oriented Programming (OOP) in Java, encapsulation, class inheritance, and stateful order processing loops.
3. **Week 3 (Java 8 Functional Capabilities & JDBC Integration):** Functional paradigms using Stream API, Lambda expressions, Predicate filters, modern Date/Time APIs, and standalone JDBC database connectivity.
4. **Week 4 (Data Access Object Architecture & CRUD Resilience):** Enterprise **Data Access Object (DAO) Pattern**, parameterized `PreparedStatement` CRUD operations, custom `DatabaseException` runtime encapsulation, and an offline-resilient `ConcurrentHashMap` fallback mechanism.

---

## 🛠️ Technology Stack Matrix

| Domain | Technology / Tool | Version | Application Scope |
| :--- | :--- | :--- | :--- |
| **Language** | Java (JDK) | 8+ | Primary Business Logic, Functional Processing & DAO Layer |
| **Language** | JavaScript (Node.js) | ES6+ / Node 24+ | Week 1 Express HTTP Routing Prototype |
| **Backend Framework** | Express.js | 5.2.1 | Lightweight REST Prototype Server |
| **Database** | MySQL Server | 5.7 / 8.0+ | Relational Database Engine (`food_app_db`) |
| **Database API** | JDBC | Standard Java API | SQL Query Execution via `PreparedStatement` |
| **Architecture Pattern**| DAO Pattern | Custom Enterprise | Complete Decoupled Data Access Abstraction |
| **Build Tool** | Apache Maven | 3.x / pom.xml | Dependency & Build Life-Cycle Management |
| **Version Control** | Git & GitHub | 2.x | Source Control & Remote Repository Sync |

---

## 🏗️ Repository Architecture & Directory Tree

```text
Unicoverage_technologies/
├── README.md                           # Master Repository README (Unicoverage Technologies)
├── LICENSE                             # MIT Open-Source License
├── .gitignore                          # Git Exclusion Rules (binaries, node_modules, .env)
├── SECURITY.md                         # Security Policy & Credential Guidelines
├── STUDENT_INFORMATION_REQUIRED.md     # Engineering Student Metadata Form
├── FINAL_SUBMISSION_CHECKLIST.md       # Internship Deliverables Audit Checklist
│
├── backend-java/                       # Primary Java DAO Backend System
│   ├── README.md                       # Java Module Documentation
│   ├── pom.xml                         # Maven Build Configuration
│   ├── .env.example                    # Environment Variables Template
│   ├── sql/
│   │   ├── schema.sql                  # MySQL DDL Schema Definition
│   │   └── sample-data.sql             # MySQL DML Seeding Script
│   └── src/main/java/com/foodapp/
│       ├── dao/                        # MenuItemDAO & MenuItemDAOImpl JDBC Data Layer
│       ├── model/                      # MenuItem Entity Domain Class
│       ├── util/                       # DBConnection Environment-Aware Manager
│       ├── exception/                  # DatabaseException Custom Runtime Exception
│       ├── main/                       # Standalone CRUD Demo Drivers & DAOMainApp
│       └── learning/                   # Preserved Weekly Progressive Code (Weeks 1-3)
│
├── backend-node/                       # Week 1 Node.js Express Server Prototype
│   ├── README.md                       # Node Module Documentation
│   ├── server.js                       # Express Server Entry Point
│   ├── package.json                    # Dependencies Config (Express v5.2.1)
│   └── package-lock.json               # Dependency Lockfile
│
├── internship-documents/               # Weekly Markdown & Formal Reports
│   ├── week-01/                        # Week 1 Environment & Node Setup Document
│   ├── week-02/                        # Week 2 Core Java OOP Document & PDF Report
│   ├── week-03/                        # Week 3 Java 8 & JDBC Document & PDF Report
│   ├── week-04/                        # Week 4 DAO Pattern & CRUD Document & PDF Report
│   ├── slides/                         # Presentation Slide Decks (.pptx)
│   └── docs/                           # Industrial Project Word Specs (.docx)
│
├── diagrams/                           # Reconstructed Architecture Diagrams
│   ├── architecture/                   # High-Level System Architecture Diagram
│   ├── class-diagram/                  # DAO Architecture Class Diagram
│   ├── data-flow/                      # CRUD Operation Sequence Diagrams
│   ├── database/                       # Entity-Relationship (ER) Diagram
│   └── timeline/                       # Development Timeline Diagram
│
├── screenshots/                        # Visual Execution Evidence
│   ├── week-01/                        # Express Server Terminal Execution
│   ├── week-02/                        # Core OOP Logic Outputs
│   ├── week-03/                        # Java 8 Streams & JDBC Connection Logs
│   └── week-04/                        # DAO CRUD Execution & Fallback Logs
│
├── testing/                            # Quality Assurance & Verification Suite
│   ├── test-plan.md                    # Software Test Plan
│   ├── test-cases.md                   # 10 Detailed Test Case Specifications
│   └── test-results.md                 # Execution Verification Log
│
└── report/                             # Final Industrial Internship Report
    ├── Internship_Report_Source.md     # Complete Comprehensive Markdown Source
    └── Internship_Report.pdf           # Formatted Industrial Report PDF
```

---

## ✨ Core Features & Technical Highlights

### 1. Enterprise DAO Architecture & Database Layer
- **Interface Contract (`MenuItemDAO.java`):** Exposes clean, decoupled CRUD signatures (`addItem`, `getItemById`, `getAllItems`, `updateItem`, `deleteItem`).
- **JDBC Implementation (`MenuItemDAOImpl.java`):** Leverages parameterized SQL statements to handle relational data manipulation efficiently.
- **Offline Fallback Resilience:** When physical MySQL server connectivity is unavailable, the DAO seamlessly defaults to an in-memory repository powered by `ConcurrentHashMap` without breaking application execution.

### 2. Java 8 Functional Paradigms
- **Stream API (`MenuFilter.java`):** Enables declarative filtering of catalog items based on price thresholds and category types.
- **Lambda Expressions (`OrderDiscount.java`):** Dynamic calculations for order discount percentages.
- **Predicates (`PremiumOrderCheck.java`):** Evaluates high-value tier orders dynamically.

### 3. Defensive Security & Exception Handling
- **SQL Injection Prevention:** Every query uses `PreparedStatement` parameterized binding, eliminating dangerous string concatenation vulnerabilities.
- **Custom Runtime Exception (`DatabaseException.java`):** Translates low-level, checked `SQLException` instances into clean, unchecked runtime exceptions to maintain clean service-level code.
- **Environment Isolation:** Database credentials are parameterized through environment variables (`DB_URL`, `DB_USER`, `DB_PASSWORD`) rather than hardcoded strings.

### 4. Express.js Server Prototype
- Initial HTTP server prototype built with Node.js and Express 5.2.1, validating HTTP request handling, endpoint routing, and JSON payload serialization (`server.js`).

---

## 📊 Database Schema (`food_app_db`)

```sql
CREATE DATABASE IF NOT EXISTS food_app_db;
USE food_app_db;

CREATE TABLE IF NOT EXISTS menu_items (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    is_available BOOLEAN DEFAULT TRUE,
    rating DECIMAL(3, 1) DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## 🚀 Setup & Quickstart Execution Guide

### Prerequisites
- **Java JDK 8 or higher** (`java -version`)
- **Node.js 18+ or 24+** (`node -v`)
- **MySQL Server 5.7+ / 8.0+** (`mysql --version`)
- **Git** (`git --version`)

### Step 1: Database Initialization
Open terminal and run the DDL and DML scripts against your MySQL instance:
```bash
mysql -u root -p < backend-java/sql/schema.sql
mysql -u root -p < backend-java/sql/sample-data.sql
```

### Step 2: Environment Configuration
Copy `.env.example` to `.env` or set environment variables:
```bash
# On Linux/macOS
export DB_URL="jdbc:mysql://localhost:3306/food_app_db"
export DB_USER="root"
export DB_PASSWORD="your_mysql_password"

# On Windows (PowerShell)
$env:DB_URL="jdbc:mysql://localhost:3306/food_app_db"
$env:DB_USER="root"
$env:DB_PASSWORD="your_mysql_password"
```

### Step 3: Compile & Run Java DAO Demos
Navigate to the Java backend folder and execute compilation:
```bash
cd backend-java

# Compile all source packages into target/classes
javac -d target/classes src/main/java/com/foodapp/*/*.java

# Run CRUD Drivers
java -cp target/classes com.foodapp.main.CreateItemDemo
java -cp target/classes com.foodapp.main.ReadItemsDemo
java -cp target/classes com.foodapp.main.UpdateItemDemo
java -cp target/classes com.foodapp.main.DeleteItemDemo

# Run Resilience & Exception Handling Driver
java -cp target/classes com.foodapp.main.DAOMainApp
```

### Step 4: Run Node.js Server Prototype
```bash
cd backend-node
npm install
npm start
# Output: Server started on port 3000
```

---

## 🧪 Testing & Quality Assurance Suite

The testing suite located in [`testing/`](testing/) provides comprehensive verification:
- **Test Plan ([`test-plan.md`](testing/test-plan.md)):** Strategic testing objectives, scope, environment configurations, and entry/exit criteria.
- **Test Cases ([`test-cases.md`](testing/test-cases.md)):** 10 detailed test specifications covering DB connection, CRUD operations, SQL injection resistance, custom exception handling, and offline fallback mode.
- **Test Results ([`test-results.md`](testing/test-results.md)):** 100% pass rate achieved across all functional and resilience tests.

---

## 📅 4-Week Development Roadmap

| Milestone | Target Phase | Key Deliverables & Outcomes | Status |
| :---: | :--- | :--- | :---: |
| **Week 1** | Node.js & Express Setup | Environment configuration, package management, Express server route setup. | ✅ Completed |
| **Week 2** | Core Java & OOP Modeling | Domain design (`MenuItem`, `Restaurant`), state encapsulation, order loop processing. | ✅ Completed |
| **Week 3** | Java 8 & JDBC Persistence | Streams, Lambdas, Predicates, DateTime, MySQL driver initialization (`DBConnector`). | ✅ Completed |
| **Week 4** | DAO Architecture & CRUD | `MenuItemDAO` implementation, `PreparedStatement` CRUD, custom exception, offline fallback. | ✅ Completed |

---

## ⚠️ Current Scope & Limitations

The current codebase is a **Production-Grade Backend Data Access & Relational Persistence System**.

The following components represent **Future Scope**:
- Customer Web/Mobile Front-End Interface (React / Angular / Vue)
- RESTful HTTP API Controller Layer (Servlets / Spring Boot)
- User Authentication & JWT Security Tokens
- Payment Gateway Integrations (Stripe / Razorpay)
- Real-Time Order Dispatch Tracking via WebSockets

---

## 📜 License & Author Attributions

- **Student / Developer:** Abhinav Dash
- **Organization:** Unicoverage Technologies
- **License:** [MIT License](LICENSE) — free for educational and enterprise reference.
