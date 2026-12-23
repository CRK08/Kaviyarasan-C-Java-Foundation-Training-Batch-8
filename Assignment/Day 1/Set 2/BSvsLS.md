# Day 1 – Set 2 – Task 1: Binary Search vs Linear SearchTask 1: Binary Search vs Linear Search

## 1. Problem Statement

Search a sorted list of 100,000 transaction IDs using binary search; count the number of comparisons for the best, average and worst cases and compare with linear search.

## 2. Sample Input

**Sorted Transaction IDs:**

```text
[1, 2, 3, 4, 5, ..., 99998, 99999, 100000]
```

Total transaction IDs: 100,000

Search target: 75,000

For comparison calculations, assume the target is equally likely to be any transaction ID in the list.

## 3. Pseudocode

```text
START

SET transactionIDs = sorted list of 100000 transaction IDs
SET target = 75000

// Linear Search

SET linearComparisons = 0
SET linearResult = NOT FOUND

FOR i = 0 TO length(transactionIDs) - 1

    INCREMENT linearComparisons

    IF transactionIDs[i] = target
        SET linearResult = FOUND
        BREAK
    END IF

END FOR

PRINT "Linear Search Result:", linearResult
PRINT "Linear Search Comparisons:", linearComparisons


// Binary Search

SET low = 0
SET high = length(transactionIDs) - 1
SET binaryComparisons = 0
SET binaryResult = NOT FOUND

WHILE low <= high

    SET mid = low + (high - low) / 2
    INCREMENT binaryComparisons

    IF transactionIDs[mid] = target
        SET binaryResult = FOUND
        BREAK

    ELSE IF transactionIDs[mid] < target
        SET low = mid + 1

    ELSE
        SET high = mid - 1
    END IF

END WHILE

PRINT "Binary Search Result:", binaryResult
PRINT "Binary Search Comparisons:", binaryComparisons

STOP
```

## 4. Expected Output

```text
Linear Search Result: FOUND
Linear Search Comparisons: 75000

Binary Search Result: FOUND
Binary Search Comparisons: 2
```

**Comparison Count Analysis:**

| Case | Linear Search | Binary Search |
|---|---:|---:|
| Best Case | 1 | 1 |
| Average Case | 50,000.5 | Approximately 15.69 |
| Worst Case | 100,000 | 17 |

*Average comparison counts assume successful searches with every transaction ID equally likely to be searched.*

## 5. Complexity Analysis

| Algorithm | Case | Time Complexity | Extra Space |
|---|---|---|---|
| Linear Search | Best | O(1) | O(1) |
| Linear Search | Average | O(n) | O(1) |
| Linear Search | Worst | O(n) | O(1) |
| Binary Search | Best | O(1) | O(1) |
| Binary Search | Average | O(log n) | O(1) |
| Binary Search | Worst | O(log n) | O(1) |