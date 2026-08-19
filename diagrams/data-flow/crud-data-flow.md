# CRUD Data Flow Diagram

```mermaid
sequenceDiagram
    autonumber
    actor Driver as Client / Main Driver
    participant DAO as MenuItemDAOImpl
    participant DBConn as DBConnection
    participant DB as MySQL Database
    participant Mem as ConcurrentHashMap

    rect rgb(240, 248, 255)
    note over Driver, DB: 1. CREATE Operation (addItem)
    Driver->>DAO: addItem(MenuItem)
    DAO->>DBConn: getConnection()
    alt Database Online
        DBConn-->>DAO: Connection Object
        DAO->>DB: Execute INSERT PreparedStatement
        DB-->>DAO: Generated Key (item_id)
        DAO-->>Driver: return true (Item Inserted)
    else Database Offline / Exception
        DBConn-->>DAO: throws DatabaseException
        DAO->>Mem: put(generatedId, MenuItem)
        DAO-->>Driver: return true (Fallback Inserted)
    end
    end

    rect rgb(255, 245, 238)
    note over Driver, DB: 2. READ Operation (getItemById)
    Driver->>DAO: getItemById(id)
    DAO->>DBConn: getConnection()
    alt Database Online
        DBConn-->>DAO: Connection Object
        DAO->>DB: Execute SELECT PreparedStatement
        DB-->>DAO: ResultSet
        DAO-->>Driver: return MenuItem Instance
    else Database Offline / Exception
        DBConn-->>DAO: throws DatabaseException
        DAO->>Mem: get(id)
        DAO-->>Driver: return MenuItem Instance
    end
    end
```
