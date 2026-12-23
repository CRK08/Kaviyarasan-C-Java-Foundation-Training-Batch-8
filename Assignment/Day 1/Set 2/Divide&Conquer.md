# Day 1 – Set 2 – Task 5: Divide and Conquer – Finding Minimum and Maximum Transaction Amounts

## 1. Problem Statement

Apply divide-and-conquer to find the highest and lowest transaction amount in a day's file, then compare with a brute-force scan.

## 2. Sample Input

**Transaction Amounts:**

```text
[500, 1200, 300, 2500, 800, 150, 1800, 400]
```

Total transactions: 8

## 3. Pseudocode

```text
START

SET amounts = given transaction amounts

// Divide and Conquer

FUNCTION FIND_MIN_MAX(amounts, low, high)

    IF low = high
        RETURN amounts[low], amounts[low]
    END IF

    IF high = low + 1

        IF amounts[low] < amounts[high]
            RETURN amounts[low], amounts[high]
        ELSE
            RETURN amounts[high], amounts[low]
        END IF

    END IF

    SET mid = (low + high) / 2

    SET leftMin, leftMax =
        FIND_MIN_MAX(amounts, low, mid)

    SET rightMin, rightMax =
        FIND_MIN_MAX(amounts, mid + 1, high)

    SET minimum = MIN(leftMin, rightMin)
    SET maximum = MAX(leftMax, rightMax)

    RETURN minimum, maximum

END FUNCTION

SET minimum, maximum =
    FIND_MIN_MAX(amounts, 0, length(amounts) - 1)

PRINT "Divide and Conquer:"
PRINT "Minimum Amount:", minimum
PRINT "Maximum Amount:", maximum


// Brute Force

SET bruteMin = amounts[0]
SET bruteMax = amounts[0]

FOR i = 1 TO length(amounts) - 1

    IF amounts[i] < bruteMin
        SET bruteMin = amounts[i]
    END IF

    IF amounts[i] > bruteMax
        SET bruteMax = amounts[i]
    END IF

END FOR

PRINT "Brute Force:"
PRINT "Minimum Amount:", bruteMin
PRINT "Maximum Amount:", bruteMax

STOP
```

## 4. Expected Output

```text
Divide and Conquer:
Minimum Amount: 150
Maximum Amount: 2500

Brute Force:
Minimum Amount: 150
Maximum Amount: 2500
```

Both approaches produce the same result.

## 5. Complexity Analysis

| Algorithm | Best Case | Average Case | Worst Case | Extra Space |
|---|---|---|---|---|
| Divide and Conquer | O(n) | O(n) | O(n) | O(log n) |
| Brute Force | O(n) | O(n) | O(n) | O(1) |

**Note:** Divide and Conquer uses recursion, so its auxiliary space is O(log n) for a balanced division. Brute Force uses only two variables to track the minimum and maximum.