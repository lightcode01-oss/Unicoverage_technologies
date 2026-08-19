# Test Cases Specifications

| Test ID | Module | Test Objective | Input Data | Expected Result | Execution Driver |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC-01** | DAO Create | Insert new item into catalog | `MenuItem("Veg Supreme Burger", "Burgers", 189.0, true, 4.6)` | `addItem()` returns `true`, item receives auto-generated ID | `CreateItemDemo` |
| **TC-02** | DAO Read | Fetch single item by ID | `itemId = 101` | Returns `MenuItem` object for "Margherita Pizza" | `ReadItemsDemo` |
| **TC-03** | DAO Read All | Retrieve full catalog | None | Returns `List<MenuItem>` containing all catalog items | `ReadItemsDemo` |
| **TC-04** | DAO Update | Update item price and rating | `itemId = 101, price = 329.00, rating = 4.8` | `updateItem()` returns `true`, fields updated | `UpdateItemDemo` |
| **TC-05** | DAO Delete | Delete item by ID | `itemId = 104` | `deleteItem()` returns `true`, `getItemById(104)` returns `null` | `DeleteItemDemo` |
| **TC-06** | Exception | Handle database connection error | Disconnected DB URL | Exception caught as `DatabaseException`, app does not crash | `DAOMainApp` |
| **TC-07** | Fallback | Store data when DB offline | Offline DB state | Operates on `ConcurrentHashMap`, returns success | `CreateItemDemo` |
| **TC-08** | Java 8 Stream | Filter catalog items | Items containing "Pizza" | Stream returns "MARGHERITA PIZZA" | `MenuFilter` |
| **TC-09** | Java 8 Lambda | Calculate 10% discount | `amount = 500.00` | Lambda returns `450.00` | `OrderDiscount` |
| **TC-10** | Validation | Validate delivery radius | `distance = 6.5km, max = 5.0km` | Outputs "Delivery Rejected. Out of service area." | `DeliveryValidator` |
