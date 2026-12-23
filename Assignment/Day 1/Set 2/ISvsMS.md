# Day 1 – Set 2 – Task 2: Insertion Sort vs Merge Sort

## 1. Problem Statement

Sort a customer's statement by posting date using insertion sort and merge sort. Explain stability and show why it matters when two transactions share the same timestamp.

## 2. Sample Input

**Transaction Records:**

| Transaction ID | Posting Date | Amount |
|---|---|---:|
| T101 | 2026-12-10 09:30 | 500 |
| T102 | 2026-12-09 11:00 | 1200 |
| T103 | 2026-12-10 09:30 | 750 |
| T104 | 2026-12-08 14:00 | 300 |
| T105 | 2026-12-09 11:00 | 900 |

**Sorting Order:** Posting Date – Ascending

## 3. Pseudocode

```text
START

SET transactions = given transaction records

// Insertion Sort

FOR i = 1 TO length(transactions) - 1

    SET current = transactions[i]
    SET j = i - 1

    WHILE j >= 0 AND transactions[j].postingDate > current.postingDate
        SET transactions[j + 1] = transactions[j]
        DECREMENT j
    END WHILE

    SET transactions[j + 1] = current

END FOR

PRINT "Insertion Sort Result"
PRINT transactions


// Merge Sort

FUNCTION MERGE_SORT(transactions, left, right)

    IF left < right

        SET mid = (left + right) / 2

        CALL MERGE_SORT(transactions, left, mid)
        CALL MERGE_SORT(transactions, mid + 1, right)

        CALL MERGE(transactions, left, mid, right)

    END IF

END FUNCTION


FUNCTION MERGE(transactions, left, mid, right)

    CREATE temporary arrays for left and right halves

    WHILE elements remain in both halves

        IF leftHalf element postingDate <= rightHalf element postingDate
            COPY leftHalf element
        ELSE
            COPY rightHalf element
        END IF

    END WHILE

    COPY remaining elements from either half
    COPY merged elements back into original array

END FUNCTION

CALL MERGE_SORT(transactions, 0, length(transactions) - 1)

PRINT "Merge Sort Result"
PRINT transactions

STOP
```

## 4. Expected Output

**Insertion Sort Result:**

| Transaction ID | Posting Date | Amount |
|---|---|---:|
| T104 | 2026-12-08 14:00 | 300 |
| T102 | 2026-12-09 11:00 | 1200 |
| T105 | 2026-12-09 11:00 | 900 |
| T101 | 2026-12-10 09:30 | 500 |
| T103 | 2026-12-10 09:30 | 750 |

**Merge Sort Result:**

| Transaction ID | Posting Date | Amount |
|---|---|---:|
| T104 | 2026-12-08 14:00 | 300 |
| T102 | 2026-12-09 11:00 | 1200 |
| T105 | 2026-12-09 11:00 | 900 |
| T101 | 2026-12-10 09:30 | 500 |
| T103 | 2026-12-10 09:30 | 750 |

Both algorithms preserve the original order of transactions that share the same timestamp.

## 5. Complexity Analysis

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |