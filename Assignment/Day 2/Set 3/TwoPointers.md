# Day 2 – Set 3 – Task 5: Two Pointers – Pair Parcels Matching a Target Weight

## 1. Problem Statement

Use two pointers to check whether a delivery route description is a palindrome of hub codes, ignoring case and separators.

## 2. Sample Input

**Sorted Parcel Weights:**

```text
[10, 20, 30, 40, 50, 60, 70, 80]
```

**Target Weight:** 90

## 3. Pseudocode

```text
START

SET weights = [10, 20, 30, 40, 50, 60, 70, 80]
SET target = 90

SET left = 0
SET right = length of weights - 1

WHILE left < right

    SET sum = weights[left] + weights[right]

    IF sum = target
        PRINT weights[left], weights[right]
        INCREMENT left
        DECREMENT right

    ELSE IF sum < target
        INCREMENT left

    ELSE
        DECREMENT right
    END IF

END WHILE

STOP
```

## 4. Expected Output

```text
Pairs matching target weight 90:

10 + 80 = 90
20 + 70 = 90
30 + 60 = 90
40 + 50 = 90
```

Total matching pairs: 4

## 5. Complexity Analysis

| Operation | Time Complexity | Space Complexity |
|---|---|---|
| Two Pointers traversal | O(n) | O(1) |
| Overall algorithm | O(n) | O(1) |

Where:
- n = Number of parcel weights