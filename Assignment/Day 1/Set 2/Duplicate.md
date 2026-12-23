# Day 1 – Set 2 – Task 3: Duplicate Transaction Detection Using Hashing

## 1. Problem Statement

Identify duplicate postings (same account, amount and merchant within 60 seconds) and justify the data structure used.

## 2. Sample Input

**Transaction Records:**

| Transaction ID | Account | Amount | Merchant | Time |
|---|---|---:|---|---|
| T101 | A101 | 500 | Amazon | 10:00:00 |
| T102 | A102 | 800 | Flipkart | 10:01:00 |
| T103 | A101 | 500 | Amazon | 10:00:45 |
| T104 | A103 | 300 | Amazon | 10:02:00 |
| T105 | A102 | 800 | Flipkart | 10:03:00 |
| T106 | A101 | 500 | Amazon | 10:02:00 |

## 3. Pseudocode

```text
START

CREATE an empty HashMap
CREATE an empty duplicate list

FOR each transaction in transaction records

    CREATE key using:
        Account number
        Transaction amount
        Merchant

    IF key exists in HashMap

        SET previousTime = HashMap[key]

        IF transaction time - previousTime <= 60 seconds
            ADD transaction ID to duplicate list
            PRINT "Duplicate Transaction:", transaction ID
        ELSE
            UPDATE HashMap[key] with transaction time
        END IF

    ELSE
        INSERT key and transaction time into HashMap
    END IF

END FOR

PRINT "Duplicate Transactions:", duplicate list

STOP
```

## 4. Expected Output

```text
Duplicate Transaction: T103

Duplicate Transactions:
T103
```

**Explanation of sample records:**

- T103 matches T101: same account, amount and merchant; time difference is 45 seconds.
- T105 is not a duplicate of T102: time difference is 120 seconds.
- T106 is not a duplicate of T103: time difference is 75 seconds.

## 5. Complexity Analysis

| Operation | Average Case | Worst Case |
|---|---|---|
| HashMap insertion | O(1) | O(n) |
| HashMap lookup | O(1) | O(n) |
| Duplicate detection for all records | O(n) | O(n²) |
| Extra Space | O(n) | O(n) |

Where n = Number of transactions.