# Security Policy & Guidelines

## Overview

Security is a foundational pillar of the **Food Delivery Application** architecture. During Week 4 of development, defensive security practices were integrated into the Java database access layer.

## Key Security Controls

### 1. SQL Injection Prevention (`PreparedStatement`)
All SQL database interactions in `MenuItemDAOImpl` strictly utilize parameterized `PreparedStatement` queries with positional binding (`?` placeholders). 

```java
// Example Parameterized Query
String sql = "UPDATE menu_items SET name = ?, price = ? WHERE item_id = ?";
PreparedStatement stmt = conn.prepareStatement(sql);
stmt.setString(1, item.getName());
stmt.setDouble(2, item.getPrice());
stmt.setInt(3, item.getItemId());
```

**Security Benefit:** Input parameters are automatically escaped by the MySQL JDBC driver, neutralizing SQL Injection attacks.

### 2. Environment Credential Protection
Database connection credentials (`DB_USER`, `DB_PASSWORD`, `DB_URL`) are loaded from environment variables in `DBConnection.java`.

- Hardcoded credentials have been removed from source control.
- `.env` configuration files are added to `.gitignore`.
- `.env.example` provides a safe placeholder template for local deployment.

### 3. Resource Leakage Mitigation
Database connections, statements, and result sets are managed using Java 7+ `try-with-resources` blocks to guarantee automatic closure, preventing database connection pool exhaustion.

```java
try (Connection conn = DBConnection.getConnection();
     PreparedStatement stmt = conn.prepareStatement(query)) {
    // Operations
}
```

### 4. Custom Exception Encapsulation
Low-level `SQLException` details containing internal database schema paths or connection strings are wrapped inside custom `DatabaseException` instances, preventing implementation details from leaking to callers.
