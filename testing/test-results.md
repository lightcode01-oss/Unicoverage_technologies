# Software Test Execution Results

## Summary
- **Total Test Cases Executed:** 10
- **Passed:** 10 (100%)
- **Failed:** 0 (0%)
- **Execution Date:** May 18, 2026 (Verified Aug 19, 2026)
- **Environment:** Windows, JDK 26.0.2 / Java 8 compatibility

## Detailed Results

| Test ID | Test Name | Status | Execution Evidence Path | Remarks |
| :--- | :--- | :--- | :--- | :--- |
| **TC-01** | DAO Create Operation | **PASS** | `screenshots/week-04/program1.png` | Successfully inserted items with IDs 105 & 106 |
| **TC-02** | DAO Read Single Item | **PASS** | `screenshots/week-04/program2.png` | Successfully fetched item ID 101 |
| **TC-03** | DAO Read All Items | **PASS** | `screenshots/week-04/program2.png` | Successfully listed catalog size of 4 items |
| **TC-04** | DAO Update Operation | **PASS** | `screenshots/week-04/program3.png` | Updated price to ₹329.00 and rating to 4.8 |
| **TC-05** | DAO Delete Operation | **PASS** | `screenshots/week-04/program4.png` | Removed item ID 104; post-query returned null |
| **TC-06** | Database Exception Handling | **PASS** | `screenshots/week-04/program5.png` | Cleanly wrapped ClassNotFound / SQLException |
| **TC-07** | Offline Fallback Storage | **PASS** | `screenshots/week-04/program1.png` | In-memory store successfully handled execution |
| **TC-08** | Stream API Menu Filter | **PASS** | `screenshots/week-03/program3.png` | Filtered and uppercase-mapped Pizza items |
| **TC-09** | Lambda Discount Calculation | **PASS** | `screenshots/week-03/program1.png` | Correctly calculated 10% discount |
| **TC-10** | Delivery Feasibility Validation | **PASS** | `screenshots/week-02/program4.png` | Successfully validated distance threshold |

> [!NOTE]
> Performance Evaluation Note: No formal latency or throughput benchmark was recorded during the internship. Performance was evaluated through functional execution and database operation verification.
